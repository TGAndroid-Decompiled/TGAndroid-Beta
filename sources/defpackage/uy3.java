package defpackage;

import org.telegram.ui.ActionBar.e;
public final class uy3 implements Runnable {
    public final byte a;
    public final vy3 b;

    public uy3(vy3 vy3Var, byte b) {
        this.a = b;
        this.b = vy3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vy3 vy3Var = this.b;
        switch (b) {
            case 0:
                vy3Var.f.dismiss();
                return;
            default:
                xy3 xy3Var = vy3Var.f;
                xy3Var.dismiss();
                e eVar = xy3Var.m1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    irb.y(null, 2131754428, e31.b0(eVar), null);
                    return;
                }
                return;
        }
    }
}
