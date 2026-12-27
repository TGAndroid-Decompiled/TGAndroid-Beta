package defpackage;

import org.telegram.ui.ActionBar.e;
public final class f54 implements Runnable {
    public final byte a;
    public final g54 b;

    public f54(g54 g54Var, byte b) {
        this.a = b;
        this.b = g54Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g54 g54Var = this.b;
        switch (b) {
            case 0:
                g54Var.f.dismiss();
                return;
            default:
                i54 i54Var = g54Var.f;
                i54Var.dismiss();
                e eVar = i54Var.l1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    ayb.v(null, 2131754428, x51.b0(eVar), null);
                    return;
                }
                return;
        }
    }
}
