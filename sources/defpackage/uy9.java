package defpackage;

import android.os.SystemClock;
import java.io.File;
import java.io.IOException;
public final class uy9 implements Runnable {
    public final byte a;
    public final iz9 b;

    public uy9(iz9 iz9Var, byte b) {
        this.a = b;
        this.b = iz9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                iz9 iz9Var = this.b;
                cy9 cy9Var = iz9Var.c0;
                File file = iz9Var.d0;
                if (cy9Var != null) {
                    try {
                        synchronized (cy9Var) {
                            cy9Var.y = true;
                            try {
                                cy9Var.g();
                            } finally {
                                cy9Var.y = false;
                            }
                        }
                    } catch (IOException unused) {
                    }
                    g0i.c(cy9Var.a);
                }
                if (file != null) {
                    g0i.c(file);
                    return;
                }
                return;
            case 1:
                iz9 iz9Var2 = this.b;
                if (iz9Var2.l0 == 3) {
                    iz9Var2.x();
                    return;
                }
                return;
            case 2:
                iz9 iz9Var3 = this.b;
                int i = iz9Var3.l0;
                if (i == 2 || i == 6) {
                    iz9Var3.O = SystemClock.elapsedRealtime();
                    lx9 lx9Var = iz9Var3.o;
                    lx9Var.b("recording started: retainedDurationMs=" + iz9Var3.N);
                    iz9Var3.F(3);
                    long j = ((long) iz9Var3.t) - iz9Var3.N;
                    if (j > 0 && !iz9Var3.I) {
                        iz9Var3.i.postDelayed(iz9Var3.f0, j);
                        return;
                    }
                    iz9Var3.I = false;
                    iz9Var3.x();
                    return;
                }
                return;
            default:
                iz9 iz9Var4 = this.b;
                iz9Var4.J = false;
                iz9Var4.i0 = false;
                lx9 lx9Var2 = iz9Var4.o;
                lx9Var2.b("recording segment stopped: state=" + y69.B(iz9Var4.l0) + ", retainedDurationMs=" + iz9Var4.N);
                if (iz9Var4.H) {
                    iz9Var4.H = false;
                    iz9Var4.m();
                    return;
                } else if (iz9Var4.F) {
                    iz9Var4.F = false;
                    boolean z = iz9Var4.G;
                    iz9Var4.j.execute(new pj7(iz9Var4, iz9Var4.c0, z, iz9Var4.b0, (byte) 13));
                    return;
                } else if (iz9Var4.l0 == 4) {
                    iz9Var4.f();
                    return;
                } else {
                    return;
                }
        }
    }
}
