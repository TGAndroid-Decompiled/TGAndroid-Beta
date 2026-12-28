package defpackage;

import android.view.KeyEvent;
import android.view.View;
public final class lh8 implements re, ok, af9, k8 {
    public final byte a;
    public final sh8 b;

    public lh8(sh8 sh8Var, byte b) {
        this.a = b;
        this.b = sh8Var;
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        byte b = this.a;
        sh8 sh8Var = this.b;
        switch (b) {
            case 1:
                sh8Var.r0(i, z);
                return;
            default:
                sh8Var.r0(i, z);
                return;
        }
    }

    @Override
    public final boolean f(int i, View view) {
        sh8 sh8Var = this.b;
        if (sh8Var.c0) {
            sh8Var.n0(view, sh8Var.N.e.get(i));
            return true;
        } else if (view instanceof lg8) {
            og9 og9Var = sh8Var.Z;
            boolean z = !((lg8) view).d();
            sh8Var.b0 = z;
            og9Var.d(i, view, z);
            return false;
        } else {
            return false;
        }
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        sh8 sh8Var;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (sh8Var = this.b).q0) != null && m8Var.isShowing()) {
            sh8Var.q0.d(true);
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        sh8 sh8Var = this.b;
        rh8 rh8Var = sh8Var.x0;
        if (rh8Var != null) {
            rh8Var.b();
        } else {
            sh8Var.k0();
        }
    }
}
