package defpackage;

import android.os.SystemClock;
import java.io.File;
import java.io.IOException;
public final class kt9 implements Runnable {
    public final byte a;
    public final zt9 b;

    public kt9(zt9 zt9Var, byte b) {
        this.a = b;
        this.b = zt9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                zt9 zt9Var = this.b;
                ts9 ts9Var = zt9Var.V;
                File file = zt9Var.W;
                if (ts9Var != null) {
                    try {
                        synchronized (ts9Var) {
                            ts9Var.x = true;
                            try {
                                ts9Var.g();
                            } finally {
                                ts9Var.x = false;
                            }
                        }
                    } catch (IOException unused) {
                    }
                    q3f.c(ts9Var.a);
                }
                if (file != null) {
                    q3f.c(file);
                    return;
                }
                return;
            case 1:
                zt9 zt9Var2 = this.b;
                if (zt9Var2.b0 == 3) {
                    zt9Var2.q();
                    return;
                }
                return;
            case 2:
                zt9 zt9Var3 = this.b;
                int i = zt9Var3.b0;
                if (i == 2 || i == 6) {
                    zt9Var3.K = SystemClock.elapsedRealtime();
                    js9 js9Var = zt9Var3.m;
                    js9Var.b("recording started: retainedDurationMs=" + zt9Var3.J);
                    zt9Var3.x(3);
                    long j = ((long) zt9Var3.r) - zt9Var3.J;
                    if (j > 0 && !zt9Var3.E) {
                        zt9Var3.i.postDelayed(zt9Var3.Y, j);
                        return;
                    }
                    zt9Var3.E = false;
                    zt9Var3.q();
                    return;
                }
                return;
            default:
                zt9 zt9Var4 = this.b;
                zt9Var4.F = false;
                js9 js9Var2 = zt9Var4.m;
                js9Var2.b("recording segment stopped: state=" + jm9.A(zt9Var4.b0) + ", retainedDurationMs=" + zt9Var4.J);
                if (zt9Var4.D) {
                    zt9Var4.D = false;
                    zt9Var4.i();
                    return;
                } else if (zt9Var4.B) {
                    zt9Var4.B = false;
                    boolean z = zt9Var4.C;
                    zt9Var4.j.execute(new we7(zt9Var4, zt9Var4.V, z, zt9Var4.U, (byte) 12));
                    return;
                } else if (zt9Var4.b0 == 4) {
                    try {
                        File d = zt9Var4.d("round_video_preview_");
                        zt9Var4.W = d;
                        zt9Var4.O = System.nanoTime();
                        js9 js9Var3 = zt9Var4.m;
                        js9Var3.b("preview snapshot started: file=" + d.getName());
                        zt9Var4.j.execute(new ls9(zt9Var4, zt9Var4.V, d, (byte) 2));
                        return;
                    } catch (IOException e) {
                        zt9Var4.h(e);
                        return;
                    }
                } else {
                    return;
                }
        }
    }
}
