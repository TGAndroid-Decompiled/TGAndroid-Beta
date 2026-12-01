package defpackage;

import android.view.KeyEvent;
import android.view.View;
public final class md8 implements ed, gj, jb9, k8 {
    public final byte a;
    public final td8 b;

    public md8(td8 td8Var, byte b) {
        this.a = b;
        this.b = td8Var;
    }

    @Override
    public final boolean c(int i, View view) {
        td8 td8Var = this.b;
        if (td8Var.Z) {
            td8Var.e0(view, td8Var.K.e.get(i));
            return true;
        } else if (view instanceof mc8) {
            cd9 cd9Var = td8Var.W;
            boolean z = !((mc8) view).b();
            td8Var.Y = z;
            cd9Var.d(i, view, z);
            return false;
        } else {
            return false;
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        td8 td8Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (td8Var = this.b).n0) != null && m8Var.isShowing()) {
            td8Var.n0.d(true);
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        td8 td8Var = this.b;
        sd8 sd8Var = td8Var.u0;
        if (sd8Var != null) {
            sd8Var.b();
        } else {
            td8Var.b0();
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        td8 td8Var = this.b;
        switch (b) {
            case 1:
                td8Var.i0(i, z);
                return;
            default:
                td8Var.i0(i, z);
                return;
        }
    }
}
