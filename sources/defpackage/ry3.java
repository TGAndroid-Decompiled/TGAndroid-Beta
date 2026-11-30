package defpackage;

import org.telegram.ui.ActionBar.e;
public final class ry3 implements Runnable {
    public final byte a;
    public final sy3 b;

    public ry3(sy3 sy3Var, byte b) {
        this.a = b;
        this.b = sy3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sy3 sy3Var = this.b;
        switch (b) {
            case 0:
                sy3Var.f.dismiss();
                return;
            default:
                uy3 uy3Var = sy3Var.f;
                uy3Var.dismiss();
                e eVar = uy3Var.m1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    mqb.x(null, 2131754428, e31.b0(eVar), null);
                    return;
                }
                return;
        }
    }
}
