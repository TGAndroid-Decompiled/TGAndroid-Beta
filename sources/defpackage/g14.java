package defpackage;

import org.telegram.ui.ActionBar.e;
public final class g14 implements Runnable {
    public final byte a;
    public final h14 b;

    public g14(h14 h14Var, byte b) {
        this.a = b;
        this.b = h14Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h14 h14Var = this.b;
        switch (b) {
            case 0:
                h14Var.f.dismiss();
                return;
            default:
                j14 j14Var = h14Var.f;
                j14Var.dismiss();
                e eVar = j14Var.i1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    c4c.x(null, 2131754428, m41.b0(eVar), null);
                    return;
                }
                return;
        }
    }
}
