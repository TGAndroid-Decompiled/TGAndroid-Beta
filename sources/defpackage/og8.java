package defpackage;

import android.view.KeyEvent;
import android.view.View;
public final class og8 implements ud, ak, oe9, m8 {
    public final byte a;
    public final vg8 b;

    public og8(vg8 vg8Var, byte b) {
        this.a = b;
        this.b = vg8Var;
    }

    @Override
    public final boolean d(int i, View view) {
        vg8 vg8Var = this.b;
        if (vg8Var.Z) {
            vg8Var.g0(view, vg8Var.K.e.get(i));
            return true;
        } else if (view instanceof of8) {
            dg9 dg9Var = vg8Var.W;
            boolean z = !((of8) view).b();
            vg8Var.Y = z;
            dg9Var.d(i, view, z);
            return false;
        } else {
            return false;
        }
    }

    @Override
    public final void h(KeyEvent keyEvent) {
        vg8 vg8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (vg8Var = this.b).n0) != null && o8Var.isShowing()) {
            vg8Var.n0.d(true);
        }
    }

    @Override
    public final void p(ce ceVar, int i) {
        vg8 vg8Var = this.b;
        ug8 ug8Var = vg8Var.u0;
        if (ug8Var != null) {
            ug8Var.e();
        } else {
            vg8Var.d0();
        }
    }

    @Override
    public final void s(int i, int i2, boolean z) {
        byte b = this.a;
        vg8 vg8Var = this.b;
        switch (b) {
            case 1:
                vg8Var.k0(i, z);
                return;
            default:
                vg8Var.k0(i, z);
                return;
        }
    }
}
