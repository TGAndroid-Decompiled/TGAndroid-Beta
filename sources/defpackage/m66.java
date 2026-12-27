package defpackage;

import android.view.KeyEvent;
public final class m66 implements m8 {
    public final byte a;
    public final y66 b;

    public m66(y66 y66Var, byte b) {
        this.a = b;
        this.b = y66Var;
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        r66 r66Var;
        r66 r66Var2;
        byte b = this.a;
        y66 y66Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (r66Var = y66Var.m) != null && r66Var.isShowing()) {
                    y66Var.v();
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (r66Var2 = y66Var.m) != null && r66Var2.isShowing()) {
                    y66Var.v();
                    return;
                }
                return;
        }
    }
}
