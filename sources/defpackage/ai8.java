package defpackage;

import android.view.KeyEvent;
public final class ai8 implements ky4, m8, bk {
    public final byte a;
    public final ei8 b;

    public ai8(ei8 ei8Var, byte b) {
        this.a = b;
        this.b = ei8Var;
    }

    @Override
    public final void F(int i, int i2, boolean z) {
        byte b = this.a;
        ei8 ei8Var = this.b;
        switch (b) {
            case 3:
                ei8Var.a0(ei8Var.b, ei8Var.c, z, i);
                ei8Var.finishFragment();
                return;
            default:
                ei8Var.a0(ei8Var.b, ei8Var.c, z, i);
                ei8Var.finishFragment();
                return;
        }
    }

    @Override
    public final boolean f(xv6 xv6Var) {
        byte b = this.a;
        ei8 ei8Var = this.b;
        switch (b) {
            case 0:
                return ei8Var.b.containsValue(xv6Var);
            default:
                return ei8Var.b.containsValue(xv6Var);
        }
    }

    @Override
    public final void m(KeyEvent keyEvent) {
        ei8 ei8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (ei8Var = this.b).L) != null && o8Var.isShowing()) {
            ei8Var.L.d(true);
        }
    }
}
