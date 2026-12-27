package defpackage;

import android.content.Context;
import org.telegram.ui.LaunchActivity;
public final class jl5 extends wl5 {
    public final byte h = 0;
    public final no9 n;

    public jl5(wn5 wn5Var, Context context) {
        super(context, true);
        this.n = wn5Var;
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.h;
        no9 no9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                pl5 pl5Var = ((kl5) no9Var).Q;
                if (pl5Var.I1.getVisibility() == 0 && pl5Var.E4) {
                    pl5Var.A0(this, true);
                    return;
                }
                return;
            default:
                super.onAttachedToWindow();
                wn5 wn5Var = (wn5) no9Var;
                if (wn5Var.r && getParticipant() != null) {
                    wn5Var.E(this, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        byte b = this.h;
        no9 no9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                pl5 pl5Var = ((kl5) no9Var).Q;
                pl5 pl5Var2 = pl5.r5;
                pl5Var.A0(this, false);
                return;
            default:
                super.onDetachedFromWindow();
                ((wn5) no9Var).E(this, false);
                return;
        }
    }

    public jl5(kl5 kl5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = kl5Var;
    }
}
