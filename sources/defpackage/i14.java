package defpackage;

import org.telegram.ui.ActionBar.e;
public final class i14 implements Runnable {
    public final byte a;
    public final j14 b;

    public i14(j14 j14Var, byte b) {
        this.a = b;
        this.b = j14Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j14 j14Var = this.b;
        switch (b) {
            case 0:
                j14Var.f.dismiss();
                return;
            default:
                l14 l14Var = j14Var.f;
                l14Var.dismiss();
                e eVar = l14Var.i1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    j4c.x(null, 2131754428, m41.b0(eVar), null);
                    return;
                }
                return;
        }
    }
}
