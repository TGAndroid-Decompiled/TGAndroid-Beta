package defpackage;

import org.telegram.ui.ActionBar.e;
public final class sy9 implements shc {
    public final byte a;
    public final wy9 b;

    public sy9(wy9 wy9Var, byte b) {
        this.a = b;
        this.b = wy9Var;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        wy9 wy9Var = this.b;
        switch (b) {
            case 0:
                vy9 vy9Var = (vy9) obj;
                wy9Var.I = null;
                wy9Var.F = vy9Var;
                if (vy9Var != null) {
                    z = true;
                } else {
                    z = false;
                }
                wy9Var.E = z;
                wy9Var.a();
                wy9Var.invalidate();
                dfb dfbVar = wy9Var.b;
                if (dfbVar != null) {
                    dfbVar.run();
                    return;
                }
                return;
            default:
                e eVar = (e) obj;
                vy9 vy9Var2 = wy9Var.F;
                if (vy9Var2 != null || eVar == null) {
                    vy9Var2.c(eVar);
                    return;
                }
                return;
        }
    }
}
