package defpackage;

import android.view.KeyEvent;
import android.view.View;
public final class lb8 implements fe, hk, k99, k8 {
    public final byte a;
    public final sb8 b;

    public lb8(sb8 sb8Var, byte b) {
        this.a = b;
        this.b = sb8Var;
    }

    @Override
    public final boolean d(int i, View view) {
        sb8 sb8Var = this.b;
        if (sb8Var.Z) {
            sb8Var.f0(view, sb8Var.K.e.get(i));
            return true;
        } else if (view instanceof ma8) {
            bb9 bb9Var = sb8Var.W;
            boolean z = !((ma8) view).a();
            sb8Var.Y = z;
            bb9Var.d(i, view, z);
            return false;
        } else {
            return false;
        }
    }

    @Override
    public final void q(KeyEvent keyEvent) {
        sb8 sb8Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (sb8Var = this.b).n0) != null && m8Var.isShowing()) {
            sb8Var.n0.d(true);
        }
    }

    @Override
    public final void v(ie ieVar, int i) {
        sb8 sb8Var = this.b;
        rb8 rb8Var = sb8Var.u0;
        if (rb8Var != null) {
            rb8Var.b();
        } else {
            sb8Var.c0();
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        sb8 sb8Var = this.b;
        switch (b) {
            case 1:
                sb8Var.j0(i, z);
                return;
            default:
                sb8Var.j0(i, z);
                return;
        }
    }
}
