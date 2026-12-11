package defpackage;

import android.view.KeyEvent;
import android.view.View;
public final class jz1 implements View.OnKeyListener {
    public final byte a;
    public final w05 b;

    public jz1(w05 w05Var, byte b) {
        this.a = b;
        this.b = w05Var;
    }

    @Override
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        byte b = this.a;
        w05 w05Var = this.b;
        switch (b) {
            case 0:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !w05Var.d()) {
                    w05Var.c(null);
                }
                return true;
            case 1:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !w05Var.d()) {
                    w05Var.c(null);
                }
                return true;
            case 2:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !w05Var.d()) {
                    w05Var.c(null);
                }
                return true;
            case 3:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1) {
                    w05Var.c(null);
                }
                return true;
            default:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1) {
                    w05Var.c(null);
                }
                return true;
        }
    }
}
