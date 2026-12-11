package defpackage;

import android.view.KeyEvent;
public final class iz5 implements m8 {
    public final byte a;
    public final uz5 b;

    public iz5(uz5 uz5Var, byte b) {
        this.a = b;
        this.b = uz5Var;
    }

    @Override
    public final void h(KeyEvent keyEvent) {
        nz5 nz5Var;
        nz5 nz5Var2;
        byte b = this.a;
        uz5 uz5Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (nz5Var = uz5Var.m) != null && nz5Var.isShowing()) {
                    uz5Var.v();
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (nz5Var2 = uz5Var.m) != null && nz5Var2.isShowing()) {
                    uz5Var.v();
                    return;
                }
                return;
        }
    }
}
