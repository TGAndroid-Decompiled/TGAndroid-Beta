package defpackage;

import android.view.KeyEvent;
public final class u06 implements k8 {
    public final byte a;
    public final g16 b;

    public u06(g16 g16Var, byte b) {
        this.a = b;
        this.b = g16Var;
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        z06 z06Var;
        z06 z06Var2;
        byte b = this.a;
        g16 g16Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (z06Var = g16Var.m) != null && z06Var.isShowing()) {
                    g16Var.v();
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (z06Var2 = g16Var.m) != null && z06Var2.isShowing()) {
                    g16Var.v();
                    return;
                }
                return;
        }
    }
}
