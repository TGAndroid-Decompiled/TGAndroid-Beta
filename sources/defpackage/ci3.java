package defpackage;

import android.app.Dialog;
import android.view.View;
public final class ci3 extends owe {
    public final byte a = 0;
    public final qs4 b;

    public ci3(di3 di3Var, ci3 ci3Var) {
        this.b = di3Var;
    }

    @Override
    public final View b(int i) {
        byte b = this.a;
        qs4 qs4Var = this.b;
        switch (b) {
            case 0:
                Dialog dialog = ((di3) qs4Var).w0;
                if (dialog != null) {
                    return dialog.findViewById(i);
                }
                return null;
            default:
                throw new IllegalStateException("Fragment " + qs4Var + " does not have a view");
        }
    }

    @Override
    public final boolean c() {
        switch (this.a) {
            case 0:
                return ((di3) this.b).A0;
            default:
                return false;
        }
    }

    public ci3(qs4 qs4Var) {
        this.b = qs4Var;
    }
}
