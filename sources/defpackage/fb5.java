package defpackage;

import android.content.Context;
import org.telegram.ui.LaunchActivity;
public final class fb5 extends sb5 {
    public final byte h = 0;
    public final qa9 n;

    public fb5(ud5 ud5Var, Context context) {
        super(context, true);
        this.n = ud5Var;
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.h;
        qa9 qa9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                lb5 lb5Var = ((gb5) qa9Var).N;
                if (lb5Var.J1.getVisibility() == 0 && lb5Var.F4) {
                    lb5Var.F0(this, true);
                    return;
                }
                return;
            default:
                super.onAttachedToWindow();
                ud5 ud5Var = (ud5) qa9Var;
                if (ud5Var.r && getParticipant() != null) {
                    ud5Var.E(this, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        byte b = this.h;
        qa9 qa9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                lb5 lb5Var = ((gb5) qa9Var).N;
                lb5 lb5Var2 = lb5.s5;
                lb5Var.F0(this, false);
                return;
            default:
                super.onDetachedFromWindow();
                ((ud5) qa9Var).E(this, false);
                return;
        }
    }

    public fb5(gb5 gb5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = gb5Var;
    }
}
