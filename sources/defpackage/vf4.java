package defpackage;

import org.telegram.messenger.a;
public final class vf4 implements Runnable {
    public final byte a;
    public final ag4 b;
    public final boolean c;

    public vf4(ag4 ag4Var, boolean z, byte b) {
        this.a = b;
        this.b = ag4Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        ag4 ag4Var = this.b;
        switch (b) {
            case 0:
                try {
                    ag4Var.k(0, z, false);
                    return;
                } catch (Exception unused) {
                    ag4Var.j(0, false);
                    return;
                }
            case 1:
                String str = ag4Var.M0;
                if (z21.a) {
                    ug4.b("finished downloading file to " + ag4Var.I0 + " time = " + (System.currentTimeMillis() - ag4Var.a1) + " dc = " + ag4Var.S + " size = " + nm.j0(ag4Var.a0, false, false));
                }
                if (z) {
                    int i = ag4Var.Y0;
                    if (i == 50331648) {
                        ubb.c(ag4Var.Q).g(a.f(), 3, 1);
                    } else if (i == 33554432) {
                        ubb.c(ag4Var.Q).g(a.f(), 2, 1);
                    } else if (i == 16777216) {
                        ubb.c(ag4Var.Q).g(a.f(), 4, 1);
                    } else if (i == 67108864) {
                        if (str != null && (str.toLowerCase().endsWith("mp3") || str.toLowerCase().endsWith("m4a"))) {
                            ubb.c(ag4Var.Q).g(a.f(), 7, 1);
                        } else {
                            ubb.c(ag4Var.Q).g(a.f(), 5, 1);
                        }
                    }
                }
                ag4Var.f0.c(ag4Var, ag4Var.I0);
                return;
            default:
                ag4Var.P = 0L;
                ag4Var.e(null, true, true);
                ag4Var.y = z;
                if (ag4Var.i0 != 0 && !ag4Var.e && !ag4Var.j && !ag4Var.q0) {
                    ag4Var.t();
                }
                ag4Var.s(-1);
                return;
        }
    }
}
