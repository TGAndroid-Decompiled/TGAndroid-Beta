package defpackage;

import android.view.KeyEvent;
public final class qv5 implements k8 {
    public final byte a;
    public final bw5 b;

    public qv5(bw5 bw5Var, byte b) {
        this.a = b;
        this.b = bw5Var;
    }

    @Override
    public final void q(KeyEvent keyEvent) {
        vv5 vv5Var;
        vv5 vv5Var2;
        byte b = this.a;
        bw5 bw5Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (vv5Var = bw5Var.m) != null && vv5Var.isShowing()) {
                    bw5Var.u();
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (vv5Var2 = bw5Var.m) != null && vv5Var2.isShowing()) {
                    bw5Var.u();
                    return;
                }
                return;
        }
    }
}
