package defpackage;

import android.view.KeyEvent;
public final class cc6 implements k8, re {
    public final byte a;
    public final jc6 b;

    public cc6(jc6 jc6Var, byte b) {
        this.a = b;
        this.b = jc6Var;
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            jc6 jc6Var = this.b;
            if (jc6Var.s.isShowing()) {
                jc6Var.s.d(true);
            }
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        jc6 jc6Var = this.b;
        switch (b) {
            case 1:
                ic6 ic6Var = jc6Var.r;
                if (ic6Var != null) {
                    ic6Var.e();
                    return;
                }
                return;
            default:
                ic6 ic6Var2 = jc6Var.r;
                if (ic6Var2 != null) {
                    ic6Var2.m();
                    return;
                }
                return;
        }
    }
}
