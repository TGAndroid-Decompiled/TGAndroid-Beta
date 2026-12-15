package defpackage;

import org.telegram.ui.ActionBar.e;
public final class j14 implements Runnable {
    public final byte a;
    public final k14 b;

    public j14(k14 k14Var, byte b) {
        this.a = b;
        this.b = k14Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k14 k14Var = this.b;
        switch (b) {
            case 0:
                k14Var.f.dismiss();
                return;
            default:
                m14 m14Var = k14Var.f;
                m14Var.dismiss();
                e eVar = m14Var.i1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    n4c.x(null, 2131754428, m41.b0(eVar), null);
                    return;
                }
                return;
        }
    }
}
