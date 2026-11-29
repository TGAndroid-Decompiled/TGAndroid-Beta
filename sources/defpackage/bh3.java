package defpackage;

import android.app.Dialog;
import android.view.View;
public final class bh3 extends oqe {
    public final byte a = 0;
    public final jq4 b;

    public bh3(ch3 ch3Var, bh3 bh3Var) {
        this.b = ch3Var;
    }

    @Override
    public final View b(int i) {
        byte b = this.a;
        jq4 jq4Var = this.b;
        switch (b) {
            case 0:
                Dialog dialog = ((ch3) jq4Var).w0;
                if (dialog != null) {
                    return dialog.findViewById(i);
                }
                return null;
            default:
                throw new IllegalStateException("Fragment " + jq4Var + " does not have a view");
        }
    }

    @Override
    public final boolean c() {
        switch (this.a) {
            case 0:
                return ((ch3) this.b).A0;
            default:
                return false;
        }
    }

    public bh3(jq4 jq4Var) {
        this.b = jq4Var;
    }
}
