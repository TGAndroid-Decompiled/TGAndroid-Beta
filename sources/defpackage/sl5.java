package defpackage;

import android.content.Context;
import org.telegram.ui.LaunchActivity;
public final class sl5 extends fm5 {
    public final byte h = 1;
    public final to9 n;

    public sl5(fo5 fo5Var, Context context) {
        super(context, true);
        this.n = fo5Var;
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.h;
        to9 to9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                yl5 yl5Var = ((tl5) to9Var).Q;
                if (yl5Var.I1.getVisibility() == 0 && yl5Var.E4) {
                    yl5Var.A0(this, true);
                    return;
                }
                return;
            default:
                super.onAttachedToWindow();
                fo5 fo5Var = (fo5) to9Var;
                if (fo5Var.r && getParticipant() != null) {
                    fo5Var.E(this, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        byte b = this.h;
        to9 to9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                yl5 yl5Var = ((tl5) to9Var).Q;
                yl5 yl5Var2 = yl5.r5;
                yl5Var.A0(this, false);
                return;
            default:
                super.onDetachedFromWindow();
                ((fo5) to9Var).E(this, false);
                return;
        }
    }

    public sl5(tl5 tl5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = tl5Var;
    }
}
