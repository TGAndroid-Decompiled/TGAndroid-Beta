package defpackage;

import android.os.SystemClock;
import java.io.File;
import java.io.IOException;
public final class mr9 implements Runnable {
    public final byte a;
    public final bs9 b;

    public mr9(bs9 bs9Var, byte b) {
        this.a = b;
        this.b = bs9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                bs9 bs9Var = this.b;
                vq9 vq9Var = bs9Var.V;
                File file = bs9Var.W;
                if (vq9Var != null) {
                    try {
                        synchronized (vq9Var) {
                            vq9Var.x = true;
                            vq9Var.g();
                            vq9Var.x = false;
                        }
                    } catch (IOException unused) {
                    }
                    g1f.c(vq9Var.a);
                }
                if (file != null) {
                    g1f.c(file);
                    return;
                }
                return;
            case 1:
                bs9 bs9Var2 = this.b;
                if (bs9Var2.b0 == 3) {
                    bs9Var2.q();
                    return;
                }
                return;
            case 2:
                bs9 bs9Var3 = this.b;
                int i = bs9Var3.b0;
                if (i == 2 || i == 6) {
                    bs9Var3.K = SystemClock.elapsedRealtime();
                    mq9 mq9Var = bs9Var3.m;
                    mq9Var.b("recording started: retainedDurationMs=" + bs9Var3.J);
                    bs9Var3.x(3);
                    long j = ((long) bs9Var3.r) - bs9Var3.J;
                    if (j > 0 && !bs9Var3.E) {
                        bs9Var3.i.postDelayed(bs9Var3.Y, j);
                        return;
                    }
                    bs9Var3.E = false;
                    bs9Var3.q();
                    return;
                }
                return;
            default:
                bs9 bs9Var4 = this.b;
                bs9Var4.F = false;
                mq9 mq9Var2 = bs9Var4.m;
                mq9Var2.b("recording segment stopped: state=" + mk9.A(bs9Var4.b0) + ", retainedDurationMs=" + bs9Var4.J);
                if (bs9Var4.D) {
                    bs9Var4.D = false;
                    bs9Var4.i();
                    return;
                } else if (bs9Var4.B) {
                    bs9Var4.B = false;
                    boolean z = bs9Var4.C;
                    bs9Var4.j.execute(new pd7(bs9Var4, bs9Var4.V, z, bs9Var4.U, (byte) 11));
                    return;
                } else if (bs9Var4.b0 == 4) {
                    try {
                        File d = bs9Var4.d("round_video_preview_");
                        bs9Var4.W = d;
                        bs9Var4.O = System.nanoTime();
                        mq9 mq9Var3 = bs9Var4.m;
                        mq9Var3.b("preview snapshot started: file=" + d.getName());
                        bs9Var4.j.execute(new bd8(bs9Var4, bs9Var4.V, d, (byte) 27));
                        return;
                    } catch (IOException e) {
                        bs9Var4.h(e);
                        return;
                    }
                } else {
                    return;
                }
        }
    }
}
