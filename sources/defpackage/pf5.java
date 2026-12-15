package defpackage;

import android.content.Context;
import org.telegram.ui.LaunchActivity;
public final class pf5 extends cg5 {
    public final byte h = 1;
    public final dg9 n;

    public pf5(di5 di5Var, Context context) {
        super(context, true);
        this.n = di5Var;
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.h;
        dg9 dg9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                vf5 vf5Var = ((qf5) dg9Var).N;
                if (vf5Var.F1.getVisibility() == 0 && vf5Var.B4) {
                    vf5Var.z0(this, true);
                    return;
                }
                return;
            default:
                super.onAttachedToWindow();
                di5 di5Var = (di5) dg9Var;
                if (di5Var.r && getParticipant() != null) {
                    di5Var.E(this, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        byte b = this.h;
        dg9 dg9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                vf5 vf5Var = ((qf5) dg9Var).N;
                vf5 vf5Var2 = vf5.o5;
                vf5Var.z0(this, false);
                return;
            default:
                super.onDetachedFromWindow();
                ((di5) dg9Var).E(this, false);
                return;
        }
    }

    public pf5(qf5 qf5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = qf5Var;
    }
}
