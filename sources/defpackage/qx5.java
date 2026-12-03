package defpackage;

import android.view.KeyEvent;
public final class qx5 implements k8 {
    public final byte a;
    public final by5 b;

    public qx5(by5 by5Var, byte b) {
        this.a = b;
        this.b = by5Var;
    }

    @Override
    public final void j(KeyEvent keyEvent) {
        vx5 vx5Var;
        vx5 vx5Var2;
        byte b = this.a;
        by5 by5Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (vx5Var = by5Var.m) != null && vx5Var.isShowing()) {
                    by5Var.v();
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (vx5Var2 = by5Var.m) != null && vx5Var2.isShowing()) {
                    by5Var.v();
                    return;
                }
                return;
        }
    }
}
