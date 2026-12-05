package defpackage;

import android.app.Dialog;
import android.view.View;
public final class qh3 extends qve {
    public final byte a = 1;
    public final is4 b;

    public qh3(rh3 rh3Var, qh3 qh3Var) {
        this.b = rh3Var;
    }

    @Override
    public final View b(int i) {
        byte b = this.a;
        is4 is4Var = this.b;
        switch (b) {
            case 0:
                Dialog dialog = ((rh3) is4Var).w0;
                if (dialog != null) {
                    return dialog.findViewById(i);
                }
                return null;
            default:
                throw new IllegalStateException("Fragment " + is4Var + " does not have a view");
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

    public qh3(is4 is4Var) {
        this.b = is4Var;
    }
}
