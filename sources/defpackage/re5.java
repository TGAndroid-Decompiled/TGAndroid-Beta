package defpackage;

import android.content.Context;
import org.telegram.ui.LaunchActivity;
public final class re5 extends ef5 {
    public final byte h = 1;
    public final xe9 n;

    public re5(fh5 fh5Var, Context context) {
        super(context, true);
        this.n = fh5Var;
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.h;
        xe9 xe9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                xe5 xe5Var = ((se5) xe9Var).N;
                if (xe5Var.F1.getVisibility() == 0 && xe5Var.B4) {
                    xe5Var.z0(this, true);
                    return;
                }
                return;
            default:
                super.onAttachedToWindow();
                fh5 fh5Var = (fh5) xe9Var;
                if (fh5Var.r && getParticipant() != null) {
                    fh5Var.E(this, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        byte b = this.h;
        xe9 xe9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                xe5 xe5Var = ((se5) xe9Var).N;
                xe5 xe5Var2 = xe5.o5;
                xe5Var.z0(this, false);
                return;
            default:
                super.onDetachedFromWindow();
                ((fh5) xe9Var).E(this, false);
                return;
        }
    }

    public re5(se5 se5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = se5Var;
    }
}
