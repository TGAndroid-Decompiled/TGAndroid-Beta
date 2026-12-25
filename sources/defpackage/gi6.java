package defpackage;

import android.view.KeyEvent;
public final class gi6 implements m8, we {
    public final byte a;
    public final ni6 b;

    public gi6(ni6 ni6Var, byte b) {
        this.a = b;
        this.b = ni6Var;
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            ni6 ni6Var = this.b;
            if (ni6Var.s.isShowing()) {
                ni6Var.s.d(true);
            }
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        ni6 ni6Var = this.b;
        switch (b) {
            case 1:
                mi6 mi6Var = ni6Var.r;
                if (mi6Var != null) {
                    mi6Var.d();
                    return;
                }
                return;
            default:
                mi6 mi6Var2 = ni6Var.r;
                if (mi6Var2 != null) {
                    mi6Var2.f();
                    return;
                }
                return;
        }
    }
}
