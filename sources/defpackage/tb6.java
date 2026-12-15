package defpackage;

import android.view.KeyEvent;
public final class tb6 implements m8, vd {
    public final byte a;
    public final ac6 b;

    public tb6(ac6 ac6Var, byte b) {
        this.a = b;
        this.b = ac6Var;
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            ac6 ac6Var = this.b;
            if (ac6Var.s.isShowing()) {
                ac6Var.s.d(true);
            }
        }
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        ac6 ac6Var = this.b;
        switch (b) {
            case 1:
                zb6 zb6Var = ac6Var.r;
                if (zb6Var != null) {
                    zb6Var.e();
                    return;
                }
                return;
            default:
                zb6 zb6Var2 = ac6Var.r;
                if (zb6Var2 != null) {
                    zb6Var2.h();
                    return;
                }
                return;
        }
    }
}
