package defpackage;

import android.content.Context;
import org.telegram.ui.LaunchActivity;
public final class gg5 extends sg5 {
    public final byte h = 0;
    public final jf9 n;

    public gg5(li5 li5Var, Context context) {
        super(context, true);
        this.n = li5Var;
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.h;
        jf9 jf9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                mg5 mg5Var = ((hg5) jf9Var).Q;
                if (mg5Var.I1.getVisibility() == 0 && mg5Var.E4) {
                    mg5Var.A0(this, true);
                    return;
                }
                return;
            default:
                super.onAttachedToWindow();
                li5 li5Var = (li5) jf9Var;
                if (li5Var.r && getParticipant() != null) {
                    li5Var.E(this, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        byte b = this.h;
        jf9 jf9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                mg5 mg5Var = ((hg5) jf9Var).Q;
                mg5 mg5Var2 = mg5.r5;
                mg5Var.A0(this, false);
                return;
            default:
                super.onDetachedFromWindow();
                ((li5) jf9Var).E(this, false);
                return;
        }
    }

    public gg5(hg5 hg5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = hg5Var;
    }
}
