package defpackage;

import android.view.KeyEvent;
import android.view.View;
public final class lf8 implements nd, pj, jd9, l8 {
    public final byte a;
    public final sf8 b;

    public lf8(sf8 sf8Var, byte b) {
        this.a = b;
        this.b = sf8Var;
    }

    @Override
    public final boolean c(int i, View view) {
        sf8 sf8Var = this.b;
        if (sf8Var.Z) {
            sf8Var.f0(view, sf8Var.K.e.get(i));
            return true;
        } else if (view instanceof le8) {
            ye9 ye9Var = sf8Var.W;
            boolean z = !((le8) view).b();
            sf8Var.Y = z;
            ye9Var.d(i, view, z);
            return false;
        } else {
            return false;
        }
    }

    @Override
    public final void m(KeyEvent keyEvent) {
        sf8 sf8Var;
        n8 n8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (n8Var = (sf8Var = this.b).n0) != null && n8Var.isShowing()) {
            sf8Var.n0.d(true);
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        sf8 sf8Var = this.b;
        rf8 rf8Var = sf8Var.u0;
        if (rf8Var != null) {
            rf8Var.j();
        } else {
            sf8Var.c0();
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        sf8 sf8Var = this.b;
        switch (b) {
            case 1:
                sf8Var.j0(i, z);
                return;
            default:
                sf8Var.j0(i, z);
                return;
        }
    }
}
