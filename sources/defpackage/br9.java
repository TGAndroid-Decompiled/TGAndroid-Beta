package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import java.nio.ByteBuffer;
public final class br9 implements Runnable {
    public final byte a;
    public final lr9 b;

    public br9(lr9 lr9Var, byte b) {
        this.a = b;
        this.b = lr9Var;
    }

    @Override
    public final void run() {
        lr9 lr9Var;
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
                lr9Var = this.b;
                lr9Var.getClass();
                MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                boolean z3 = false;
                while (!z3) {
                    try {
                        try {
                        } finally {
                        }
                    } catch (RuntimeException e) {
                        if (!lr9Var.w) {
                            lr9Var.q(e);
                        } else {
                            lr9Var.g.a("video drain failed while stopping", e);
                        }
                    }
                    if (!lr9Var.x) {
                        int dequeueOutputBuffer = lr9Var.o.dequeueOutputBuffer(bufferInfo, 10000L);
                        if (dequeueOutputBuffer == -2) {
                            lr9Var.u(lr9Var.o.getOutputFormat(), true);
                        } else if (dequeueOutputBuffer >= 0) {
                            if (bufferInfo.size > 0 && (bufferInfo.flags & 2) == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                if (bufferInfo.presentationTimeUs < lr9Var.C) {
                                    lr9Var.J++;
                                    lr9Var.H += bufferInfo.size;
                                    lr9Var.o(true, bufferInfo);
                                    lr9Var.n(bufferInfo.presentationTimeUs);
                                    lr9Var.x(true, lr9Var.o.getOutputBuffer(dequeueOutputBuffer), bufferInfo);
                                } else {
                                    lr9Var.c0++;
                                }
                            }
                            if ((bufferInfo.flags & 4) != 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            lr9Var.o.releaseOutputBuffer(dequeueOutputBuffer, false);
                        }
                    } else {
                        return;
                    }
                }
                return;
            default:
                lr9Var = this.b;
                lr9Var.getClass();
                Process.setThreadPriority(-16);
                MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                long j5 = Long.MIN_VALUE;
                boolean z4 = false;
                long j6 = Long.MIN_VALUE;
                long j7 = 0;
                while (!z2) {
                    try {
                        try {
                            if (!lr9Var.x) {
                                if (z4) {
                                    j = 10000;
                                } else {
                                    j = 0;
                                }
                                z2 = lr9Var.d(bufferInfo2, j);
                                if (!z2) {
                                    if (!z4 && (dequeueInputBuffer = lr9Var.p.dequeueInputBuffer(10000L)) >= 0) {
                                        if (lr9Var.w) {
                                            if (j6 == j5) {
                                                j3 = 0;
                                            } else {
                                                j3 = j6 + ((1000000 * j7) / 48000);
                                            }
                                            lr9Var.p.queueInputBuffer(dequeueInputBuffer, 0, 0, j3, 4);
                                            z4 = true;
                                        } else {
                                            ByteBuffer inputBuffer = lr9Var.p.getInputBuffer(dequeueInputBuffer);
                                            if (inputBuffer == null) {
                                                lr9Var.p.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 0);
                                            } else {
                                                inputBuffer.clear();
                                                j2 = j5;
                                                int read = lr9Var.q.read(inputBuffer, Math.min(inputBuffer.remaining(), 2048));
                                                if (read <= 0) {
                                                    if (read < 0) {
                                                        int i = lr9Var.Y + 1;
                                                        lr9Var.Y = i;
                                                        if (read == -6 || i >= 3) {
                                                            throw new IllegalStateException("AudioRecord read failed: " + read);
                                                        }
                                                    } else {
                                                        lr9Var.Z++;
                                                    }
                                                    if (j6 == j2) {
                                                        j4 = 0;
                                                    } else {
                                                        j4 = j6 + ((1000000 * j7) / 48000);
                                                    }
                                                    lr9Var.p.queueInputBuffer(dequeueInputBuffer, 0, 0, j4, 0);
                                                } else {
                                                    int i2 = read / 2;
                                                    if (j6 == j2) {
                                                        long t = lr9Var.t(i2);
                                                        mr9 mr9Var = lr9Var.g;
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
                                                        mr9Var.b(sb.toString());
                                                        j6 = t;
                                                    }
                                                    lr9Var.p.queueInputBuffer(dequeueInputBuffer, 0, i2 << 1, j6 + ((1000000 * j7) / 48000), 0);
                                                    j7 += i2;
                                                    lr9Var.i();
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
                            if (!lr9Var.w) {
                                lr9Var.q(e2);
                            } else {
                                lr9Var.g.a("audio capture failed while stopping", e2);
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
