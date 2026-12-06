package defpackage;

import android.content.Context;
import org.telegram.ui.LaunchActivity;
public final class nd5 extends ae5 {
    public final byte h = 1;
    public final be9 n;

    public nd5(bg5 bg5Var, Context context) {
        super(context, true);
        this.n = bg5Var;
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.h;
        be9 be9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                td5 td5Var = ((od5) be9Var).N;
                if (td5Var.F1.getVisibility() == 0 && td5Var.B4) {
                    td5Var.z0(this, true);
                    return;
                }
                return;
            default:
                super.onAttachedToWindow();
                bg5 bg5Var = (bg5) be9Var;
                if (bg5Var.r && getParticipant() != null) {
                    bg5Var.E(this, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        byte b = this.h;
        be9 be9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                td5 td5Var = ((od5) be9Var).N;
                td5 td5Var2 = td5.o5;
                td5Var.z0(this, false);
                return;
            default:
                super.onDetachedFromWindow();
                ((bg5) be9Var).E(this, false);
                return;
        }
    }

    public nd5(od5 od5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = od5Var;
    }
}
