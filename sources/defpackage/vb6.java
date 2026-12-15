package defpackage;

import android.view.KeyEvent;
public final class vb6 implements m8, vd {
    public final byte a;
    public final cc6 b;

    public vb6(cc6 cc6Var, byte b) {
        this.a = b;
        this.b = cc6Var;
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            cc6 cc6Var = this.b;
            if (cc6Var.s.isShowing()) {
                cc6Var.s.d(true);
            }
        }
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        cc6 cc6Var = this.b;
        switch (b) {
            case 1:
                bc6 bc6Var = cc6Var.r;
                if (bc6Var != null) {
                    bc6Var.e();
                    return;
                }
                return;
            default:
                bc6 bc6Var2 = cc6Var.r;
                if (bc6Var2 != null) {
                    bc6Var2.h();
                    return;
                }
                return;
        }
    }
}
