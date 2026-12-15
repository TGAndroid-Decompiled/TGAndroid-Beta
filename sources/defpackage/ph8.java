package defpackage;

import android.view.KeyEvent;
import android.view.View;
public final class ph8 implements vd, bk, qf9, m8 {
    public final byte a;
    public final wh8 b;

    public ph8(wh8 wh8Var, byte b) {
        this.a = b;
        this.b = wh8Var;
    }

    @Override
    public final void H(int i, int i2, boolean z) {
        byte b = this.a;
        wh8 wh8Var = this.b;
        switch (b) {
            case 1:
                wh8Var.k0(i, z);
                return;
            default:
                wh8Var.k0(i, z);
                return;
        }
    }

    @Override
    public final boolean c(int i, View view) {
        wh8 wh8Var = this.b;
        if (wh8Var.Z) {
            wh8Var.g0(view, wh8Var.K.e.get(i));
            return true;
        } else if (view instanceof qg8) {
            fh9 fh9Var = wh8Var.W;
            boolean z = !((qg8) view).c();
            wh8Var.Y = z;
            fh9Var.d(i, view, z);
            return false;
        } else {
            return false;
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        wh8 wh8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (wh8Var = this.b).n0) != null && o8Var.isShowing()) {
            wh8Var.n0.d(true);
        }
    }

    @Override
    public final void o(de deVar, int i) {
        wh8 wh8Var = this.b;
        vh8 vh8Var = wh8Var.u0;
        if (vh8Var != null) {
            vh8Var.d();
        } else {
            wh8Var.d0();
        }
    }
}
