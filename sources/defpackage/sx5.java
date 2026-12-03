package defpackage;

import android.view.KeyEvent;
public final class sx5 implements k8 {
    public final byte a;
    public final dy5 b;

    public sx5(dy5 dy5Var, byte b) {
        this.a = b;
        this.b = dy5Var;
    }

    @Override
    public final void j(KeyEvent keyEvent) {
        xx5 xx5Var;
        xx5 xx5Var2;
        byte b = this.a;
        dy5 dy5Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (xx5Var = dy5Var.m) != null && xx5Var.isShowing()) {
                    dy5Var.v();
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (xx5Var2 = dy5Var.m) != null && xx5Var2.isShowing()) {
                    dy5Var.v();
                    return;
                }
                return;
        }
    }
}
