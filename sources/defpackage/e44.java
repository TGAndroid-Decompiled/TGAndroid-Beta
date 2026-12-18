package defpackage;

import org.telegram.ui.ActionBar.e;
public final class e44 implements Runnable {
    public final byte a;
    public final f44 b;

    public e44(f44 f44Var, byte b) {
        this.a = b;
        this.b = f44Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f44 f44Var = this.b;
        switch (b) {
            case 0:
                f44Var.f.dismiss();
                return;
            default:
                h44 h44Var = f44Var.f;
                h44Var.dismiss();
                e eVar = h44Var.l1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    cyb.v(null, 2131754428, d51.b0(eVar), null);
                    return;
                }
                return;
        }
    }
}
