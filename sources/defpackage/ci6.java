package defpackage;

import android.view.KeyEvent;
public final class ci6 implements m8, ve {
    public final byte a;
    public final ji6 b;

    public ci6(ji6 ji6Var, byte b) {
        this.a = b;
        this.b = ji6Var;
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            ji6 ji6Var = this.b;
            if (ji6Var.s.isShowing()) {
                ji6Var.s.d(true);
            }
        }
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        ji6 ji6Var = this.b;
        switch (b) {
            case 1:
                ii6 ii6Var = ji6Var.r;
                if (ii6Var != null) {
                    ii6Var.d();
                    return;
                }
                return;
            default:
                ii6 ii6Var2 = ji6Var.r;
                if (ii6Var2 != null) {
                    ii6Var2.f();
                    return;
                }
                return;
        }
    }
}
