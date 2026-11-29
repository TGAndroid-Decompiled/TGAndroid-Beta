package defpackage;

import android.view.KeyEvent;
import android.view.View;
public final class cz1 implements View.OnKeyListener {
    public final byte a;
    public final rx4 b;

    public cz1(rx4 rx4Var, byte b) {
        this.a = b;
        this.b = rx4Var;
    }

    @Override
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        byte b = this.a;
        rx4 rx4Var = this.b;
        switch (b) {
            case 0:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !rx4Var.d()) {
                    rx4Var.c(null);
                }
                return true;
            case 1:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !rx4Var.d()) {
                    rx4Var.c(null);
                }
                return true;
            case 2:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !rx4Var.d()) {
                    rx4Var.c(null);
                }
                return true;
            case 3:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1) {
                    rx4Var.c(null);
                }
                return true;
            default:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1) {
                    rx4Var.c(null);
                }
                return true;
        }
    }
}
