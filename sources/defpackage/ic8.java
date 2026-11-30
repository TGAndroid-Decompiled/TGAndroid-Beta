package defpackage;

import android.view.KeyEvent;
import android.view.View;
public final class ic8 implements fd, hj, ha9, k8 {
    public final byte a;
    public final qc8 b;

    public ic8(qc8 qc8Var, byte b) {
        this.a = b;
        this.b = qc8Var;
    }

    @Override
    public final boolean d(int i, View view) {
        qc8 qc8Var = this.b;
        if (qc8Var.Z) {
            qc8Var.e0(view, qc8Var.K.e.get(i));
            return true;
        } else if (view instanceof ib8) {
            yb9 yb9Var = qc8Var.W;
            boolean z = !((ib8) view).a();
            qc8Var.Y = z;
            yb9Var.d(i, view, z);
            return false;
        } else {
            return false;
        }
    }

    @Override
    public final void q(KeyEvent keyEvent) {
        qc8 qc8Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (qc8Var = this.b).n0) != null && m8Var.isShowing()) {
            qc8Var.n0.d(true);
        }
    }

    @Override
    public final void u(id idVar, int i) {
        qc8 qc8Var = this.b;
        pc8 pc8Var = qc8Var.u0;
        if (pc8Var != null) {
            pc8Var.b();
        } else {
            qc8Var.b0();
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        qc8 qc8Var = this.b;
        switch (b) {
            case 1:
                qc8Var.i0(i, z);
                return;
            default:
                qc8Var.i0(i, z);
                return;
        }
    }
}
