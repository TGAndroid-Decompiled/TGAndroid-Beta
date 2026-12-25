package defpackage;

import android.content.Context;
import org.telegram.ui.LaunchActivity;
public final class ol5 extends bm5 {
    public final byte h = 1;
    public final tn9 n;

    public ol5(bo5 bo5Var, Context context) {
        super(context, true);
        this.n = bo5Var;
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.h;
        tn9 tn9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                ul5 ul5Var = ((pl5) tn9Var).Q;
                if (ul5Var.I1.getVisibility() == 0 && ul5Var.E4) {
                    ul5Var.A0(this, true);
                    return;
                }
                return;
            default:
                super.onAttachedToWindow();
                bo5 bo5Var = (bo5) tn9Var;
                if (bo5Var.r && getParticipant() != null) {
                    bo5Var.E(this, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        byte b = this.h;
        tn9 tn9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                ul5 ul5Var = ((pl5) tn9Var).Q;
                ul5 ul5Var2 = ul5.r5;
                ul5Var.A0(this, false);
                return;
            default:
                super.onDetachedFromWindow();
                ((bo5) tn9Var).E(this, false);
                return;
        }
    }

    public ol5(pl5 pl5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = pl5Var;
    }
}
