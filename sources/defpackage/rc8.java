package defpackage;

import android.view.KeyEvent;
public final class rc8 implements uw4, k8, oj {
    public final byte a;
    public final vc8 b;

    public rc8(vc8 vc8Var, byte b) {
        this.a = b;
        this.b = vc8Var;
    }

    @Override
    public final boolean c(ks6 ks6Var) {
        byte b = this.a;
        vc8 vc8Var = this.b;
        switch (b) {
            case 0:
                return vc8Var.b.containsValue(ks6Var);
            default:
                return vc8Var.b.containsValue(ks6Var);
        }
    }

    @Override
    public final void j(KeyEvent keyEvent) {
        vc8 vc8Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (vc8Var = this.b).L) != null && m8Var.isShowing()) {
            vc8Var.L.d(true);
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        vc8 vc8Var = this.b;
        switch (b) {
            case 3:
                vc8Var.a0(vc8Var.b, vc8Var.c, z, i);
                vc8Var.finishFragment();
                return;
            default:
                vc8Var.a0(vc8Var.b, vc8Var.c, z, i);
                vc8Var.finishFragment();
                return;
        }
    }
}
