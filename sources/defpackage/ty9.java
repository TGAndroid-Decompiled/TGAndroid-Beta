package defpackage;

import org.telegram.ui.ActionBar.e;
public final class ty9 implements vhc {
    public final byte a;
    public final xy9 b;

    public ty9(xy9 xy9Var, byte b) {
        this.a = b;
        this.b = xy9Var;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        xy9 xy9Var = this.b;
        switch (b) {
            case 0:
                wy9 wy9Var = (wy9) obj;
                xy9Var.I = null;
                xy9Var.F = wy9Var;
                if (wy9Var != null) {
                    z = true;
                } else {
                    z = false;
                }
                xy9Var.E = z;
                xy9Var.a();
                xy9Var.invalidate();
                efb efbVar = xy9Var.b;
                if (efbVar != null) {
                    efbVar.run();
                    return;
                }
                return;
            default:
                e eVar = (e) obj;
                wy9 wy9Var2 = xy9Var.F;
                if (wy9Var2 != null || eVar == null) {
                    wy9Var2.c(eVar);
                    return;
                }
                return;
        }
    }
}
