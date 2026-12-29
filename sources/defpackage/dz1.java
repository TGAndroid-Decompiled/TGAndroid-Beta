package defpackage;

import android.view.KeyEvent;
import android.view.View;
public final class dz1 implements View.OnKeyListener {
    public final byte a;
    public final t25 b;

    public dz1(t25 t25Var, byte b) {
        this.a = b;
        this.b = t25Var;
    }

    @Override
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        byte b = this.a;
        t25 t25Var = this.b;
        switch (b) {
            case 0:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !t25Var.d()) {
                    t25Var.c(null);
                }
                return true;
            case 1:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !t25Var.d()) {
                    t25Var.c(null);
                }
                return true;
            case 2:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !t25Var.d()) {
                    t25Var.c(null);
                }
                return true;
            case 3:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1) {
                    t25Var.c(null);
                }
                return true;
            case 4:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1) {
                    t25Var.c(null);
                }
                return true;
            default:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1) {
                    t25Var.c(null);
                }
                return true;
        }
    }
}
