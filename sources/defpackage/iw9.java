package defpackage;

import org.telegram.ui.ActionBar.e;
public final class iw9 implements gfc {
    public final byte a;
    public final mw9 b;

    public iw9(mw9 mw9Var, byte b) {
        this.a = b;
        this.b = mw9Var;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        mw9 mw9Var = this.b;
        switch (b) {
            case 0:
                lw9 lw9Var = (lw9) obj;
                mw9Var.I = null;
                mw9Var.F = lw9Var;
                if (lw9Var != null) {
                    z = true;
                } else {
                    z = false;
                }
                mw9Var.E = z;
                mw9Var.a();
                mw9Var.invalidate();
                tcb tcbVar = mw9Var.b;
                if (tcbVar != null) {
                    tcbVar.run();
                    return;
                }
                return;
            default:
                e eVar = (e) obj;
                lw9 lw9Var2 = mw9Var.F;
                if (lw9Var2 != null || eVar == null) {
                    lw9Var2.c(eVar);
                    return;
                }
                return;
        }
    }
}
