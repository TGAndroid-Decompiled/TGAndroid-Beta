package defpackage;

import android.view.KeyEvent;
public final class u66 implements m8 {
    public final byte a;
    public final g76 b;

    public u66(g76 g76Var, byte b) {
        this.a = b;
        this.b = g76Var;
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        z66 z66Var;
        z66 z66Var2;
        byte b = this.a;
        g76 g76Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (z66Var = g76Var.m) != null && z66Var.isShowing()) {
                    g76Var.v();
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (z66Var2 = g76Var.m) != null && z66Var2.isShowing()) {
                    g76Var.v();
                    return;
                }
                return;
        }
    }
}
