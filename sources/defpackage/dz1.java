package defpackage;

import android.view.KeyEvent;
import android.view.View;
public final class dz1 implements View.OnKeyListener {
    public final byte a;
    public final iz4 b;

    public dz1(iz4 iz4Var, byte b) {
        this.a = b;
        this.b = iz4Var;
    }

    @Override
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        byte b = this.a;
        iz4 iz4Var = this.b;
        switch (b) {
            case 0:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !iz4Var.d()) {
                    iz4Var.c(null);
                }
                return true;
            case 1:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !iz4Var.d()) {
                    iz4Var.c(null);
                }
                return true;
            case 2:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !iz4Var.d()) {
                    iz4Var.c(null);
                }
                return true;
            case 3:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1) {
                    iz4Var.c(null);
                }
                return true;
            default:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1) {
                    iz4Var.c(null);
                }
                return true;
        }
    }
}
