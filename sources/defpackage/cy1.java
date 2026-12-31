package defpackage;

import android.view.KeyEvent;
import android.view.View;
public final class cy1 implements View.OnKeyListener {
    public final byte a;
    public final d05 b;

    public cy1(d05 d05Var, byte b) {
        this.a = b;
        this.b = d05Var;
    }

    @Override
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        byte b = this.a;
        d05 d05Var = this.b;
        switch (b) {
            case 0:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !d05Var.d()) {
                    d05Var.c(null);
                }
                return true;
            case 1:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !d05Var.d()) {
                    d05Var.c(null);
                }
                return true;
            case 2:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !d05Var.d()) {
                    d05Var.c(null);
                }
                return true;
            case 3:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1) {
                    d05Var.c(null);
                }
                return true;
            case 4:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1) {
                    d05Var.c(null);
                }
                return true;
            default:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1) {
                    d05Var.c(null);
                }
                return true;
        }
    }
}
