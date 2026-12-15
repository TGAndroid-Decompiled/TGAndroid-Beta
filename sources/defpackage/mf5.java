package defpackage;

import android.content.Context;
import org.telegram.ui.LaunchActivity;
public final class mf5 extends zf5 {
    public final byte h = 1;
    public final zf9 n;

    public mf5(ai5 ai5Var, Context context) {
        super(context, true);
        this.n = ai5Var;
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.h;
        zf9 zf9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                sf5 sf5Var = ((nf5) zf9Var).N;
                if (sf5Var.F1.getVisibility() == 0 && sf5Var.B4) {
                    sf5Var.z0(this, true);
                    return;
                }
                return;
            default:
                super.onAttachedToWindow();
                ai5 ai5Var = (ai5) zf9Var;
                if (ai5Var.r && getParticipant() != null) {
                    ai5Var.E(this, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        byte b = this.h;
        zf9 zf9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                sf5 sf5Var = ((nf5) zf9Var).N;
                sf5 sf5Var2 = sf5.o5;
                sf5Var.z0(this, false);
                return;
            default:
                super.onDetachedFromWindow();
                ((ai5) zf9Var).E(this, false);
                return;
        }
    }

    public mf5(nf5 nf5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = nf5Var;
    }
}
