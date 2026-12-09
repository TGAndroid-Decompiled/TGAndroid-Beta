package defpackage;

import org.telegram.ui.ActionBar.e;
public final class v04 implements Runnable {
    public final byte a;
    public final w04 b;

    public v04(w04 w04Var, byte b) {
        this.a = b;
        this.b = w04Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w04 w04Var = this.b;
        switch (b) {
            case 0:
                w04Var.f.dismiss();
                return;
            default:
                y04 y04Var = w04Var.f;
                y04Var.dismiss();
                e eVar = y04Var.i1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    kwb.x(null, 2131754428, m41.b0(eVar), null);
                    return;
                }
                return;
        }
    }
}
