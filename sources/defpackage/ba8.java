package defpackage;

import android.view.KeyEvent;
public final class ba8 implements fv4, k8, hk {
    public final byte a;
    public final fa8 b;

    public ba8(fa8 fa8Var, byte b) {
        this.a = b;
        this.b = fa8Var;
    }

    @Override
    public final boolean a(lq6 lq6Var) {
        byte b = this.a;
        fa8 fa8Var = this.b;
        switch (b) {
            case 0:
                return fa8Var.b.containsValue(lq6Var);
            default:
                return fa8Var.b.containsValue(lq6Var);
        }
    }

    @Override
    public final void q(KeyEvent keyEvent) {
        fa8 fa8Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (fa8Var = this.b).L) != null && m8Var.isShowing()) {
            fa8Var.L.d(true);
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        fa8 fa8Var = this.b;
        switch (b) {
            case 3:
                fa8Var.a0(fa8Var.b, fa8Var.c, z, i);
                fa8Var.finishFragment();
                return;
            default:
                fa8Var.a0(fa8Var.b, fa8Var.c, z, i);
                fa8Var.finishFragment();
                return;
        }
    }
}
