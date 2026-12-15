package defpackage;

import android.view.KeyEvent;
public final class h06 implements m8 {
    public final byte a;
    public final t06 b;

    public h06(t06 t06Var, byte b) {
        this.a = b;
        this.b = t06Var;
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        m06 m06Var;
        m06 m06Var2;
        byte b = this.a;
        t06 t06Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m06Var = t06Var.m) != null && m06Var.isShowing()) {
                    t06Var.v();
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m06Var2 = t06Var.m) != null && m06Var2.isShowing()) {
                    t06Var.v();
                    return;
                }
                return;
        }
    }
}
