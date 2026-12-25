package defpackage;

import android.view.KeyEvent;
public final class r66 implements m8 {
    public final byte a;
    public final d76 b;

    public r66(d76 d76Var, byte b) {
        this.a = b;
        this.b = d76Var;
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        w66 w66Var;
        w66 w66Var2;
        byte b = this.a;
        d76 d76Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (w66Var = d76Var.m) != null && w66Var.isShowing()) {
                    d76Var.v();
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (w66Var2 = d76Var.m) != null && w66Var2.isShowing()) {
                    d76Var.v();
                    return;
                }
                return;
        }
    }
}
