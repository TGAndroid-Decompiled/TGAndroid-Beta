package defpackage;

import android.view.KeyEvent;
public final class i76 implements fd, k8 {
    public final byte a;
    public final p76 b;

    public i76(p76 p76Var, byte b) {
        this.a = b;
        this.b = p76Var;
    }

    @Override
    public final void q(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            p76 p76Var = this.b;
            if (p76Var.s.isShowing()) {
                p76Var.s.d(true);
            }
        }
    }

    @Override
    public final void u(id idVar, int i) {
        byte b = this.a;
        p76 p76Var = this.b;
        switch (b) {
            case 0:
                o76 o76Var = p76Var.r;
                if (o76Var != null) {
                    o76Var.i();
                    return;
                }
                return;
            default:
                o76 o76Var2 = p76Var.r;
                if (o76Var2 != null) {
                    o76Var2.e();
                    return;
                }
                return;
        }
    }
}
