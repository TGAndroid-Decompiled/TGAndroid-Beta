package defpackage;

import android.view.KeyEvent;
public final class sb6 implements m8, vd {
    public final byte a;
    public final zb6 b;

    public sb6(zb6 zb6Var, byte b) {
        this.a = b;
        this.b = zb6Var;
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            zb6 zb6Var = this.b;
            if (zb6Var.s.isShowing()) {
                zb6Var.s.d(true);
            }
        }
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        zb6 zb6Var = this.b;
        switch (b) {
            case 1:
                yb6 yb6Var = zb6Var.r;
                if (yb6Var != null) {
                    yb6Var.e();
                    return;
                }
                return;
            default:
                yb6 yb6Var2 = zb6Var.r;
                if (yb6Var2 != null) {
                    yb6Var2.h();
                    return;
                }
                return;
        }
    }
}
