package defpackage;

import org.telegram.ui.ActionBar.e;
public final class py9 implements phc {
    public final byte a;
    public final ty9 b;

    public py9(ty9 ty9Var, byte b) {
        this.a = b;
        this.b = ty9Var;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        ty9 ty9Var = this.b;
        switch (b) {
            case 0:
                sy9 sy9Var = (sy9) obj;
                ty9Var.I = null;
                ty9Var.F = sy9Var;
                if (sy9Var != null) {
                    z = true;
                } else {
                    z = false;
                }
                ty9Var.E = z;
                ty9Var.a();
                ty9Var.invalidate();
                afb afbVar = ty9Var.b;
                if (afbVar != null) {
                    afbVar.run();
                    return;
                }
                return;
            default:
                e eVar = (e) obj;
                sy9 sy9Var2 = ty9Var.F;
                if (sy9Var2 != null || eVar == null) {
                    sy9Var2.c(eVar);
                    return;
                }
                return;
        }
    }
}
