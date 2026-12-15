package defpackage;

import android.app.Dialog;
import android.view.View;
public final class oi3 extends qye {
    public final byte a = 1;
    public final et4 b;

    public oi3(pi3 pi3Var, oi3 oi3Var) {
        this.b = pi3Var;
    }

    @Override
    public final View b(int i) {
        byte b = this.a;
        et4 et4Var = this.b;
        switch (b) {
            case 0:
                Dialog dialog = ((pi3) et4Var).w0;
                if (dialog != null) {
                    return dialog.findViewById(i);
                }
                return null;
            default:
                throw new IllegalStateException("Fragment " + et4Var + " does not have a view");
        }
    }

    @Override
    public final boolean c() {
        switch (this.a) {
            case 0:
                return ((pi3) this.b).A0;
            default:
                return false;
        }
    }

    public oi3(et4 et4Var) {
        this.b = et4Var;
    }
}
