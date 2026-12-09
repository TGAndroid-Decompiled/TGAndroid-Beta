package defpackage;

import android.view.KeyEvent;
public final class kz5 implements m8 {
    public final byte a;
    public final wz5 b;

    public kz5(wz5 wz5Var, byte b) {
        this.a = b;
        this.b = wz5Var;
    }

    @Override
    public final void h(KeyEvent keyEvent) {
        pz5 pz5Var;
        pz5 pz5Var2;
        byte b = this.a;
        wz5 wz5Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (pz5Var = wz5Var.m) != null && pz5Var.isShowing()) {
                    wz5Var.v();
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (pz5Var2 = wz5Var.m) != null && pz5Var2.isShowing()) {
                    wz5Var.v();
                    return;
                }
                return;
        }
    }
}
