package defpackage;

import android.view.KeyEvent;
public final class ua6 implements m8, ud {
    public final byte a;
    public final bb6 b;

    public ua6(bb6 bb6Var, byte b) {
        this.a = b;
        this.b = bb6Var;
    }

    @Override
    public final void h(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            bb6 bb6Var = this.b;
            if (bb6Var.s.isShowing()) {
                bb6Var.s.d(true);
            }
        }
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        bb6 bb6Var = this.b;
        switch (b) {
            case 1:
                ab6 ab6Var = bb6Var.r;
                if (ab6Var != null) {
                    ab6Var.e();
                    return;
                }
                return;
            default:
                ab6 ab6Var2 = bb6Var.r;
                if (ab6Var2 != null) {
                    ab6Var2.h();
                    return;
                }
                return;
        }
    }
}
