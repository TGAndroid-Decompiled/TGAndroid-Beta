package defpackage;

import org.telegram.ui.ActionBar.e;
public final class i04 implements Runnable {
    public final byte a;
    public final j04 b;

    public i04(j04 j04Var, byte b) {
        this.a = b;
        this.b = j04Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j04 j04Var = this.b;
        switch (b) {
            case 0:
                j04Var.f.dismiss();
                return;
            default:
                l04 l04Var = j04Var.f;
                l04Var.dismiss();
                e eVar = l04Var.l1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    loa.v(null, 2131754428, j41.b0(eVar), null);
                    return;
                }
                return;
        }
    }
}
