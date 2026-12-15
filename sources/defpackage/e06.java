package defpackage;

import android.view.KeyEvent;
public final class e06 implements m8 {
    public final byte a;
    public final q06 b;

    public e06(q06 q06Var, byte b) {
        this.a = b;
        this.b = q06Var;
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        j06 j06Var;
        j06 j06Var2;
        byte b = this.a;
        q06 q06Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (j06Var = q06Var.m) != null && j06Var.isShowing()) {
                    q06Var.v();
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (j06Var2 = q06Var.m) != null && j06Var2.isShowing()) {
                    q06Var.v();
                    return;
                }
                return;
        }
    }
}
