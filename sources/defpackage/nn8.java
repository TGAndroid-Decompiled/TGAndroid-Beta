package defpackage;

import android.view.KeyEvent;
public final class nn8 implements j35, m8, cl {
    public final byte a;
    public final rn8 b;

    public nn8(rn8 rn8Var, byte b) {
        this.a = b;
        this.b = rn8Var;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        rn8 rn8Var = this.b;
        switch (b) {
            case 3:
                rn8Var.h0(rn8Var.b, rn8Var.c, z, i);
                rn8Var.finishFragment();
                return;
            default:
                rn8Var.h0(rn8Var.b, rn8Var.c, z, i);
                rn8Var.finishFragment();
                return;
        }
    }

    @Override
    public final boolean c(l17 l17Var) {
        byte b = this.a;
        rn8 rn8Var = this.b;
        switch (b) {
            case 0:
                return rn8Var.b.containsValue(l17Var);
            default:
                return rn8Var.b.containsValue(l17Var);
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        rn8 rn8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (rn8Var = this.b).O) != null && o8Var.isShowing()) {
            rn8Var.O.d(true);
        }
    }
}
