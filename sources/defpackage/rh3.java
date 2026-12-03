package defpackage;

import android.app.Dialog;
import android.view.View;
public final class rh3 extends aue {
    public final byte a = 1;
    public final as4 b;

    public rh3(sh3 sh3Var, rh3 rh3Var) {
        this.b = sh3Var;
    }

    @Override
    public final View b(int i) {
        byte b = this.a;
        as4 as4Var = this.b;
        switch (b) {
            case 0:
                Dialog dialog = ((sh3) as4Var).w0;
                if (dialog != null) {
                    return dialog.findViewById(i);
                }
                return null;
            default:
                throw new IllegalStateException("Fragment " + as4Var + " does not have a view");
        }
    }

    @Override
    public final boolean c() {
        switch (this.a) {
            case 0:
                return ((sh3) this.b).A0;
            default:
                return false;
        }
    }

    public rh3(as4 as4Var) {
        this.b = as4Var;
    }
}
