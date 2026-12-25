package defpackage;

import android.app.Dialog;
import android.view.View;
public final class em3 extends paf {
    public final byte a = 1;
    public final cy4 b;

    public em3(fm3 fm3Var, em3 em3Var) {
        this.b = fm3Var;
    }

    @Override
    public final View b(int i) {
        byte b = this.a;
        cy4 cy4Var = this.b;
        switch (b) {
            case 0:
                Dialog dialog = ((fm3) cy4Var).z0;
                if (dialog != null) {
                    return dialog.findViewById(i);
                }
                return null;
            default:
                throw new IllegalStateException("Fragment " + cy4Var + " does not have a view");
        }
    }

    @Override
    public final boolean c() {
        switch (this.a) {
            case 0:
                return ((fm3) this.b).D0;
            default:
                return false;
        }
    }

    public em3(cy4 cy4Var) {
        this.b = cy4Var;
    }
}
