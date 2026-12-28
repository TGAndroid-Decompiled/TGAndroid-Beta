package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import java.nio.ByteBuffer;
public final class gv9 implements Runnable {
    public final byte a;
    public final qv9 b;

    public gv9(qv9 qv9Var, byte b) {
        this.a = b;
        this.b = qv9Var;
    }

    @Override
    public final void run() {
        qv9 qv9Var;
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
                qv9Var = this.b;
                qv9Var.getClass();
                MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                boolean z3 = false;
                while (!z3) {
                    try {
                        try {
                        } finally {
                        }
                    } catch (RuntimeException e) {
                        if (!qv9Var.w) {
                            qv9Var.q(e);
                        } else {
                            qv9Var.g.a("video drain failed while stopping", e);
                        }
                    }
                    if (!qv9Var.x) {
                        int dequeueOutputBuffer = qv9Var.o.dequeueOutputBuffer(bufferInfo, 10000L);
                        if (dequeueOutputBuffer == -2) {
                            qv9Var.u(qv9Var.o.getOutputFormat(), true);
                        } else if (dequeueOutputBuffer >= 0) {
                            if (bufferInfo.size > 0 && (bufferInfo.flags & 2) == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                if (bufferInfo.presentationTimeUs < qv9Var.C) {
                                    qv9Var.J++;
                                    qv9Var.H += bufferInfo.size;
                                    qv9Var.o(true, bufferInfo);
                                    qv9Var.n(bufferInfo.presentationTimeUs);
                                    qv9Var.x(true, qv9Var.o.getOutputBuffer(dequeueOutputBuffer), bufferInfo);
                                } else {
                                    qv9Var.c0++;
                                }
                            }
                            if ((bufferInfo.flags & 4) != 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            qv9Var.o.releaseOutputBuffer(dequeueOutputBuffer, false);
                        }
                    } else {
                        return;
                    }
                }
                return;
            default:
                qv9Var = this.b;
                qv9Var.getClass();
                Process.setThreadPriority(-16);
                MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                long j5 = Long.MIN_VALUE;
                boolean z4 = false;
                long j6 = Long.MIN_VALUE;
                long j7 = 0;
                while (!z2) {
                    try {
                        try {
                            if (!qv9Var.x) {
                                if (z4) {
                                    j = 10000;
                                } else {
                                    j = 0;
                                }
                                z2 = qv9Var.d(bufferInfo2, j);
                                if (!z2) {
                                    if (!z4 && (dequeueInputBuffer = qv9Var.p.dequeueInputBuffer(10000L)) >= 0) {
                                        if (qv9Var.w) {
                                            if (j6 == j5) {
                                                j3 = 0;
                                            } else {
                                                j3 = j6 + ((1000000 * j7) / 48000);
                                            }
                                            qv9Var.p.queueInputBuffer(dequeueInputBuffer, 0, 0, j3, 4);
                                            z4 = true;
                                        } else {
                                            ByteBuffer inputBuffer = qv9Var.p.getInputBuffer(dequeueInputBuffer);
                                            if (inputBuffer == null) {
                                                qv9Var.p.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 0);
                                            } else {
                                                inputBuffer.clear();
                                                j2 = j5;
                                                int read = qv9Var.q.read(inputBuffer, Math.min(inputBuffer.remaining(), 2048));
                                                if (read <= 0) {
                                                    if (read < 0) {
                                                        int i = qv9Var.Y + 1;
                                                        qv9Var.Y = i;
                                                        if (read == -6 || i >= 3) {
                                                            throw new IllegalStateException("AudioRecord read failed: " + read);
                                                        }
                                                    } else {
                                                        qv9Var.Z++;
                                                    }
                                                    if (j6 == j2) {
                                                        j4 = 0;
                                                    } else {
                                                        j4 = j6 + ((1000000 * j7) / 48000);
                                                    }
                                                    qv9Var.p.queueInputBuffer(dequeueInputBuffer, 0, 0, j4, 0);
                                                } else {
                                                    int i2 = read / 2;
                                                    if (j6 == j2) {
                                                        long t = qv9Var.t(i2);
                                                        rv9 rv9Var = qv9Var.g;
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
                                                        rv9Var.b(sb.toString());
                                                        j6 = t;
                                                    }
                                                    qv9Var.p.queueInputBuffer(dequeueInputBuffer, 0, i2 << 1, j6 + ((1000000 * j7) / 48000), 0);
                                                    j7 += i2;
                                                    qv9Var.i();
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
                            if (!qv9Var.w) {
                                qv9Var.q(e2);
                            } else {
                                qv9Var.g.a("audio capture failed while stopping", e2);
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
