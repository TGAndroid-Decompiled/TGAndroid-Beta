package defpackage;

import android.view.KeyEvent;
import android.view.View;
public final class sh8 implements vd, bk, tf9, m8 {
    public final byte a;
    public final zh8 b;

    public sh8(zh8 zh8Var, byte b) {
        this.a = b;
        this.b = zh8Var;
    }

    @Override
    public final void H(int i, int i2, boolean z) {
        byte b = this.a;
        zh8 zh8Var = this.b;
        switch (b) {
            case 1:
                zh8Var.k0(i, z);
                return;
            default:
                zh8Var.k0(i, z);
                return;
        }
    }

    @Override
    public final boolean c(int i, View view) {
        zh8 zh8Var = this.b;
        if (zh8Var.Z) {
            zh8Var.g0(view, zh8Var.K.e.get(i));
            return true;
        } else if (view instanceof tg8) {
            ih9 ih9Var = zh8Var.W;
            boolean z = !((tg8) view).c();
            zh8Var.Y = z;
            ih9Var.d(i, view, z);
            return false;
        } else {
            return false;
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        zh8 zh8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (zh8Var = this.b).n0) != null && o8Var.isShowing()) {
            zh8Var.n0.d(true);
        }
    }

    @Override
    public final void o(de deVar, int i) {
        zh8 zh8Var = this.b;
        yh8 yh8Var = zh8Var.u0;
        if (yh8Var != null) {
            yh8Var.d();
        } else {
            zh8Var.d0();
        }
    }
}
