package defpackage;

import android.content.Context;
import org.telegram.ui.LaunchActivity;
public final class ig5 extends ug5 {
    public final byte h = 0;
    public final bh9 n;

    public ig5(ni5 ni5Var, Context context) {
        super(context, true);
        this.n = ni5Var;
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.h;
        bh9 bh9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                og5 og5Var = ((jg5) bh9Var).Q;
                if (og5Var.I1.getVisibility() == 0 && og5Var.E4) {
                    og5Var.A0(this, true);
                    return;
                }
                return;
            default:
                super.onAttachedToWindow();
                ni5 ni5Var = (ni5) bh9Var;
                if (ni5Var.r && getParticipant() != null) {
                    ni5Var.E(this, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        byte b = this.h;
        bh9 bh9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                og5 og5Var = ((jg5) bh9Var).Q;
                og5 og5Var2 = og5.r5;
                og5Var.A0(this, false);
                return;
            default:
                super.onDetachedFromWindow();
                ((ni5) bh9Var).E(this, false);
                return;
        }
    }

    public ig5(jg5 jg5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = jg5Var;
    }
}
