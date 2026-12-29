package defpackage;

import android.app.Dialog;
import android.view.View;
public final class cj3 extends rph {
    public final byte a = 1;
    public final au4 b;

    public cj3(dj3 dj3Var, cj3 cj3Var) {
        this.b = dj3Var;
    }

    @Override
    public final View b(int i) {
        byte b = this.a;
        au4 au4Var = this.b;
        switch (b) {
            case 0:
                Dialog dialog = ((dj3) au4Var).z0;
                if (dialog != null) {
                    return dialog.findViewById(i);
                }
                return null;
            default:
                throw new IllegalStateException("Fragment " + au4Var + " does not have a view");
        }
    }

    @Override
    public final boolean c() {
        switch (this.a) {
            case 0:
                return ((dj3) this.b).D0;
            default:
                return false;
        }
    }

    public cj3(au4 au4Var) {
        this.b = au4Var;
    }
}
