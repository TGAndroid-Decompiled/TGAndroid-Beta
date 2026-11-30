package defpackage;

import android.view.KeyEvent;
public final class vu5 implements k8 {
    public final byte a;
    public final gv5 b;

    public vu5(gv5 gv5Var, byte b) {
        this.a = b;
        this.b = gv5Var;
    }

    @Override
    public final void o(KeyEvent keyEvent) {
        av5 av5Var;
        av5 av5Var2;
        byte b = this.a;
        gv5 gv5Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (av5Var = gv5Var.m) != null && av5Var.isShowing()) {
                    gv5Var.v();
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (av5Var2 = gv5Var.m) != null && av5Var2.isShowing()) {
                    gv5Var.v();
                    return;
                }
                return;
        }
    }
}
