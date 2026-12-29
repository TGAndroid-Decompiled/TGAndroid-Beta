package defpackage;

import android.view.KeyEvent;
public final class sh8 implements gz4, k8, ok {
    public final byte a;
    public final wh8 b;

    public sh8(wh8 wh8Var, byte b) {
        this.a = b;
        this.b = wh8Var;
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        byte b = this.a;
        wh8 wh8Var = this.b;
        switch (b) {
            case 3:
                wh8Var.i0(wh8Var.b, wh8Var.c, z, i);
                wh8Var.finishFragment();
                return;
            default:
                wh8Var.i0(wh8Var.b, wh8Var.c, z, i);
                wh8Var.finishFragment();
                return;
        }
    }

    @Override
    public final boolean d(bw6 bw6Var) {
        byte b = this.a;
        wh8 wh8Var = this.b;
        switch (b) {
            case 0:
                return wh8Var.b.containsValue(bw6Var);
            default:
                return wh8Var.b.containsValue(bw6Var);
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        wh8 wh8Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (wh8Var = this.b).O) != null && m8Var.isShowing()) {
            wh8Var.O.d(true);
        }
    }
}
