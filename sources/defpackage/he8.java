package defpackage;

import android.view.KeyEvent;
public final class he8 implements kx4, m8, vj {
    public final byte a;
    public final le8 b;

    public he8(le8 le8Var, byte b) {
        this.a = b;
        this.b = le8Var;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        le8 le8Var = this.b;
        switch (b) {
            case 3:
                le8Var.a0(le8Var.b, le8Var.c, z, i);
                le8Var.finishFragment();
                return;
            default:
                le8Var.a0(le8Var.b, le8Var.c, z, i);
                le8Var.finishFragment();
                return;
        }
    }

    @Override
    public final boolean d(ct6 ct6Var) {
        byte b = this.a;
        le8 le8Var = this.b;
        switch (b) {
            case 0:
                return le8Var.b.containsValue(ct6Var);
            default:
                return le8Var.b.containsValue(ct6Var);
        }
    }

    @Override
    public final void l(KeyEvent keyEvent) {
        le8 le8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (le8Var = this.b).L) != null && o8Var.isShowing()) {
            le8Var.L.d(true);
        }
    }
}
