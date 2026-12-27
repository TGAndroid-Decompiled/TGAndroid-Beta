package defpackage;

import android.view.KeyEvent;
import android.view.View;
public final class tp8 implements ve, bl, eo9, m8 {
    public final byte a;
    public final bq8 b;

    public tp8(bq8 bq8Var, byte b) {
        this.a = b;
        this.b = bq8Var;
    }

    @Override
    public final void D(int i, int i2, boolean z) {
        byte b = this.a;
        bq8 bq8Var = this.b;
        switch (b) {
            case 1:
                bq8Var.r0(i, z);
                return;
            default:
                bq8Var.r0(i, z);
                return;
        }
    }

    @Override
    public final boolean e(int i, View view) {
        bq8 bq8Var = this.b;
        if (bq8Var.c0) {
            bq8Var.n0(view, bq8Var.N.e.get(i));
            return true;
        } else if (view instanceof uo8) {
            tp9 tp9Var = bq8Var.Z;
            boolean z = !((uo8) view).d();
            bq8Var.b0 = z;
            tp9Var.d(i, view, z);
            return false;
        } else {
            return false;
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        bq8 bq8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (bq8Var = this.b).q0) != null && o8Var.isShowing()) {
            bq8Var.q0.d(true);
        }
    }

    @Override
    public final void o(df dfVar, int i) {
        bq8 bq8Var = this.b;
        aq8 aq8Var = bq8Var.x0;
        if (aq8Var != null) {
            aq8Var.a();
        } else {
            bq8Var.k0();
        }
    }
}
