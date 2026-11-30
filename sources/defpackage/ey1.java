package defpackage;

import android.view.KeyEvent;
import android.view.View;
public final class ey1 implements View.OnKeyListener {
    public final byte a;
    public final ww4 b;

    public ey1(ww4 ww4Var, byte b) {
        this.a = b;
        this.b = ww4Var;
    }

    @Override
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        byte b = this.a;
        ww4 ww4Var = this.b;
        switch (b) {
            case 0:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !ww4Var.d()) {
                    ww4Var.c(null);
                }
                return true;
            case 1:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !ww4Var.d()) {
                    ww4Var.c(null);
                }
                return true;
            case 2:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !ww4Var.d()) {
                    ww4Var.c(null);
                }
                return true;
            case 3:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1) {
                    ww4Var.c(null);
                }
                return true;
            default:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1) {
                    ww4Var.c(null);
                }
                return true;
        }
    }
}
