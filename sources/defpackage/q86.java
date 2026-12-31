package defpackage;

import android.view.KeyEvent;
public final class q86 implements m8, te {
    public final byte a;
    public final w86 b;

    public q86(w86 w86Var, byte b) {
        this.a = b;
        this.b = w86Var;
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            w86 w86Var = this.b;
            if (w86Var.s.isShowing()) {
                w86Var.s.d(true);
            }
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        w86 w86Var = this.b;
        switch (b) {
            case 1:
                v86 v86Var = w86Var.r;
                if (v86Var != null) {
                    v86Var.i();
                    return;
                }
                return;
            default:
                v86 v86Var2 = w86Var.r;
                if (v86Var2 != null) {
                    v86Var2.s();
                    return;
                }
                return;
        }
    }
}
