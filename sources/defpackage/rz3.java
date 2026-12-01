package defpackage;

import org.telegram.ui.ActionBar.e;
public final class rz3 implements Runnable {
    public final byte a;
    public final sz3 b;

    public rz3(sz3 sz3Var, byte b) {
        this.a = b;
        this.b = sz3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sz3 sz3Var = this.b;
        switch (b) {
            case 0:
                sz3Var.f.dismiss();
                return;
            default:
                uz3 uz3Var = sz3Var.f;
                uz3Var.dismiss();
                e eVar = uz3Var.i1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    nsb.y(null, 2131754428, p31.b0(eVar), null);
                    return;
                }
                return;
        }
    }
}
