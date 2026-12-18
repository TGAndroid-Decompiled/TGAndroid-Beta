package defpackage;

import android.view.KeyEvent;
import android.view.View;
public final class lo8 implements wd, ck, rm9, m8 {
    public final byte a;
    public final so8 b;

    public lo8(so8 so8Var, byte b) {
        this.a = b;
        this.b = so8Var;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        so8 so8Var = this.b;
        switch (b) {
            case 1:
                so8Var.q0(i, z);
                return;
            default:
                so8Var.q0(i, z);
                return;
        }
    }

    @Override
    public final boolean d(int i, View view) {
        so8 so8Var = this.b;
        if (so8Var.c0) {
            so8Var.m0(view, so8Var.N.e.get(i));
            return true;
        } else if (view instanceof mn8) {
            go9 go9Var = so8Var.Z;
            boolean z = !((mn8) view).d();
            so8Var.b0 = z;
            go9Var.d(i, view, z);
            return false;
        } else {
            return false;
        }
    }

    @Override
    public final void o(KeyEvent keyEvent) {
        so8 so8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (so8Var = this.b).q0) != null && o8Var.isShowing()) {
            so8Var.q0.d(true);
        }
    }

    @Override
    public final void p(ee eeVar, int i) {
        so8 so8Var = this.b;
        ro8 ro8Var = so8Var.x0;
        if (ro8Var != null) {
            ro8Var.c();
        } else {
            so8Var.j0();
        }
    }
}
