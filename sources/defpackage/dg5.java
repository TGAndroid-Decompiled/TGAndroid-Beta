package defpackage;

import android.content.Context;
import org.telegram.ui.LaunchActivity;
public final class dg5 extends qg5 {
    public final byte h = 0;
    public final ai9 n;

    public dg5(qi5 qi5Var, Context context) {
        super(context, true);
        this.n = qi5Var;
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.h;
        ai9 ai9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                jg5 jg5Var = ((eg5) ai9Var).N;
                if (jg5Var.F1.getVisibility() == 0 && jg5Var.B4) {
                    jg5Var.A0(this, true);
                    return;
                }
                return;
            default:
                super.onAttachedToWindow();
                qi5 qi5Var = (qi5) ai9Var;
                if (qi5Var.r && getParticipant() != null) {
                    qi5Var.E(this, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        byte b = this.h;
        ai9 ai9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                jg5 jg5Var = ((eg5) ai9Var).N;
                jg5 jg5Var2 = jg5.o5;
                jg5Var.A0(this, false);
                return;
            default:
                super.onDetachedFromWindow();
                ((qi5) ai9Var).E(this, false);
                return;
        }
    }

    public dg5(eg5 eg5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = eg5Var;
    }
}
