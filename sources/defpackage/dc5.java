package defpackage;

import android.content.Context;
import org.telegram.ui.LaunchActivity;
public final class dc5 extends rc5 {
    public final byte h = 0;
    public final sb9 n;

    public dc5(te5 te5Var, Context context) {
        super(context, true);
        this.n = te5Var;
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.h;
        sb9 sb9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                jc5 jc5Var = ((ec5) sb9Var).N;
                if (jc5Var.F1.getVisibility() == 0 && jc5Var.B4) {
                    jc5Var.z0(this, true);
                    return;
                }
                return;
            default:
                super.onAttachedToWindow();
                te5 te5Var = (te5) sb9Var;
                if (te5Var.r && getParticipant() != null) {
                    te5Var.E(this, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        byte b = this.h;
        sb9 sb9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                jc5 jc5Var = ((ec5) sb9Var).N;
                jc5 jc5Var2 = jc5.o5;
                jc5Var.z0(this, false);
                return;
            default:
                super.onDetachedFromWindow();
                ((te5) sb9Var).E(this, false);
                return;
        }
    }

    public dc5(ec5 ec5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = ec5Var;
    }
}
