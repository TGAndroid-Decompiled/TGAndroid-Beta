package defpackage;

import org.telegram.ui.ActionBar.e;
public final class nz3 implements Runnable {
    public final byte a;
    public final oz3 b;

    public nz3(oz3 oz3Var, byte b) {
        this.a = b;
        this.b = oz3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oz3 oz3Var = this.b;
        switch (b) {
            case 0:
                oz3Var.f.dismiss();
                return;
            default:
                qz3 qz3Var = oz3Var.f;
                qz3Var.dismiss();
                e eVar = qz3Var.m1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    yqb.x(null, 2131754428, d41.b0(eVar), null);
                    return;
                }
                return;
        }
    }
}
