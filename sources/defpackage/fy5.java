package defpackage;

import android.view.KeyEvent;
public final class fy5 implements m8 {
    public final byte a;
    public final sy5 b;

    public fy5(sy5 sy5Var, byte b) {
        this.a = b;
        this.b = sy5Var;
    }

    @Override
    public final void l(KeyEvent keyEvent) {
        ly5 ly5Var;
        ly5 ly5Var2;
        byte b = this.a;
        sy5 sy5Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (ly5Var = sy5Var.m) != null && ly5Var.isShowing()) {
                    sy5Var.v();
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (ly5Var2 = sy5Var.m) != null && ly5Var2.isShowing()) {
                    sy5Var.v();
                    return;
                }
                return;
        }
    }
}
