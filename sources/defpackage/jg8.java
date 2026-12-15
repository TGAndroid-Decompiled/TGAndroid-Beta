package defpackage;

import android.view.KeyEvent;
public final class jg8 implements ey4, m8, bk {
    public final byte a;
    public final ng8 b;

    public jg8(ng8 ng8Var, byte b) {
        this.a = b;
        this.b = ng8Var;
    }

    @Override
    public final void H(int i, int i2, boolean z) {
        byte b = this.a;
        ng8 ng8Var = this.b;
        switch (b) {
            case 3:
                ng8Var.b0(ng8Var.b, ng8Var.c, z, i);
                ng8Var.finishFragment();
                return;
            default:
                ng8Var.b0(ng8Var.b, ng8Var.c, z, i);
                ng8Var.finishFragment();
                return;
        }
    }

    @Override
    public final boolean d(uu6 uu6Var) {
        byte b = this.a;
        ng8 ng8Var = this.b;
        switch (b) {
            case 0:
                return ng8Var.b.containsValue(uu6Var);
            default:
                return ng8Var.b.containsValue(uu6Var);
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        ng8 ng8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (ng8Var = this.b).L) != null && o8Var.isShowing()) {
            ng8Var.L.d(true);
        }
    }
}
