package defpackage;

import android.app.Dialog;
import android.view.View;
public final class bi3 extends gwe {
    public final byte a = 0;
    public final os4 b;

    public bi3(ci3 ci3Var, bi3 bi3Var) {
        this.b = ci3Var;
    }

    @Override
    public final View b(int i) {
        byte b = this.a;
        os4 os4Var = this.b;
        switch (b) {
            case 0:
                Dialog dialog = ((ci3) os4Var).w0;
                if (dialog != null) {
                    return dialog.findViewById(i);
                }
                return null;
            default:
                throw new IllegalStateException("Fragment " + os4Var + " does not have a view");
        }
    }

    @Override
    public final boolean c() {
        switch (this.a) {
            case 0:
                return ((ci3) this.b).A0;
            default:
                return false;
        }
    }

    public bi3(os4 os4Var) {
        this.b = os4Var;
    }
}
