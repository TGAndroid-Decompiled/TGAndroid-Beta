package defpackage;

import android.content.Context;
import org.telegram.ui.LaunchActivity;
public final class rf5 extends eg5 {
    public final byte h = 1;
    public final fg9 n;

    public rf5(fi5 fi5Var, Context context) {
        super(context, true);
        this.n = fi5Var;
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.h;
        fg9 fg9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                xf5 xf5Var = ((sf5) fg9Var).N;
                if (xf5Var.F1.getVisibility() == 0 && xf5Var.B4) {
                    xf5Var.z0(this, true);
                    return;
                }
                return;
            default:
                super.onAttachedToWindow();
                fi5 fi5Var = (fi5) fg9Var;
                if (fi5Var.r && getParticipant() != null) {
                    fi5Var.E(this, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        byte b = this.h;
        fg9 fg9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                xf5 xf5Var = ((sf5) fg9Var).N;
                xf5 xf5Var2 = xf5.o5;
                xf5Var.z0(this, false);
                return;
            default:
                super.onDetachedFromWindow();
                ((fi5) fg9Var).E(this, false);
                return;
        }
    }

    public rf5(sf5 sf5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = sf5Var;
    }
}
