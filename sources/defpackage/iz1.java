package defpackage;

import android.view.KeyEvent;
import android.view.View;
public final class iz1 implements View.OnKeyListener {
    public final byte a;
    public final xz4 b;

    public iz1(xz4 xz4Var, byte b) {
        this.a = b;
        this.b = xz4Var;
    }

    @Override
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        byte b = this.a;
        xz4 xz4Var = this.b;
        switch (b) {
            case 0:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !xz4Var.d()) {
                    xz4Var.c(null);
                }
                return true;
            case 1:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !xz4Var.d()) {
                    xz4Var.c(null);
                }
                return true;
            case 2:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !xz4Var.d()) {
                    xz4Var.c(null);
                }
                return true;
            case 3:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1) {
                    xz4Var.c(null);
                }
                return true;
            default:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1) {
                    xz4Var.c(null);
                }
                return true;
        }
    }
}
