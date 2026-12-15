package defpackage;

import android.view.KeyEvent;
public final class j06 implements m8 {
    public final byte a;
    public final v06 b;

    public j06(v06 v06Var, byte b) {
        this.a = b;
        this.b = v06Var;
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        o06 o06Var;
        o06 o06Var2;
        byte b = this.a;
        v06 v06Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o06Var = v06Var.m) != null && o06Var.isShowing()) {
                    v06Var.v();
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o06Var2 = v06Var.m) != null && o06Var2.isShowing()) {
                    v06Var.v();
                    return;
                }
                return;
        }
    }
}
