package defpackage;

import android.content.Context;
import org.telegram.ui.LaunchActivity;
public final class of5 extends bg5 {
    public final byte h = 1;
    public final cg9 n;

    public of5(ci5 ci5Var, Context context) {
        super(context, true);
        this.n = ci5Var;
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.h;
        cg9 cg9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                uf5 uf5Var = ((pf5) cg9Var).N;
                if (uf5Var.F1.getVisibility() == 0 && uf5Var.B4) {
                    uf5Var.z0(this, true);
                    return;
                }
                return;
            default:
                super.onAttachedToWindow();
                ci5 ci5Var = (ci5) cg9Var;
                if (ci5Var.r && getParticipant() != null) {
                    ci5Var.E(this, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        byte b = this.h;
        cg9 cg9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                uf5 uf5Var = ((pf5) cg9Var).N;
                uf5 uf5Var2 = uf5.o5;
                uf5Var.z0(this, false);
                return;
            default:
                super.onDetachedFromWindow();
                ((ci5) cg9Var).E(this, false);
                return;
        }
    }

    public of5(pf5 pf5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = pf5Var;
    }
}
