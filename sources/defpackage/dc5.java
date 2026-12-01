package defpackage;

import android.content.Context;
import org.telegram.ui.LaunchActivity;
public final class dc5 extends qc5 {
    public final byte h = 0;
    public final pb9 n;

    public dc5(se5 se5Var, Context context) {
        super(context, true);
        this.n = se5Var;
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.h;
        pb9 pb9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                jc5 jc5Var = ((ec5) pb9Var).N;
                if (jc5Var.F1.getVisibility() == 0 && jc5Var.B4) {
                    jc5Var.z0(this, true);
                    return;
                }
                return;
            default:
                super.onAttachedToWindow();
                se5 se5Var = (se5) pb9Var;
                if (se5Var.r && getParticipant() != null) {
                    se5Var.E(this, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        byte b = this.h;
        pb9 pb9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                jc5 jc5Var = ((ec5) pb9Var).N;
                jc5 jc5Var2 = jc5.o5;
                jc5Var.z0(this, false);
                return;
            default:
                super.onDetachedFromWindow();
                ((se5) pb9Var).E(this, false);
                return;
        }
    }

    public dc5(ec5 ec5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = ec5Var;
    }
}
