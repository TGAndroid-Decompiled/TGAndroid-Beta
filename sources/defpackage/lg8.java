package defpackage;

import android.view.KeyEvent;
public final class lg8 implements gy4, m8, bk {
    public final byte a;
    public final pg8 b;

    public lg8(pg8 pg8Var, byte b) {
        this.a = b;
        this.b = pg8Var;
    }

    @Override
    public final void H(int i, int i2, boolean z) {
        byte b = this.a;
        pg8 pg8Var = this.b;
        switch (b) {
            case 3:
                pg8Var.b0(pg8Var.b, pg8Var.c, z, i);
                pg8Var.finishFragment();
                return;
            default:
                pg8Var.b0(pg8Var.b, pg8Var.c, z, i);
                pg8Var.finishFragment();
                return;
        }
    }

    @Override
    public final boolean d(wu6 wu6Var) {
        byte b = this.a;
        pg8 pg8Var = this.b;
        switch (b) {
            case 0:
                return pg8Var.b.containsValue(wu6Var);
            default:
                return pg8Var.b.containsValue(wu6Var);
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        pg8 pg8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (pg8Var = this.b).L) != null && o8Var.isShowing()) {
            pg8Var.L.d(true);
        }
    }
}
