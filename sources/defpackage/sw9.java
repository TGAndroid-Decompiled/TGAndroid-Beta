package defpackage;

import org.telegram.ui.ActionBar.e;
public final class sw9 implements rfc {
    public final byte a;
    public final ww9 b;

    public sw9(ww9 ww9Var, byte b) {
        this.a = b;
        this.b = ww9Var;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        ww9 ww9Var = this.b;
        switch (b) {
            case 0:
                vw9 vw9Var = (vw9) obj;
                ww9Var.I = null;
                ww9Var.F = vw9Var;
                if (vw9Var != null) {
                    z = true;
                } else {
                    z = false;
                }
                ww9Var.E = z;
                ww9Var.a();
                ww9Var.invalidate();
                bdb bdbVar = ww9Var.b;
                if (bdbVar != null) {
                    bdbVar.run();
                    return;
                }
                return;
            default:
                e eVar = (e) obj;
                vw9 vw9Var2 = ww9Var.F;
                if (vw9Var2 != null || eVar == null) {
                    vw9Var2.c(eVar);
                    return;
                }
                return;
        }
    }
}
