package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import java.nio.ByteBuffer;
public final class v4a implements Runnable {
    public final byte a;
    public final f5a b;

    public v4a(f5a f5aVar, byte b) {
        this.a = b;
        this.b = f5aVar;
    }

    @Override
    public final void run() {
        f5a f5aVar;
        boolean z;
        long j;
        long j2;
        long j3;
        String str;
        long j4;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                MediaCodec mediaCodec = this.b.o;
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
                f5aVar = this.b;
                f5aVar.getClass();
                MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                boolean z3 = false;
                while (!z3) {
                    try {
                        try {
                        } catch (RuntimeException e) {
                            if (!f5aVar.w) {
                                f5aVar.q(e);
                            } else {
                                f5aVar.g.a("video drain failed while stopping", e);
                            }
                        }
                        if (!f5aVar.x) {
                            int dequeueOutputBuffer = f5aVar.o.dequeueOutputBuffer(bufferInfo, 10000L);
                            if (dequeueOutputBuffer == -2) {
                                f5aVar.u(f5aVar.o.getOutputFormat(), true);
                            } else if (dequeueOutputBuffer >= 0) {
                                if (bufferInfo.size > 0 && (bufferInfo.flags & 2) == 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    if (bufferInfo.presentationTimeUs < f5aVar.C) {
                                        f5aVar.J++;
                                        f5aVar.H += bufferInfo.size;
                                        f5aVar.o(true, bufferInfo);
                                        f5aVar.n(bufferInfo.presentationTimeUs);
                                        f5aVar.x(true, f5aVar.o.getOutputBuffer(dequeueOutputBuffer), bufferInfo);
                                    } else {
                                        f5aVar.c0++;
                                    }
                                }
                                if ((bufferInfo.flags & 4) != 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                f5aVar.o.releaseOutputBuffer(dequeueOutputBuffer, false);
                            }
                        } else {
                            return;
                        }
                    } finally {
                    }
                }
                return;
            default:
                f5aVar = this.b;
                f5aVar.getClass();
                Process.setThreadPriority(-16);
                MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                long j5 = Long.MIN_VALUE;
                boolean z4 = false;
                long j6 = Long.MIN_VALUE;
                long j7 = 0;
                while (!z2) {
                    try {
                        try {
                            if (!f5aVar.x) {
                                if (z4) {
                                    j = 10000;
                                } else {
                                    j = 0;
                                }
                                z2 = f5aVar.d(bufferInfo2, j);
                                if (!z2) {
                                    int dequeueInputBuffer = f5aVar.p.dequeueInputBuffer(10000L);
                                    if (dequeueInputBuffer >= 0) {
                                        if (f5aVar.w) {
                                            if (j6 == j5) {
                                                j3 = 0;
                                            } else {
                                                j3 = j6 + ((1000000 * j7) / 48000);
                                            }
                                            f5aVar.p.queueInputBuffer(dequeueInputBuffer, 0, 0, j3, 4);
                                            z4 = true;
                                        } else {
                                            ByteBuffer inputBuffer = f5aVar.p.getInputBuffer(dequeueInputBuffer);
                                            if (inputBuffer == null) {
                                                f5aVar.p.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 0);
                                            } else {
                                                inputBuffer.clear();
                                                j2 = j5;
                                                int read = f5aVar.q.read(inputBuffer, Math.min(inputBuffer.remaining(), 2048));
                                                if (read <= 0) {
                                                    if (read < 0) {
                                                        int i = f5aVar.Y + 1;
                                                        f5aVar.Y = i;
                                                        if (read == -6 || i >= 3) {
                                                            throw new IllegalStateException("AudioRecord read failed: " + read);
                                                        }
                                                    } else {
                                                        f5aVar.Z++;
                                                    }
                                                    if (j6 == j2) {
                                                        j4 = 0;
                                                    } else {
                                                        j4 = j6 + ((1000000 * j7) / 48000);
                                                    }
                                                    f5aVar.p.queueInputBuffer(dequeueInputBuffer, 0, 0, j4, 0);
                                                } else {
                                                    int i2 = read / 2;
                                                    if (j6 == j2) {
                                                        long t = f5aVar.t(i2);
                                                        g5a g5aVar = f5aVar.g;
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
                                                        g5aVar.b(sb.toString());
                                                        j6 = t;
                                                    }
                                                    f5aVar.p.queueInputBuffer(dequeueInputBuffer, 0, i2 << 1, j6 + ((1000000 * j7) / 48000), 0);
                                                    j7 += i2;
                                                    f5aVar.i();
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
                            if (!f5aVar.w) {
                                f5aVar.q(e2);
                            } else {
                                f5aVar.g.a("audio capture failed while stopping", e2);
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
