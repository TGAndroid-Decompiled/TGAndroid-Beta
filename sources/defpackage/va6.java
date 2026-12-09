package defpackage;

import android.view.KeyEvent;
public final class va6 implements vd, m8 {
    public final byte a;
    public final cb6 b;

    public va6(cb6 cb6Var, byte b) {
        this.a = b;
        this.b = cb6Var;
    }

    @Override
    public final void h(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            cb6 cb6Var = this.b;
            if (cb6Var.s.isShowing()) {
                cb6Var.s.d(true);
            }
        }
    }

    @Override
    public final void m(de deVar, int i) {
        byte b = this.a;
        cb6 cb6Var = this.b;
        switch (b) {
            case 0:
                bb6 bb6Var = cb6Var.r;
                if (bb6Var != null) {
                    bb6Var.j();
                    return;
                }
                return;
            default:
                bb6 bb6Var2 = cb6Var.r;
                if (bb6Var2 != null) {
                    bb6Var2.e();
                    return;
                }
                return;
        }
    }
}
