package defpackage;

import android.view.KeyEvent;
public final class df8 implements nx4, m8, ak {
    public final byte a;
    public final hf8 b;

    public df8(hf8 hf8Var, byte b) {
        this.a = b;
        this.b = hf8Var;
    }

    @Override
    public final boolean d(vt6 vt6Var) {
        byte b = this.a;
        hf8 hf8Var = this.b;
        switch (b) {
            case 0:
                return hf8Var.b.containsValue(vt6Var);
            default:
                return hf8Var.b.containsValue(vt6Var);
        }
    }

    @Override
    public final void h(KeyEvent keyEvent) {
        hf8 hf8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (hf8Var = this.b).L) != null && o8Var.isShowing()) {
            hf8Var.L.d(true);
        }
    }

    @Override
    public final void s(int i, int i2, boolean z) {
        byte b = this.a;
        hf8 hf8Var = this.b;
        switch (b) {
            case 3:
                hf8Var.b0(hf8Var.b, hf8Var.c, z, i);
                hf8Var.finishFragment();
                return;
            default:
                hf8Var.b0(hf8Var.b, hf8Var.c, z, i);
                hf8Var.finishFragment();
                return;
        }
    }
}
