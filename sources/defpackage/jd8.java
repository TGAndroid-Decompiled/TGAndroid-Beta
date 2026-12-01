package defpackage;

import android.view.KeyEvent;
import android.view.View;
public final class jd8 implements ed, gj, gb9, k8 {
    public final byte a;
    public final qd8 b;

    public jd8(qd8 qd8Var, byte b) {
        this.a = b;
        this.b = qd8Var;
    }

    @Override
    public final boolean c(int i, View view) {
        qd8 qd8Var = this.b;
        if (qd8Var.Z) {
            qd8Var.e0(view, qd8Var.K.e.get(i));
            return true;
        } else if (view instanceof jc8) {
            zc9 zc9Var = qd8Var.W;
            boolean z = !((jc8) view).b();
            qd8Var.Y = z;
            zc9Var.d(i, view, z);
            return false;
        } else {
            return false;
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        qd8 qd8Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (qd8Var = this.b).n0) != null && m8Var.isShowing()) {
            qd8Var.n0.d(true);
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        qd8 qd8Var = this.b;
        pd8 pd8Var = qd8Var.u0;
        if (pd8Var != null) {
            pd8Var.b();
        } else {
            qd8Var.b0();
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        qd8 qd8Var = this.b;
        switch (b) {
            case 1:
                qd8Var.i0(i, z);
                return;
            default:
                qd8Var.i0(i, z);
                return;
        }
    }
}
