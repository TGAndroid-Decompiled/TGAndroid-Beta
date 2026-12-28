package defpackage;

import android.view.KeyEvent;
public final class ag8 implements fz4, k8, ok {
    public final byte a;
    public final eg8 b;

    public ag8(eg8 eg8Var, byte b) {
        this.a = b;
        this.b = eg8Var;
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        byte b = this.a;
        eg8 eg8Var = this.b;
        switch (b) {
            case 3:
                eg8Var.i0(eg8Var.b, eg8Var.c, z, i);
                eg8Var.finishFragment();
                return;
            default:
                eg8Var.i0(eg8Var.b, eg8Var.c, z, i);
                eg8Var.finishFragment();
                return;
        }
    }

    @Override
    public final boolean b(uu6 uu6Var) {
        byte b = this.a;
        eg8 eg8Var = this.b;
        switch (b) {
            case 0:
                return eg8Var.b.containsValue(uu6Var);
            default:
                return eg8Var.b.containsValue(uu6Var);
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        eg8 eg8Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (eg8Var = this.b).O) != null && m8Var.isShowing()) {
            eg8Var.O.d(true);
        }
    }
}
