package defpackage;

import android.view.KeyEvent;
public final class bc8 implements cw4, k8, gj {
    public final byte a;
    public final fc8 b;

    public bc8(fc8 fc8Var, byte b) {
        this.a = b;
        this.b = fc8Var;
    }

    @Override
    public final boolean c(sr6 sr6Var) {
        byte b = this.a;
        fc8 fc8Var = this.b;
        switch (b) {
            case 0:
                return fc8Var.b.containsValue(sr6Var);
            default:
                return fc8Var.b.containsValue(sr6Var);
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        fc8 fc8Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (fc8Var = this.b).L) != null && m8Var.isShowing()) {
            fc8Var.L.d(true);
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        fc8 fc8Var = this.b;
        switch (b) {
            case 3:
                fc8Var.Z(fc8Var.b, fc8Var.c, z, i);
                fc8Var.finishFragment();
                return;
            default:
                fc8Var.Z(fc8Var.b, fc8Var.c, z, i);
                fc8Var.finishFragment();
                return;
        }
    }
}
