package defpackage;

import android.view.KeyEvent;
import android.view.View;
public final class qy1 implements View.OnKeyListener {
    public final byte a;
    public final oy4 b;

    public qy1(oy4 oy4Var, byte b) {
        this.a = b;
        this.b = oy4Var;
    }

    @Override
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        byte b = this.a;
        oy4 oy4Var = this.b;
        switch (b) {
            case 0:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !oy4Var.d()) {
                    oy4Var.c(null);
                }
                return true;
            case 1:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !oy4Var.d()) {
                    oy4Var.c(null);
                }
                return true;
            case 2:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !oy4Var.d()) {
                    oy4Var.c(null);
                }
                return true;
            case 3:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1) {
                    oy4Var.c(null);
                }
                return true;
            default:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1) {
                    oy4Var.c(null);
                }
                return true;
        }
    }
}
