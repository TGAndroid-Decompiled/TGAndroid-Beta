package defpackage;

import android.app.Dialog;
import android.view.View;
public final class gm3 extends vbf {
    public final byte a = 1;
    public final ey4 b;

    public gm3(hm3 hm3Var, gm3 gm3Var) {
        this.b = hm3Var;
    }

    @Override
    public final View b(int i) {
        byte b = this.a;
        ey4 ey4Var = this.b;
        switch (b) {
            case 0:
                Dialog dialog = ((hm3) ey4Var).z0;
                if (dialog != null) {
                    return dialog.findViewById(i);
                }
                return null;
            default:
                throw new IllegalStateException("Fragment " + ey4Var + " does not have a view");
        }
    }

    @Override
    public final boolean c() {
        switch (this.a) {
            case 0:
                return ((hm3) this.b).D0;
            default:
                return false;
        }
    }

    public gm3(ey4 ey4Var) {
        this.b = ey4Var;
    }
}
