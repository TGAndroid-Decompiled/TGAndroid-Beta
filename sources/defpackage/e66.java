package defpackage;

import android.view.KeyEvent;
public final class e66 implements ed, k8 {
    public final byte a;
    public final l66 b;

    public e66(l66 l66Var, byte b) {
        this.a = b;
        this.b = l66Var;
    }

    @Override
    public final void o(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            l66 l66Var = this.b;
            if (l66Var.s.isShowing()) {
                l66Var.s.d(true);
            }
        }
    }

    @Override
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        l66 l66Var = this.b;
        switch (b) {
            case 0:
                k66 k66Var = l66Var.r;
                if (k66Var != null) {
                    k66Var.g();
                    return;
                }
                return;
            default:
                k66 k66Var2 = l66Var.r;
                if (k66Var2 != null) {
                    k66Var2.d();
                    return;
                }
                return;
        }
    }
}
