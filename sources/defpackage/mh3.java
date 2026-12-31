package defpackage;

import android.app.Dialog;
import android.view.View;
public final class mh3 extends cyh {
    public final byte a = 1;
    public final mr4 b;

    public mh3(nh3 nh3Var, mh3 mh3Var) {
        this.b = nh3Var;
    }

    @Override
    public final View b(int i) {
        byte b = this.a;
        mr4 mr4Var = this.b;
        switch (b) {
            case 0:
                Dialog dialog = ((nh3) mr4Var).z0;
                if (dialog != null) {
                    return dialog.findViewById(i);
                }
                return null;
            default:
                throw new IllegalStateException("Fragment " + mr4Var + " does not have a view");
        }
    }

    @Override
    public final boolean c() {
        switch (this.a) {
            case 0:
                return ((nh3) this.b).D0;
            default:
                return false;
        }
    }

    public mh3(mr4 mr4Var) {
        this.b = mr4Var;
    }
}
