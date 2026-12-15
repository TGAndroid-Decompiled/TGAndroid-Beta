package defpackage;

import android.view.KeyEvent;
public final class qb6 implements m8, vd {
    public final byte a;
    public final xb6 b;

    public qb6(xb6 xb6Var, byte b) {
        this.a = b;
        this.b = xb6Var;
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            xb6 xb6Var = this.b;
            if (xb6Var.s.isShowing()) {
                xb6Var.s.d(true);
            }
        }
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        xb6 xb6Var = this.b;
        switch (b) {
            case 1:
                wb6 wb6Var = xb6Var.r;
                if (wb6Var != null) {
                    wb6Var.e();
                    return;
                }
                return;
            default:
                wb6 wb6Var2 = xb6Var.r;
                if (wb6Var2 != null) {
                    wb6Var2.h();
                    return;
                }
                return;
        }
    }
}
