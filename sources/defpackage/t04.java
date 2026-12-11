package defpackage;

import org.telegram.ui.ActionBar.e;
public final class t04 implements Runnable {
    public final byte a;
    public final u04 b;

    public t04(u04 u04Var, byte b) {
        this.a = b;
        this.b = u04Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u04 u04Var = this.b;
        switch (b) {
            case 0:
                u04Var.f.dismiss();
                return;
            default:
                w04 w04Var = u04Var.f;
                w04Var.dismiss();
                e eVar = w04Var.i1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    gwb.x(null, 2131754428, m41.b0(eVar), null);
                    return;
                }
                return;
        }
    }
}
