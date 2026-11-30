package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class hn7 implements Runnable {
    public final byte a;
    public final zn7 b;

    public hn7(zn7 zn7Var, byte b) {
        this.a = b;
        this.b = zn7Var;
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
        g4d g4dVar = null;
        r3 = null;
        kk6 kk6Var = null;
        zn7 zn7Var = this.b;
        switch (b) {
            case 0:
                zn7Var.R = null;
                zn7Var.B0(2, true);
                return;
            case 1:
                LaunchActivity launchActivity = LaunchActivity.H1;
                if (launchActivity != null) {
                    g4dVar = launchActivity.g1;
                }
                if ((g4dVar == null || g4dVar.c <= 0) && zn7Var.O != (i = zn7Var.P)) {
                    zn7Var.O = i;
                    zn7Var.Q0(false);
                    return;
                }
                return;
            case 2:
                jb4 jb4Var = zn7Var.a0;
                za4[] za4VarArr = zn7Var.Y;
                if (zn7Var.getParentLayout() != null) {
                    for (e eVar : zn7Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof kk6) {
                            kk6Var = (kk6) eVar;
                        }
                    }
                }
                if (kk6Var != null && kk6Var.a0() == zn7Var) {
                    z = true;
                } else {
                    z = false;
                }
                if (ab4.e(kk6Var) && !ab4.b(zn7Var)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z && z2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (PhotoViewer.C0() && PhotoViewer.q0().V0()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                jb4Var.c(z2, z3, z4, ab4.l(zn7Var));
                if (!z && zn7Var.c0) {
                    jb4Var.b();
                }
                zn7Var.c0 = z;
                boolean z6 = false;
                for (int i2 = 0; i2 < za4VarArr.length; i2++) {
                    if (z2 && ab4.d(zn7Var.b[i2].f)) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z6 |= z5;
                    zn7Var.S0(i2);
                    za4VarArr[i2].a.b(z5);
                    za4VarArr[i2].a.c();
                }
                hn7 hn7Var = zn7Var.Z;
                if (!z6 && !z3) {
                    j = 400;
                } else {
                    j = 100;
                }
                gl.e3(hn7Var, j);
                return;
            case 3:
                zn7Var.H.setVisibility(8);
                return;
            default:
                zn7Var.i0();
                return;
        }
    }
}
