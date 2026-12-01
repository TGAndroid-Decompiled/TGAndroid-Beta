package defpackage;

import android.view.KeyEvent;
public final class cc8 implements bw4, k8, gj {
    public final byte a;
    public final gc8 b;

    public cc8(gc8 gc8Var, byte b) {
        this.a = b;
        this.b = gc8Var;
    }

    @Override
    public final boolean c(rr6 rr6Var) {
        byte b = this.a;
        gc8 gc8Var = this.b;
        switch (b) {
            case 0:
                return gc8Var.b.containsValue(rr6Var);
            default:
                return gc8Var.b.containsValue(rr6Var);
        }
    }

    @Override
    public final void m(KeyEvent keyEvent) {
        gc8 gc8Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (gc8Var = this.b).L) != null && m8Var.isShowing()) {
            gc8Var.L.d(true);
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        gc8 gc8Var = this.b;
        switch (b) {
            case 3:
                gc8Var.a0(gc8Var.b, gc8Var.c, z, i);
                gc8Var.finishFragment();
                return;
            default:
                gc8Var.a0(gc8Var.b, gc8Var.c, z, i);
                gc8Var.finishFragment();
                return;
        }
    }
}
