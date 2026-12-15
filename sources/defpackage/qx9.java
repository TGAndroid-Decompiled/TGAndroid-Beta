package defpackage;

import android.os.SystemClock;
import java.io.File;
import java.io.IOException;
public final class qx9 implements Runnable {
    public final byte a;
    public final fy9 b;

    public qx9(fy9 fy9Var, byte b) {
        this.a = b;
        this.b = fy9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                fy9 fy9Var = this.b;
                zw9 zw9Var = fy9Var.V;
                File file = fy9Var.W;
                if (zw9Var != null) {
                    try {
                        synchronized (zw9Var) {
                            zw9Var.x = true;
                            try {
                                zw9Var.g();
                            } finally {
                                zw9Var.x = false;
                            }
                        }
                    } catch (IOException unused) {
                    }
                    h9f.c(zw9Var.a);
                }
                if (file != null) {
                    h9f.c(file);
                    return;
                }
                return;
            case 1:
                fy9 fy9Var2 = this.b;
                if (fy9Var2.b0 == 3) {
                    fy9Var2.q();
                    return;
                }
                return;
            case 2:
                fy9 fy9Var3 = this.b;
                int i = fy9Var3.b0;
                if (i == 2 || i == 6) {
                    fy9Var3.K = SystemClock.elapsedRealtime();
                    qw9 qw9Var = fy9Var3.m;
                    qw9Var.b("recording started: retainedDurationMs=" + fy9Var3.J);
                    fy9Var3.x(3);
                    long j = ((long) fy9Var3.r) - fy9Var3.J;
                    if (j > 0 && !fy9Var3.E) {
                        fy9Var3.i.postDelayed(fy9Var3.Y, j);
                        return;
                    }
                    fy9Var3.E = false;
                    fy9Var3.q();
                    return;
                }
                return;
            default:
                fy9 fy9Var4 = this.b;
                fy9Var4.F = false;
                qw9 qw9Var2 = fy9Var4.m;
                qw9Var2.b("recording segment stopped: state=" + ps9.A(fy9Var4.b0) + ", retainedDurationMs=" + fy9Var4.J);
                if (fy9Var4.D) {
                    fy9Var4.D = false;
                    fy9Var4.i();
                    return;
                } else if (fy9Var4.B) {
                    fy9Var4.B = false;
                    boolean z = fy9Var4.C;
                    fy9Var4.j.execute(new ni7(fy9Var4, fy9Var4.V, z, fy9Var4.U, (byte) 13));
                    return;
                } else if (fy9Var4.b0 == 4) {
                    try {
                        File d = fy9Var4.d("round_video_preview_");
                        fy9Var4.W = d;
                        fy9Var4.O = System.nanoTime();
                        qw9 qw9Var3 = fy9Var4.m;
                        qw9Var3.b("preview snapshot started: file=" + d.getName());
                        fy9Var4.j.execute(new eq9(fy9Var4, fy9Var4.V, d, (byte) 7));
                        return;
                    } catch (IOException e) {
                        fy9Var4.h(e);
                        return;
                    }
                } else {
                    return;
                }
        }
    }
}
