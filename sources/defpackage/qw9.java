package defpackage;

import android.os.SystemClock;
import java.io.File;
import java.io.IOException;
public final class qw9 implements Runnable {
    public final byte a;
    public final fx9 b;

    public qw9(fx9 fx9Var, byte b) {
        this.a = b;
        this.b = fx9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                fx9 fx9Var = this.b;
                zv9 zv9Var = fx9Var.V;
                File file = fx9Var.W;
                if (zv9Var != null) {
                    try {
                        synchronized (zv9Var) {
                            zv9Var.x = true;
                            try {
                                zv9Var.g();
                            } finally {
                                zv9Var.x = false;
                            }
                        }
                    } catch (IOException unused) {
                    }
                    k7f.c(zv9Var.a);
                }
                if (file != null) {
                    k7f.c(file);
                    return;
                }
                return;
            case 1:
                fx9 fx9Var2 = this.b;
                if (fx9Var2.b0 == 3) {
                    fx9Var2.q();
                    return;
                }
                return;
            case 2:
                fx9 fx9Var3 = this.b;
                int i = fx9Var3.b0;
                if (i == 2 || i == 6) {
                    fx9Var3.K = SystemClock.elapsedRealtime();
                    qv9 qv9Var = fx9Var3.m;
                    qv9Var.b("recording started: retainedDurationMs=" + fx9Var3.J);
                    fx9Var3.x(3);
                    long j = ((long) fx9Var3.r) - fx9Var3.J;
                    if (j > 0 && !fx9Var3.E) {
                        fx9Var3.i.postDelayed(fx9Var3.Y, j);
                        return;
                    }
                    fx9Var3.E = false;
                    fx9Var3.q();
                    return;
                }
                return;
            default:
                fx9 fx9Var4 = this.b;
                fx9Var4.F = false;
                qv9 qv9Var2 = fx9Var4.m;
                qv9Var2.b("recording segment stopped: state=" + op9.A(fx9Var4.b0) + ", retainedDurationMs=" + fx9Var4.J);
                if (fx9Var4.D) {
                    fx9Var4.D = false;
                    fx9Var4.i();
                    return;
                } else if (fx9Var4.B) {
                    fx9Var4.B = false;
                    boolean z = fx9Var4.C;
                    fx9Var4.j.execute(new nh7(fx9Var4, fx9Var4.V, z, fx9Var4.U, (byte) 14));
                    return;
                } else if (fx9Var4.b0 == 4) {
                    try {
                        File d = fx9Var4.d("round_video_preview_");
                        fx9Var4.W = d;
                        fx9Var4.O = System.nanoTime();
                        qv9 qv9Var3 = fx9Var4.m;
                        qv9Var3.b("preview snapshot started: file=" + d.getName());
                        fx9Var4.j.execute(new zt9(fx9Var4, fx9Var4.V, d, (byte) 4));
                        return;
                    } catch (IOException e) {
                        fx9Var4.h(e);
                        return;
                    }
                } else {
                    return;
                }
        }
    }
}
