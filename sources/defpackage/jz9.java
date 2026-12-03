package defpackage;

import org.telegram.ui.ActionBar.e;
public final class jz9 implements qic {
    public final byte a;
    public final nz9 b;

    public jz9(nz9 nz9Var, byte b) {
        this.a = b;
        this.b = nz9Var;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        nz9 nz9Var = this.b;
        switch (b) {
            case 0:
                mz9 mz9Var = (mz9) obj;
                nz9Var.I = null;
                nz9Var.F = mz9Var;
                if (mz9Var != null) {
                    z = true;
                } else {
                    z = false;
                }
                nz9Var.E = z;
                nz9Var.a();
                nz9Var.invalidate();
                xfb xfbVar = nz9Var.b;
                if (xfbVar != null) {
                    xfbVar.run();
                    return;
                }
                return;
            default:
                e eVar = (e) obj;
                mz9 mz9Var2 = nz9Var.F;
                if (mz9Var2 != null || eVar == null) {
                    mz9Var2.c(eVar);
                    return;
                }
                return;
        }
    }
}
