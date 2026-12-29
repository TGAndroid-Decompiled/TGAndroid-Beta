package defpackage;

import android.view.KeyEvent;
public final class v06 implements k8 {
    public final byte a;
    public final h16 b;

    public v06(h16 h16Var, byte b) {
        this.a = b;
        this.b = h16Var;
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        a16 a16Var;
        a16 a16Var2;
        byte b = this.a;
        h16 h16Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (a16Var = h16Var.m) != null && a16Var.isShowing()) {
                    h16Var.v();
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (a16Var2 = h16Var.m) != null && a16Var2.isShowing()) {
                    h16Var.v();
                    return;
                }
                return;
        }
    }
}
