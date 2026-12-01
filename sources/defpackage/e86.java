package defpackage;

import android.view.KeyEvent;
public final class e86 implements ed, k8 {
    public final byte a;
    public final l86 b;

    public e86(l86 l86Var, byte b) {
        this.a = b;
        this.b = l86Var;
    }

    @Override
    public final void m(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            l86 l86Var = this.b;
            if (l86Var.s.isShowing()) {
                l86Var.s.d(true);
            }
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        l86 l86Var = this.b;
        switch (b) {
            case 0:
                k86 k86Var = l86Var.r;
                if (k86Var != null) {
                    k86Var.i();
                    return;
                }
                return;
            default:
                k86 k86Var2 = l86Var.r;
                if (k86Var2 != null) {
                    k86Var2.e();
                    return;
                }
                return;
        }
    }
}
