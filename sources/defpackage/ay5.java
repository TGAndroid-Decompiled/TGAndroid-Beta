package defpackage;

import android.view.KeyEvent;
public final class ay5 implements l8 {
    public final byte a;
    public final ny5 b;

    public ay5(ny5 ny5Var, byte b) {
        this.a = b;
        this.b = ny5Var;
    }

    @Override
    public final void m(KeyEvent keyEvent) {
        gy5 gy5Var;
        gy5 gy5Var2;
        byte b = this.a;
        ny5 ny5Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (gy5Var = ny5Var.m) != null && gy5Var.isShowing()) {
                    ny5Var.v();
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (gy5Var2 = ny5Var.m) != null && gy5Var2.isShowing()) {
                    ny5Var.v();
                    return;
                }
                return;
        }
    }
}
