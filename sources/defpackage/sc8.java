package defpackage;

import android.view.KeyEvent;
public final class sc8 implements ww4, k8, pj {
    public final byte a;
    public final wc8 b;

    public sc8(wc8 wc8Var, byte b) {
        this.a = b;
        this.b = wc8Var;
    }

    @Override
    public final boolean c(ms6 ms6Var) {
        byte b = this.a;
        wc8 wc8Var = this.b;
        switch (b) {
            case 0:
                return wc8Var.b.containsValue(ms6Var);
            default:
                return wc8Var.b.containsValue(ms6Var);
        }
    }

    @Override
    public final void j(KeyEvent keyEvent) {
        wc8 wc8Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (wc8Var = this.b).L) != null && m8Var.isShowing()) {
            wc8Var.L.d(true);
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        wc8 wc8Var = this.b;
        switch (b) {
            case 3:
                wc8Var.a0(wc8Var.b, wc8Var.c, z, i);
                wc8Var.finishFragment();
                return;
            default:
                wc8Var.a0(wc8Var.b, wc8Var.c, z, i);
                wc8Var.finishFragment();
                return;
        }
    }
}
