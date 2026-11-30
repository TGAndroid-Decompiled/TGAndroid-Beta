package defpackage;

import android.app.Dialog;
import android.view.View;
public final class eg3 extends vre {
    public final byte a = 0;
    public final jq4 b;

    public eg3(fg3 fg3Var, eg3 eg3Var) {
        this.b = fg3Var;
    }

    @Override
    public final View b(int i) {
        byte b = this.a;
        jq4 jq4Var = this.b;
        switch (b) {
            case 0:
                Dialog dialog = ((fg3) jq4Var).w0;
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
                return ((fg3) this.b).A0;
            default:
                return false;
        }
    }

    public eg3(jq4 jq4Var) {
        this.b = jq4Var;
    }
}
