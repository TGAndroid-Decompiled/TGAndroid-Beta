package defpackage;

import android.view.KeyEvent;
public final class no8 implements l35, m8, cl {
    public final byte a;
    public final ro8 b;

    public no8(ro8 ro8Var, byte b) {
        this.a = b;
        this.b = ro8Var;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        ro8 ro8Var = this.b;
        switch (b) {
            case 3:
                ro8Var.h0(ro8Var.b, ro8Var.c, z, i);
                ro8Var.finishFragment();
                return;
            default:
                ro8Var.h0(ro8Var.b, ro8Var.c, z, i);
                ro8Var.finishFragment();
                return;
        }
    }

    @Override
    public final boolean d(a27 a27Var) {
        byte b = this.a;
        ro8 ro8Var = this.b;
        switch (b) {
            case 0:
                return ro8Var.b.containsValue(a27Var);
            default:
                return ro8Var.b.containsValue(a27Var);
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        ro8 ro8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (ro8Var = this.b).O) != null && o8Var.isShowing()) {
            ro8Var.O.d(true);
        }
    }
}
