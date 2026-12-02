package defpackage;

import android.view.KeyEvent;
public final class rx5 implements k8 {
    public final byte a;
    public final cy5 b;

    public rx5(cy5 cy5Var, byte b) {
        this.a = b;
        this.b = cy5Var;
    }

    @Override
    public final void j(KeyEvent keyEvent) {
        wx5 wx5Var;
        wx5 wx5Var2;
        byte b = this.a;
        cy5 cy5Var = this.b;
        switch (b) {
            case 0:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (wx5Var = cy5Var.m) != null && wx5Var.isShowing()) {
                    cy5Var.v();
                    return;
                }
                return;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (wx5Var2 = cy5Var.m) != null && wx5Var2.isShowing()) {
                    cy5Var.v();
                    return;
                }
                return;
        }
    }
}
