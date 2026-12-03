package defpackage;

import android.view.KeyEvent;
import android.view.View;
public final class ce8 implements md, oj, bc9, k8 {
    public final byte a;
    public final je8 b;

    public ce8(je8 je8Var, byte b) {
        this.a = b;
        this.b = je8Var;
    }

    @Override
    public final boolean c(int i, View view) {
        je8 je8Var = this.b;
        if (je8Var.Z) {
            je8Var.f0(view, je8Var.K.e.get(i));
            return true;
        } else if (view instanceof cd8) {
            sd9 sd9Var = je8Var.W;
            boolean z = !((cd8) view).b();
            je8Var.Y = z;
            sd9Var.d(i, view, z);
            return false;
        } else {
            return false;
        }
    }

    @Override
    public final void j(KeyEvent keyEvent) {
        je8 je8Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (je8Var = this.b).n0) != null && m8Var.isShowing()) {
            je8Var.n0.d(true);
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        je8 je8Var = this.b;
        ie8 ie8Var = je8Var.u0;
        if (ie8Var != null) {
            ie8Var.b();
        } else {
            je8Var.c0();
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        je8 je8Var = this.b;
        switch (b) {
            case 1:
                je8Var.j0(i, z);
                return;
            default:
                je8Var.j0(i, z);
                return;
        }
    }
}
