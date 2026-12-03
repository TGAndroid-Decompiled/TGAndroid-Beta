package defpackage;

import android.view.KeyEvent;
public final class a96 implements nd, k8 {
    public final byte a;
    public final h96 b;

    public a96(h96 h96Var, byte b) {
        this.a = b;
        this.b = h96Var;
    }

    @Override
    public final void j(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            h96 h96Var = this.b;
            if (h96Var.s.isShowing()) {
                h96Var.s.d(true);
            }
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        h96 h96Var = this.b;
        switch (b) {
            case 0:
                g96 g96Var = h96Var.r;
                if (g96Var != null) {
                    g96Var.i();
                    return;
                }
                return;
            default:
                g96 g96Var2 = h96Var.r;
                if (g96Var2 != null) {
                    g96Var2.e();
                    return;
                }
                return;
        }
    }
}
