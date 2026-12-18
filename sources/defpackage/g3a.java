package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import java.nio.ByteBuffer;
public final class g3a implements Runnable {
    public final byte a;
    public final q3a b;

    public g3a(q3a q3aVar, byte b) {
        this.a = b;
        this.b = q3aVar;
    }

    @Override
    public final void run() {
        q3a q3aVar;
        boolean z;
        long j;
        long j2;
        long j3;
        String str;
        long j4;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                MediaCodec mediaCodec = this.b.n;
                if (mediaCodec != null) {
                    try {
                        Bundle bundle = new Bundle();
                        bundle.putInt("request-sync", 0);
                        mediaCodec.setParameters(bundle);
                        return;
                    } catch (IllegalStateException unused) {
                        return;
                    }
                }
                return;
            case 1:
                q3aVar = this.b;
                q3aVar.getClass();
                MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                boolean z3 = false;
                while (!z3) {
                    try {
                        try {
                        } catch (RuntimeException e) {
                            if (!q3aVar.v) {
                                q3aVar.q(e);
                            } else {
                                q3aVar.f.a("video drain failed while stopping", e);
                            }
                        }
                        if (!q3aVar.w) {
                            int dequeueOutputBuffer = q3aVar.n.dequeueOutputBuffer(bufferInfo, 10000L);
                            if (dequeueOutputBuffer == -2) {
                                q3aVar.u(q3aVar.n.getOutputFormat(), true);
                            } else if (dequeueOutputBuffer >= 0) {
                                if (bufferInfo.size > 0 && (bufferInfo.flags & 2) == 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    if (bufferInfo.presentationTimeUs < q3aVar.B) {
                                        q3aVar.I++;
                                        q3aVar.G += bufferInfo.size;
                                        q3aVar.o(true, bufferInfo);
                                        q3aVar.n(bufferInfo.presentationTimeUs);
                                        q3aVar.x(true, q3aVar.n.getOutputBuffer(dequeueOutputBuffer), bufferInfo);
                                    } else {
                                        q3aVar.b0++;
                                    }
                                }
                                if ((bufferInfo.flags & 4) != 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                q3aVar.n.releaseOutputBuffer(dequeueOutputBuffer, false);
                            }
                        } else {
                            return;
                        }
                    } finally {
                    }
                }
                return;
            default:
                q3aVar = this.b;
                q3aVar.getClass();
                Process.setThreadPriority(-16);
                MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                long j5 = Long.MIN_VALUE;
                boolean z4 = false;
                long j6 = Long.MIN_VALUE;
                long j7 = 0;
                while (!z2) {
                    try {
                        try {
                            if (!q3aVar.w) {
                                if (z4) {
                                    j = 10000;
                                } else {
                                    j = 0;
                                }
                                z2 = q3aVar.d(bufferInfo2, j);
                                if (!z2) {
                                    int dequeueInputBuffer = q3aVar.o.dequeueInputBuffer(10000L);
                                    if (dequeueInputBuffer >= 0) {
                                        if (q3aVar.v) {
                                            if (j6 == j5) {
                                                j3 = 0;
                                            } else {
                                                j3 = j6 + ((1000000 * j7) / 48000);
                                            }
                                            q3aVar.o.queueInputBuffer(dequeueInputBuffer, 0, 0, j3, 4);
                                            z4 = true;
                                        } else {
                                            ByteBuffer inputBuffer = q3aVar.o.getInputBuffer(dequeueInputBuffer);
                                            if (inputBuffer == null) {
                                                q3aVar.o.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 0);
                                            } else {
                                                inputBuffer.clear();
                                                j2 = j5;
                                                int read = q3aVar.p.read(inputBuffer, Math.min(inputBuffer.remaining(), 2048));
                                                if (read <= 0) {
                                                    if (read < 0) {
                                                        int i = q3aVar.X + 1;
                                                        q3aVar.X = i;
                                                        if (read == -6 || i >= 3) {
                                                            throw new IllegalStateException("AudioRecord read failed: " + read);
                                                        }
                                                    } else {
                                                        q3aVar.Y++;
                                                    }
                                                    if (j6 == j2) {
                                                        j4 = 0;
                                                    } else {
                                                        j4 = j6 + ((1000000 * j7) / 48000);
                                                    }
                                                    q3aVar.o.queueInputBuffer(dequeueInputBuffer, 0, 0, j4, 0);
                                                } else {
                                                    int i2 = read / 2;
                                                    if (j6 == j2) {
                                                        long t = q3aVar.t(i2);
                                                        r3a r3aVar = q3aVar.f;
                                                        StringBuilder sb = new StringBuilder();
                                                        sb.append("first audio input: basePtsUs=");
                                                        sb.append(t);
                                                        sb.append(", frames=");
                                                        sb.append(i2);
                                                        sb.append(", timestampSource=");
                                                        if (Build.VERSION.SDK_INT >= 24) {
                                                            str = "AudioTimestamp";
                                                        } else {
                                                            str = "read completion";
                                                        }
                                                        sb.append(str);
                                                        r3aVar.b(sb.toString());
                                                        j6 = t;
                                                    }
                                                    q3aVar.o.queueInputBuffer(dequeueInputBuffer, 0, i2 << 1, j6 + ((1000000 * j7) / 48000), 0);
                                                    j7 += i2;
                                                    q3aVar.i();
                                                }
                                                j5 = j2;
                                            }
                                        }
                                    }
                                    j2 = j5;
                                    j5 = j2;
                                }
                            }
                        } catch (RuntimeException e2) {
                            if (!q3aVar.v) {
                                q3aVar.q(e2);
                            } else {
                                q3aVar.f.a("audio capture failed while stopping", e2);
                            }
                        }
                        return;
                    } finally {
                    }
                }
                return;
        }
    }
}
