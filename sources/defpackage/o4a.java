package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import java.nio.ByteBuffer;
public final class o4a implements Runnable {
    public final byte a;
    public final y4a b;

    public o4a(y4a y4aVar, byte b) {
        this.a = b;
        this.b = y4aVar;
    }

    @Override
    public final void run() {
        y4a y4aVar;
        boolean z;
        long j;
        long j2;
        int dequeueInputBuffer;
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
                y4aVar = this.b;
                y4aVar.getClass();
                MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                boolean z3 = false;
                while (!z3) {
                    try {
                        try {
                        } finally {
                        }
                    } catch (RuntimeException e) {
                        if (!y4aVar.w) {
                            y4aVar.q(e);
                        } else {
                            y4aVar.g.a("video drain failed while stopping", e);
                        }
                    }
                    if (!y4aVar.x) {
                        int dequeueOutputBuffer = y4aVar.o.dequeueOutputBuffer(bufferInfo, 10000L);
                        if (dequeueOutputBuffer == -2) {
                            y4aVar.u(y4aVar.o.getOutputFormat(), true);
                        } else if (dequeueOutputBuffer >= 0) {
                            if (bufferInfo.size > 0 && (bufferInfo.flags & 2) == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                if (bufferInfo.presentationTimeUs < y4aVar.C) {
                                    y4aVar.J++;
                                    y4aVar.H += bufferInfo.size;
                                    y4aVar.o(true, bufferInfo);
                                    y4aVar.n(bufferInfo.presentationTimeUs);
                                    y4aVar.x(true, y4aVar.o.getOutputBuffer(dequeueOutputBuffer), bufferInfo);
                                } else {
                                    y4aVar.c0++;
                                }
                            }
                            if ((bufferInfo.flags & 4) != 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            y4aVar.o.releaseOutputBuffer(dequeueOutputBuffer, false);
                        }
                    } else {
                        return;
                    }
                }
                return;
            default:
                y4aVar = this.b;
                y4aVar.getClass();
                Process.setThreadPriority(-16);
                MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                long j5 = Long.MIN_VALUE;
                boolean z4 = false;
                long j6 = Long.MIN_VALUE;
                long j7 = 0;
                while (!z2) {
                    try {
                        try {
                            if (!y4aVar.x) {
                                if (z4) {
                                    j = 10000;
                                } else {
                                    j = 0;
                                }
                                z2 = y4aVar.d(bufferInfo2, j);
                                if (!z2) {
                                    if (!z4 && (dequeueInputBuffer = y4aVar.p.dequeueInputBuffer(10000L)) >= 0) {
                                        if (y4aVar.w) {
                                            if (j6 == j5) {
                                                j3 = 0;
                                            } else {
                                                j3 = j6 + ((1000000 * j7) / 48000);
                                            }
                                            y4aVar.p.queueInputBuffer(dequeueInputBuffer, 0, 0, j3, 4);
                                            z4 = true;
                                        } else {
                                            ByteBuffer inputBuffer = y4aVar.p.getInputBuffer(dequeueInputBuffer);
                                            if (inputBuffer == null) {
                                                y4aVar.p.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 0);
                                            } else {
                                                inputBuffer.clear();
                                                j2 = j5;
                                                int read = y4aVar.q.read(inputBuffer, Math.min(inputBuffer.remaining(), 2048));
                                                if (read <= 0) {
                                                    if (read < 0) {
                                                        int i = y4aVar.Y + 1;
                                                        y4aVar.Y = i;
                                                        if (read == -6 || i >= 3) {
                                                            throw new IllegalStateException("AudioRecord read failed: " + read);
                                                        }
                                                    } else {
                                                        y4aVar.Z++;
                                                    }
                                                    if (j6 == j2) {
                                                        j4 = 0;
                                                    } else {
                                                        j4 = j6 + ((1000000 * j7) / 48000);
                                                    }
                                                    y4aVar.p.queueInputBuffer(dequeueInputBuffer, 0, 0, j4, 0);
                                                } else {
                                                    int i2 = read / 2;
                                                    if (j6 == j2) {
                                                        long t = y4aVar.t(i2);
                                                        z4a z4aVar = y4aVar.g;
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
                                                        z4aVar.b(sb.toString());
                                                        j6 = t;
                                                    }
                                                    y4aVar.p.queueInputBuffer(dequeueInputBuffer, 0, i2 << 1, j6 + ((1000000 * j7) / 48000), 0);
                                                    j7 += i2;
                                                    y4aVar.i();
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
                            if (!y4aVar.w) {
                                y4aVar.q(e2);
                            } else {
                                y4aVar.g.a("audio capture failed while stopping", e2);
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
