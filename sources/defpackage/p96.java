package defpackage;

import android.view.KeyEvent;
public final class p96 implements td, m8 {
    public final byte a;
    public final w96 b;

    public p96(w96 w96Var, byte b) {
        this.a = b;
        this.b = w96Var;
    }

    @Override
    public final void l(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            w96 w96Var = this.b;
            if (w96Var.s.isShowing()) {
                w96Var.s.d(true);
            }
        }
    }

    @Override
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        w96 w96Var = this.b;
        switch (b) {
            case 0:
                v96 v96Var = w96Var.r;
                if (v96Var != null) {
                    v96Var.h();
                    return;
                }
                return;
            default:
                v96 v96Var2 = w96Var.r;
                if (v96Var2 != null) {
                    v96Var2.e();
                    return;
                }
                return;
        }
    }
}
