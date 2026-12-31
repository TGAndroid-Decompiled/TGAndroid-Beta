package defpackage;

import android.view.KeyEvent;
public final class jx5 implements m8 {
    public final byte a;
    public final wx5 b;

    public jx5(wx5 wx5Var, byte b) {
        this.a = b;
        this.b = wx5Var;
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        px5 px5Var;
        px5 px5Var2;
        byte b = this.a;
        wx5 wx5Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (px5Var = wx5Var.m) != null && px5Var.isShowing()) {
                    wx5Var.v();
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (px5Var2 = wx5Var.m) != null && px5Var2.isShowing()) {
                    wx5Var.v();
                    return;
                }
                return;
        }
    }
}
