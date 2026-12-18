package defpackage;

import android.content.Context;
import org.telegram.ui.LaunchActivity;
public final class lk5 extends yk5 {
    public final byte h = 0;
    public final an9 n;

    public lk5(ym5 ym5Var, Context context) {
        super(context, true);
        this.n = ym5Var;
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.h;
        an9 an9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                rk5 rk5Var = ((mk5) an9Var).Q;
                if (rk5Var.I1.getVisibility() == 0 && rk5Var.E4) {
                    rk5Var.y0(this, true);
                    return;
                }
                return;
            default:
                super.onAttachedToWindow();
                ym5 ym5Var = (ym5) an9Var;
                if (ym5Var.r && getParticipant() != null) {
                    ym5Var.E(this, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        byte b = this.h;
        an9 an9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                rk5 rk5Var = ((mk5) an9Var).Q;
                rk5 rk5Var2 = rk5.r5;
                rk5Var.y0(this, false);
                return;
            default:
                super.onDetachedFromWindow();
                ((ym5) an9Var).E(this, false);
                return;
        }
    }

    public lk5(mk5 mk5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = mk5Var;
    }
}
