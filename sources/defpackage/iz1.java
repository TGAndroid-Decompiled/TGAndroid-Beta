package defpackage;

import android.view.KeyEvent;
import android.view.View;
public final class iz1 implements View.OnKeyListener {
    public final byte a;
    public final o15 b;

    public iz1(o15 o15Var, byte b) {
        this.a = b;
        this.b = o15Var;
    }

    @Override
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        byte b = this.a;
        o15 o15Var = this.b;
        switch (b) {
            case 0:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !o15Var.d()) {
                    o15Var.c(null);
                }
                return true;
            case 1:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !o15Var.d()) {
                    o15Var.c(null);
                }
                return true;
            case 2:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !o15Var.d()) {
                    o15Var.c(null);
                }
                return true;
            case 3:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1) {
                    o15Var.c(null);
                }
                return true;
            default:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1) {
                    o15Var.c(null);
                }
                return true;
        }
    }
}
