package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class bo7 implements Runnable {
    public final byte a;
    public final qo7 b;

    public bo7(qo7 qo7Var, byte b) {
        this.a = b;
        this.b = qo7Var;
    }

    @Override
    public final void run() {
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        long j;
        boolean z5;
        byte b = this.a;
        r4d r4dVar = null;
        r3 = null;
        fl6 fl6Var = null;
        qo7 qo7Var = this.b;
        switch (b) {
            case 0:
                qo7Var.R = null;
                qo7Var.w0(2, true);
                return;
            case 1:
                LaunchActivity launchActivity = LaunchActivity.H1;
                if (launchActivity != null) {
                    r4dVar = launchActivity.g1;
                }
                if ((r4dVar == null || r4dVar.c <= 0) && qo7Var.O != (i = qo7Var.P)) {
                    qo7Var.O = i;
                    qo7Var.K0(false);
                    return;
                }
                return;
            case 2:
                qb4 qb4Var = qo7Var.a0;
                gb4[] gb4VarArr = qo7Var.Y;
                if (qo7Var.getParentLayout() != null) {
                    for (e eVar : qo7Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof fl6) {
                            fl6Var = (fl6) eVar;
                        }
                    }
                }
                if (fl6Var != null && fl6Var.c0() == qo7Var) {
                    z = true;
                } else {
                    z = false;
                }
                if (hb4.e(fl6Var) && !hb4.b(qo7Var)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z && z2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                qb4Var.c(z2, z3, z4, hb4.l(qo7Var));
                if (!z && qo7Var.c0) {
                    qb4Var.b();
                }
                qo7Var.c0 = z;
                boolean z6 = false;
                for (int i2 = 0; i2 < gb4VarArr.length; i2++) {
                    if (z2 && hb4.d(qo7Var.b[i2].f)) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z6 |= z5;
                    qo7Var.M0(i2);
                    gb4VarArr[i2].a.b(z5);
                    gb4VarArr[i2].a.c();
                }
                bo7 bo7Var = qo7Var.Z;
                if (!z6 && !z3) {
                    j = 400;
                } else {
                    j = 100;
                }
                hm.d3(bo7Var, j);
                return;
            case 3:
                qo7Var.H.setVisibility(8);
                return;
            default:
                qo7Var.j0();
                return;
        }
    }
}
