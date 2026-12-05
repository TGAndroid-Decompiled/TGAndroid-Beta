package defpackage;

import android.view.KeyEvent;
public final class k96 implements nd, l8 {
    public final byte a;
    public final r96 b;

    public k96(r96 r96Var, byte b) {
        this.a = b;
        this.b = r96Var;
    }

    @Override
    public final void m(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            r96 r96Var = this.b;
            if (r96Var.s.isShowing()) {
                r96Var.s.d(true);
            }
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        r96 r96Var = this.b;
        switch (b) {
            case 0:
                q96 q96Var = r96Var.r;
                if (q96Var != null) {
                    q96Var.h();
                    return;
                }
                return;
            default:
                q96 q96Var2 = r96Var.r;
                if (q96Var2 != null) {
                    q96Var2.e();
                    return;
                }
                return;
        }
    }
}
