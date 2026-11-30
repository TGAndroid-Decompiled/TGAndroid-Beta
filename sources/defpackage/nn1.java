package defpackage;

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.l;
public final class nn1 implements Runnable {
    public final byte a = 0;
    public final cv1 b;
    public final boolean c;
    public final long d;

    public nn1(cv1 cv1Var, long j, boolean z) {
        this.b = cv1Var;
        this.d = j;
        this.c = z;
    }

    @Override
    public final void run() {
        long j;
        long j2;
        byte b = this.a;
        long j3 = this.d;
        boolean z = this.c;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                cv1Var.p9(j3, z);
                return;
            default:
                pr1 pr1Var = cv1Var.a0;
                if (pr1Var != null) {
                    MediaController z2 = MediaController.z();
                    if (!pr1Var.N2 && !pr1Var.u3 && z2.I() && !z2.J() && z2.h1 == pr1Var.v3) {
                        pr1Var.d1 = false;
                        cx1 cx1Var = pr1Var.c1;
                        if (cx1Var != null) {
                            cx1Var.j(jz1.a, false);
                        }
                        pr1Var.x4 = true;
                        pr1Var.u3 = true;
                        az1 az1Var = pr1Var.O3;
                        if (az1Var != null) {
                            az1Var.z0(1);
                        }
                        pr1Var.D2(0, true);
                        if (z) {
                            pr1Var.P = true;
                            l lVar = pr1Var.D2;
                            if (lVar != null) {
                                lVar.E.f(1, true, false);
                            }
                            ot6 d0 = ot6.d0(pr1Var.R);
                            long j4 = pr1Var.F3;
                            cv1 cv1Var2 = pr1Var.E3;
                            if (cv1Var2 != null && cv1Var2.x4) {
                                j2 = cv1Var2.c();
                            } else {
                                j2 = 0;
                            }
                            d0.h2(j4, j2, true);
                        }
                        if (j3 > 0) {
                            j = System.currentTimeMillis() - j3;
                        } else {
                            j = z2.l1;
                        }
                        pr1Var.X1 = j;
                        hz1 hz1Var = pr1Var.Z0;
                        if (hz1Var != null) {
                            hz1Var.a(j);
                        }
                        pr1Var.j5 = true;
                        pr1Var.o2();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public nn1(cv1 cv1Var, boolean z, long j) {
        this.b = cv1Var;
        this.c = z;
        this.d = j;
    }
}
