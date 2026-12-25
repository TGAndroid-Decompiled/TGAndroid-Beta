package defpackage;

import android.view.KeyEvent;
import android.view.View;
public final class c12 implements View.OnKeyListener {
    public final byte a;
    public final w65 b;

    public c12(w65 w65Var, byte b) {
        this.a = b;
        this.b = w65Var;
    }

    @Override
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        byte b = this.a;
        w65 w65Var = this.b;
        switch (b) {
            case 0:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !w65Var.d()) {
                    w65Var.c(null);
                }
                return true;
            case 1:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !w65Var.d()) {
                    w65Var.c(null);
                }
                return true;
            case 2:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !w65Var.d()) {
                    w65Var.c(null);
                }
                return true;
            case 3:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1) {
                    w65Var.c(null);
                }
                return true;
            default:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1) {
                    w65Var.c(null);
                }
                return true;
        }
    }
}
