package defpackage;

import android.os.SystemClock;
import java.io.File;
import java.io.IOException;
public final class ot9 implements Runnable {
    public final byte a;
    public final du9 b;

    public ot9(du9 du9Var, byte b) {
        this.a = b;
        this.b = du9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                du9 du9Var = this.b;
                xs9 xs9Var = du9Var.V;
                File file = du9Var.W;
                if (xs9Var != null) {
                    try {
                        synchronized (xs9Var) {
                            xs9Var.x = true;
                            try {
                                xs9Var.g();
                            } finally {
                                xs9Var.x = false;
                            }
                        }
                    } catch (IOException unused) {
                    }
                    u3f.c(xs9Var.a);
                }
                if (file != null) {
                    u3f.c(file);
                    return;
                }
                return;
            case 1:
                du9 du9Var2 = this.b;
                if (du9Var2.b0 == 3) {
                    du9Var2.q();
                    return;
                }
                return;
            case 2:
                du9 du9Var3 = this.b;
                int i = du9Var3.b0;
                if (i == 2 || i == 6) {
                    du9Var3.K = SystemClock.elapsedRealtime();
                    os9 os9Var = du9Var3.m;
                    os9Var.b("recording started: retainedDurationMs=" + du9Var3.J);
                    du9Var3.x(3);
                    long j = ((long) du9Var3.r) - du9Var3.J;
                    if (j > 0 && !du9Var3.E) {
                        du9Var3.i.postDelayed(du9Var3.Y, j);
                        return;
                    }
                    du9Var3.E = false;
                    du9Var3.q();
                    return;
                }
                return;
            default:
                du9 du9Var4 = this.b;
                du9Var4.F = false;
                os9 os9Var2 = du9Var4.m;
                os9Var2.b("recording segment stopped: state=" + nm9.A(du9Var4.b0) + ", retainedDurationMs=" + du9Var4.J);
                if (du9Var4.D) {
                    du9Var4.D = false;
                    du9Var4.i();
                    return;
                } else if (du9Var4.B) {
                    du9Var4.B = false;
                    boolean z = du9Var4.C;
                    du9Var4.j.execute(new we7(du9Var4, du9Var4.V, z, du9Var4.U, (byte) 12));
                    return;
                } else if (du9Var4.b0 == 4) {
                    try {
                        File d = du9Var4.d("round_video_preview_");
                        du9Var4.W = d;
                        du9Var4.O = System.nanoTime();
                        os9 os9Var3 = du9Var4.m;
                        os9Var3.b("preview snapshot started: file=" + d.getName());
                        du9Var4.j.execute(new sr9(du9Var4, du9Var4.V, d, (byte) 3));
                        return;
                    } catch (IOException e) {
                        du9Var4.h(e);
                        return;
                    }
                } else {
                    return;
                }
        }
    }
}
