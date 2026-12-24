package defpackage;

import android.view.KeyEvent;
public final class hc6 implements m8, vd {
    public final byte a;
    public final oc6 b;

    public hc6(oc6 oc6Var, byte b) {
        this.a = b;
        this.b = oc6Var;
    }

    @Override
    public final void m(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            oc6 oc6Var = this.b;
            if (oc6Var.s.isShowing()) {
                oc6Var.s.d(true);
            }
        }
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        oc6 oc6Var = this.b;
        switch (b) {
            case 1:
                nc6 nc6Var = oc6Var.r;
                if (nc6Var != null) {
                    nc6Var.d();
                    return;
                }
                return;
            default:
                nc6 nc6Var2 = oc6Var.r;
                if (nc6Var2 != null) {
                    nc6Var2.g();
                    return;
                }
                return;
        }
    }
}
