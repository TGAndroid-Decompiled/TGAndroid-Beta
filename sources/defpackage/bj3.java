package defpackage;

import android.app.Dialog;
import android.view.View;
public final class bj3 extends amh {
    public final byte a = 0;
    public final zt4 b;

    public bj3(cj3 cj3Var, bj3 bj3Var) {
        this.b = cj3Var;
    }

    @Override
    public final View b(int i) {
        byte b = this.a;
        zt4 zt4Var = this.b;
        switch (b) {
            case 0:
                Dialog dialog = ((cj3) zt4Var).z0;
                if (dialog != null) {
                    return dialog.findViewById(i);
                }
                return null;
            default:
                throw new IllegalStateException("Fragment " + zt4Var + " does not have a view");
        }
    }

    @Override
    public final boolean c() {
        switch (this.a) {
            case 0:
                return ((cj3) this.b).D0;
            default:
                return false;
        }
    }

    public bj3(zt4 zt4Var) {
        this.b = zt4Var;
    }
}
