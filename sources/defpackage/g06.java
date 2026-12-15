package defpackage;

import android.view.KeyEvent;
public final class g06 implements m8 {
    public final byte a;
    public final s06 b;

    public g06(s06 s06Var, byte b) {
        this.a = b;
        this.b = s06Var;
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        l06 l06Var;
        l06 l06Var2;
        byte b = this.a;
        s06 s06Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (l06Var = s06Var.m) != null && l06Var.isShowing()) {
                    s06Var.v();
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (l06Var2 = s06Var.m) != null && l06Var2.isShowing()) {
                    s06Var.v();
                    return;
                }
                return;
        }
    }
}
