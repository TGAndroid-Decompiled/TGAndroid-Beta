package defpackage;

import android.view.KeyEvent;
import android.view.View;
public final class vh8 implements vd, bk, wf9, m8 {
    public final byte a;
    public final ci8 b;

    public vh8(ci8 ci8Var, byte b) {
        this.a = b;
        this.b = ci8Var;
    }

    @Override
    public final void H(int i, int i2, boolean z) {
        byte b = this.a;
        ci8 ci8Var = this.b;
        switch (b) {
            case 1:
                ci8Var.k0(i, z);
                return;
            default:
                ci8Var.k0(i, z);
                return;
        }
    }

    @Override
    public final boolean c(int i, View view) {
        ci8 ci8Var = this.b;
        if (ci8Var.Z) {
            ci8Var.g0(view, ci8Var.K.e.get(i));
            return true;
        } else if (view instanceof wg8) {
            lh9 lh9Var = ci8Var.W;
            boolean z = !((wg8) view).c();
            ci8Var.Y = z;
            lh9Var.d(i, view, z);
            return false;
        } else {
            return false;
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        ci8 ci8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (ci8Var = this.b).n0) != null && o8Var.isShowing()) {
            ci8Var.n0.d(true);
        }
    }

    @Override
    public final void o(de deVar, int i) {
        ci8 ci8Var = this.b;
        bi8 bi8Var = ci8Var.u0;
        if (bi8Var != null) {
            bi8Var.d();
        } else {
            ci8Var.d0();
        }
    }
}
