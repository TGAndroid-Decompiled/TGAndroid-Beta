package defpackage;

import android.view.KeyEvent;
public final class q98 implements gj, k8 {
    public final byte a;
    public final u98 b;

    public q98(u98 u98Var, byte b) {
        this.a = b;
        this.b = u98Var;
    }

    @Override
    public final void o(KeyEvent keyEvent) {
        u98 u98Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (u98Var = this.b).J) != null && m8Var.isShowing()) {
            u98Var.J.d(true);
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        u98 u98Var = this.b;
        switch (b) {
            case 0:
                u98Var.Y(u98Var.b, u98Var.c, z, i);
                u98Var.finishFragment();
                return;
            default:
                u98Var.Y(u98Var.b, u98Var.c, z, i);
                u98Var.finishFragment();
                return;
        }
    }
}
