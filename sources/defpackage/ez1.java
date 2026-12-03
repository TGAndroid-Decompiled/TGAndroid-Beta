package defpackage;

import android.view.KeyEvent;
import android.view.View;
public final class ez1 implements View.OnKeyListener {
    public final byte a;
    public final jz4 b;

    public ez1(jz4 jz4Var, byte b) {
        this.a = b;
        this.b = jz4Var;
    }

    @Override
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        byte b = this.a;
        jz4 jz4Var = this.b;
        switch (b) {
            case 0:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !jz4Var.d()) {
                    jz4Var.c(null);
                }
                return true;
            case 1:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !jz4Var.d()) {
                    jz4Var.c(null);
                }
                return true;
            case 2:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !jz4Var.d()) {
                    jz4Var.c(null);
                }
                return true;
            case 3:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1) {
                    jz4Var.c(null);
                }
                return true;
            default:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1) {
                    jz4Var.c(null);
                }
                return true;
        }
    }
}
