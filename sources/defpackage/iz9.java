package defpackage;

import org.telegram.ui.ActionBar.e;
public final class iz9 implements pic {
    public final byte a;
    public final mz9 b;

    public iz9(mz9 mz9Var, byte b) {
        this.a = b;
        this.b = mz9Var;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        mz9 mz9Var = this.b;
        switch (b) {
            case 0:
                lz9 lz9Var = (lz9) obj;
                mz9Var.I = null;
                mz9Var.F = lz9Var;
                if (lz9Var != null) {
                    z = true;
                } else {
                    z = false;
                }
                mz9Var.E = z;
                mz9Var.a();
                mz9Var.invalidate();
                wfb wfbVar = mz9Var.b;
                if (wfbVar != null) {
                    wfbVar.run();
                    return;
                }
                return;
            default:
                e eVar = (e) obj;
                lz9 lz9Var2 = mz9Var.F;
                if (lz9Var2 != null || eVar == null) {
                    lz9Var2.c(eVar);
                    return;
                }
                return;
        }
    }
}
