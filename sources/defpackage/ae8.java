package defpackage;

import android.view.KeyEvent;
public final class ae8 implements fx4, l8, pj {
    public final byte a;
    public final ee8 b;

    public ae8(ee8 ee8Var, byte b) {
        this.a = b;
        this.b = ee8Var;
    }

    @Override
    public final boolean c(ws6 ws6Var) {
        byte b = this.a;
        ee8 ee8Var = this.b;
        switch (b) {
            case 0:
                return ee8Var.b.containsValue(ws6Var);
            default:
                return ee8Var.b.containsValue(ws6Var);
        }
    }

    @Override
    public final void m(KeyEvent keyEvent) {
        ee8 ee8Var;
        n8 n8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (n8Var = (ee8Var = this.b).L) != null && n8Var.isShowing()) {
            ee8Var.L.d(true);
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        ee8 ee8Var = this.b;
        switch (b) {
            case 3:
                ee8Var.a0(ee8Var.b, ee8Var.c, z, i);
                ee8Var.finishFragment();
                return;
            default:
                ee8Var.a0(ee8Var.b, ee8Var.c, z, i);
                ee8Var.finishFragment();
                return;
        }
    }
}
