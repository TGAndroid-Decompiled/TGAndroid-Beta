package defpackage;

import org.telegram.ui.ActionBar.e;
public final class qx9 implements ngc {
    public final byte a;
    public final ux9 b;

    public qx9(ux9 ux9Var, byte b) {
        this.a = b;
        this.b = ux9Var;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        ux9 ux9Var = this.b;
        switch (b) {
            case 0:
                tx9 tx9Var = (tx9) obj;
                ux9Var.I = null;
                ux9Var.F = tx9Var;
                if (tx9Var != null) {
                    z = true;
                } else {
                    z = false;
                }
                ux9Var.E = z;
                ux9Var.a();
                ux9Var.invalidate();
                zdb zdbVar = ux9Var.b;
                if (zdbVar != null) {
                    zdbVar.run();
                    return;
                }
                return;
            default:
                e eVar = (e) obj;
                tx9 tx9Var2 = ux9Var.F;
                if (tx9Var2 != null || eVar == null) {
                    tx9Var2.c(eVar);
                    return;
                }
                return;
        }
    }
}
