package defpackage;

import android.view.KeyEvent;
public final class m56 implements m8 {
    public final byte a;
    public final y56 b;

    public m56(y56 y56Var, byte b) {
        this.a = b;
        this.b = y56Var;
    }

    @Override
    public final void o(KeyEvent keyEvent) {
        r56 r56Var;
        r56 r56Var2;
        byte b = this.a;
        y56 y56Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (r56Var = y56Var.m) != null && r56Var.isShowing()) {
                    y56Var.v();
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (r56Var2 = y56Var.m) != null && r56Var2.isShowing()) {
                    y56Var.v();
                    return;
                }
                return;
        }
    }
}
