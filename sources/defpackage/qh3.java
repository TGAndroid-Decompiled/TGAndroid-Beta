package defpackage;

import android.app.Dialog;
import android.view.View;
public final class qh3 extends bue {
    public final byte a = 0;
    public final zr4 b;

    public qh3(rh3 rh3Var, qh3 qh3Var) {
        this.b = rh3Var;
    }

    @Override
    public final View b(int i) {
        byte b = this.a;
        zr4 zr4Var = this.b;
        switch (b) {
            case 0:
                Dialog dialog = ((rh3) zr4Var).w0;
                if (dialog != null) {
                    return dialog.findViewById(i);
                }
                return null;
            default:
                throw new IllegalStateException("Fragment " + zr4Var + " does not have a view");
        }
    }

    @Override
    public final boolean c() {
        switch (this.a) {
            case 0:
                return ((rh3) this.b).A0;
            default:
                return false;
        }
    }

    public qh3(zr4 zr4Var) {
        this.b = zr4Var;
    }
}
