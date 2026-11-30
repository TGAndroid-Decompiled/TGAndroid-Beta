package defpackage;

import android.view.KeyEvent;
import android.view.View;
public final class bb8 implements ed, gj, b99, k8 {
    public final byte a;
    public final jb8 b;

    public bb8(jb8 jb8Var, byte b) {
        this.a = b;
        this.b = jb8Var;
    }

    @Override
    public final boolean e(int i, View view) {
        jb8 jb8Var = this.b;
        if (jb8Var.Z) {
            jb8Var.d0(view, jb8Var.K.e.get(i));
            return true;
        } else if (view instanceof ba8) {
            ra9 ra9Var = jb8Var.W;
            boolean z = !((ba8) view).a();
            jb8Var.Y = z;
            ra9Var.d(i, view, z);
            return false;
        } else {
            return false;
        }
    }

    @Override
    public final void o(KeyEvent keyEvent) {
        jb8 jb8Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (jb8Var = this.b).n0) != null && m8Var.isShowing()) {
            jb8Var.n0.d(true);
        }
    }

    @Override
    public final void w(hd hdVar, int i) {
        jb8 jb8Var = this.b;
        ib8 ib8Var = jb8Var.u0;
        if (ib8Var != null) {
            ib8Var.b();
        } else {
            jb8Var.a0();
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        jb8 jb8Var = this.b;
        switch (b) {
            case 1:
                jb8Var.h0(i, z);
                return;
            default:
                jb8Var.h0(i, z);
                return;
        }
    }
}
