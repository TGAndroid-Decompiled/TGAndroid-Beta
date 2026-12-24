package defpackage;

import android.view.KeyEvent;
import android.view.View;
public final class e12 implements View.OnKeyListener {
    public final byte a;
    public final z65 b;

    public e12(z65 z65Var, byte b) {
        this.a = b;
        this.b = z65Var;
    }

    @Override
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        byte b = this.a;
        z65 z65Var = this.b;
        switch (b) {
            case 0:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !z65Var.d()) {
                    z65Var.c(null);
                }
                return true;
            case 1:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !z65Var.d()) {
                    z65Var.c(null);
                }
                return true;
            case 2:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1 && !z65Var.d()) {
                    z65Var.c(null);
                }
                return true;
            case 3:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1) {
                    z65Var.c(null);
                }
                return true;
            default:
                if (i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1) {
                    z65Var.c(null);
                }
                return true;
        }
    }
}
