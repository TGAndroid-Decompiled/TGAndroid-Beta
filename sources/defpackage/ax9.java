package defpackage;

import android.os.SystemClock;
import java.io.File;
import java.io.IOException;
public final class ax9 implements Runnable {
    public final byte a;
    public final ox9 b;

    public ax9(ox9 ox9Var, byte b) {
        this.a = b;
        this.b = ox9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ox9 ox9Var = this.b;
                iw9 iw9Var = ox9Var.c0;
                File file = ox9Var.d0;
                if (iw9Var != null) {
                    try {
                        synchronized (iw9Var) {
                            iw9Var.y = true;
                            try {
                                iw9Var.g();
                            } finally {
                                iw9Var.y = false;
                            }
                        }
                    } catch (IOException unused) {
                    }
                    owh.c(iw9Var.a);
                }
                if (file != null) {
                    owh.c(file);
                    return;
                }
                return;
            case 1:
                ox9 ox9Var2 = this.b;
                if (ox9Var2.l0 == 3) {
                    ox9Var2.x();
                    return;
                }
                return;
            case 2:
                ox9 ox9Var3 = this.b;
                int i = ox9Var3.l0;
                if (i == 2 || i == 6) {
                    ox9Var3.O = SystemClock.elapsedRealtime();
                    rv9 rv9Var = ox9Var3.o;
                    rv9Var.b("recording started: retainedDurationMs=" + ox9Var3.N);
                    ox9Var3.F(3);
                    long j = ((long) ox9Var3.t) - ox9Var3.N;
                    if (j > 0 && !ox9Var3.I) {
                        ox9Var3.i.postDelayed(ox9Var3.f0, j);
                        return;
                    }
                    ox9Var3.I = false;
                    ox9Var3.x();
                    return;
                }
                return;
            default:
                ox9 ox9Var4 = this.b;
                ox9Var4.J = false;
                ox9Var4.i0 = false;
                rv9 rv9Var2 = ox9Var4.o;
                rv9Var2.b("recording segment stopped: state=" + g59.B(ox9Var4.l0) + ", retainedDurationMs=" + ox9Var4.N);
                if (ox9Var4.H) {
                    ox9Var4.H = false;
                    ox9Var4.m();
                    return;
                } else if (ox9Var4.F) {
                    ox9Var4.F = false;
                    boolean z = ox9Var4.G;
                    ox9Var4.j.execute(new ki7(ox9Var4, ox9Var4.c0, z, ox9Var4.b0, (byte) 13));
                    return;
                } else if (ox9Var4.l0 == 4) {
                    ox9Var4.f();
                    return;
                } else {
                    return;
                }
        }
    }
}
