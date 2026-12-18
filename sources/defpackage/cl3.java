package defpackage;

import android.app.Dialog;
import android.view.View;
public final class cl3 extends i9f {
    public final byte a = 1;
    public final ax4 b;

    public cl3(dl3 dl3Var, cl3 cl3Var) {
        this.b = dl3Var;
    }

    @Override
    public final View b(int i) {
        byte b = this.a;
        ax4 ax4Var = this.b;
        switch (b) {
            case 0:
                Dialog dialog = ((dl3) ax4Var).z0;
                if (dialog != null) {
                    return dialog.findViewById(i);
                }
                return null;
            default:
                throw new IllegalStateException("Fragment " + ax4Var + " does not have a view");
        }
    }

    @Override
    public final boolean c() {
        switch (this.a) {
            case 0:
                return ((dl3) this.b).D0;
            default:
                return false;
        }
    }

    public cl3(ax4 ax4Var) {
        this.b = ax4Var;
    }
}
