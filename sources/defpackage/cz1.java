package defpackage;

import android.view.KeyEvent;
import android.view.View;
public final class cz1 implements View.OnKeyListener {
    public final byte a;
    public final s25 b;

    public cz1(s25 s25Var, byte b) {
        this.a = b;
        this.b = s25Var;
    }

    @Override
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        byte b = this.a;
        s25 s25Var = this.b;
        switch (b) {
            case 0:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !s25Var.d()) {
                    s25Var.c(null);
                }
                return true;
            case 1:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !s25Var.d()) {
                    s25Var.c(null);
                }
                return true;
            case 2:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !s25Var.d()) {
                    s25Var.c(null);
                }
                return true;
            case 3:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1) {
                    s25Var.c(null);
                }
                return true;
            default:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1) {
                    s25Var.c(null);
                }
                return true;
        }
    }
}
