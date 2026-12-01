package defpackage;

import org.telegram.ui.ActionBar.e;
public final class qz3 implements Runnable {
    public final byte a;
    public final rz3 b;

    public qz3(rz3 rz3Var, byte b) {
        this.a = b;
        this.b = rz3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rz3 rz3Var = this.b;
        switch (b) {
            case 0:
                rz3Var.f.dismiss();
                return;
            default:
                tz3 tz3Var = rz3Var.f;
                tz3Var.dismiss();
                e eVar = tz3Var.i1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    psb.y(null, 2131754428, p31.b0(eVar), null);
                    return;
                }
                return;
        }
    }
}
