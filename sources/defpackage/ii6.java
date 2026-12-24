package defpackage;

import android.view.KeyEvent;
public final class ii6 implements m8, we {
    public final byte a;
    public final pi6 b;

    public ii6(pi6 pi6Var, byte b) {
        this.a = b;
        this.b = pi6Var;
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            pi6 pi6Var = this.b;
            if (pi6Var.s.isShowing()) {
                pi6Var.s.d(true);
            }
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        pi6 pi6Var = this.b;
        switch (b) {
            case 1:
                oi6 oi6Var = pi6Var.r;
                if (oi6Var != null) {
                    oi6Var.d();
                    return;
                }
                return;
            default:
                oi6 oi6Var2 = pi6Var.r;
                if (oi6Var2 != null) {
                    oi6Var2.f();
                    return;
                }
                return;
        }
    }
}
