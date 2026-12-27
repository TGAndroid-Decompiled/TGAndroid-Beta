package defpackage;

import android.view.KeyEvent;
public final class jo8 implements f35, m8, bl {
    public final byte a;
    public final no8 b;

    public jo8(no8 no8Var, byte b) {
        this.a = b;
        this.b = no8Var;
    }

    @Override
    public final void D(int i, int i2, boolean z) {
        byte b = this.a;
        no8 no8Var = this.b;
        switch (b) {
            case 3:
                no8Var.i0(no8Var.b, no8Var.c, z, i);
                no8Var.finishFragment();
                return;
            default:
                no8Var.i0(no8Var.b, no8Var.c, z, i);
                no8Var.finishFragment();
                return;
        }
    }

    @Override
    public final boolean d(t17 t17Var) {
        byte b = this.a;
        no8 no8Var = this.b;
        switch (b) {
            case 0:
                return no8Var.b.containsValue(t17Var);
            default:
                return no8Var.b.containsValue(t17Var);
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        no8 no8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (no8Var = this.b).O) != null && o8Var.isShowing()) {
            no8Var.O.d(true);
        }
    }
}
