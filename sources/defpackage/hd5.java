package defpackage;

import android.content.Context;
import org.telegram.ui.LaunchActivity;
public final class hd5 extends ud5 {
    public final byte h = 0;
    public final sd9 n;

    public hd5(vf5 vf5Var, Context context) {
        super(context, true);
        this.n = vf5Var;
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.h;
        sd9 sd9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                nd5 nd5Var = ((id5) sd9Var).N;
                if (nd5Var.F1.getVisibility() == 0 && nd5Var.B4) {
                    nd5Var.z0(this, true);
                    return;
                }
                return;
            default:
                super.onAttachedToWindow();
                vf5 vf5Var = (vf5) sd9Var;
                if (vf5Var.r && getParticipant() != null) {
                    vf5Var.E(this, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        byte b = this.h;
        sd9 sd9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                nd5 nd5Var = ((id5) sd9Var).N;
                nd5 nd5Var2 = nd5.o5;
                nd5Var.z0(this, false);
                return;
            default:
                super.onDetachedFromWindow();
                ((vf5) sd9Var).E(this, false);
                return;
        }
    }

    public hd5(id5 id5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = id5Var;
    }
}
