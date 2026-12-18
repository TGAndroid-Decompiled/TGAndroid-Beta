package defpackage;

import android.view.KeyEvent;
import android.view.View;
public final class g02 implements View.OnKeyListener {
    public final byte a;
    public final s55 b;

    public g02(s55 s55Var, byte b) {
        this.a = b;
        this.b = s55Var;
    }

    @Override
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        byte b = this.a;
        s55 s55Var = this.b;
        switch (b) {
            case 0:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !s55Var.d()) {
                    s55Var.c(null);
                }
                return true;
            case 1:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !s55Var.d()) {
                    s55Var.c(null);
                }
                return true;
            case 2:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !s55Var.d()) {
                    s55Var.c(null);
                }
                return true;
            case 3:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1) {
                    s55Var.c(null);
                }
                return true;
            default:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1) {
                    s55Var.c(null);
                }
                return true;
        }
    }
}
