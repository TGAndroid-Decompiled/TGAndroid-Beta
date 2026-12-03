package defpackage;

import android.view.KeyEvent;
import android.view.View;
public final class de8 implements nd, pj, cc9, k8 {
    public final byte a;
    public final ke8 b;

    public de8(ke8 ke8Var, byte b) {
        this.a = b;
        this.b = ke8Var;
    }

    @Override
    public final boolean c(int i, View view) {
        ke8 ke8Var = this.b;
        if (ke8Var.Z) {
            ke8Var.f0(view, ke8Var.K.e.get(i));
            return true;
        } else if (view instanceof dd8) {
            td9 td9Var = ke8Var.W;
            boolean z = !((dd8) view).b();
            ke8Var.Y = z;
            td9Var.d(i, view, z);
            return false;
        } else {
            return false;
        }
    }

    @Override
    public final void j(KeyEvent keyEvent) {
        ke8 ke8Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (ke8Var = this.b).n0) != null && m8Var.isShowing()) {
            ke8Var.n0.d(true);
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        ke8 ke8Var = this.b;
        je8 je8Var = ke8Var.u0;
        if (je8Var != null) {
            je8Var.b();
        } else {
            ke8Var.c0();
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        ke8 ke8Var = this.b;
        switch (b) {
            case 1:
                ke8Var.j0(i, z);
                return;
            default:
                ke8Var.j0(i, z);
                return;
        }
    }
}
