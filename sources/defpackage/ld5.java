package defpackage;

import android.content.Context;
import org.telegram.ui.LaunchActivity;
public final class ld5 extends xd5 {
    public final byte h = 0;
    public final qb9 n;

    public ld5(of5 of5Var, Context context) {
        super(context, true);
        this.n = of5Var;
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.h;
        qb9 qb9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                rd5 rd5Var = ((md5) qb9Var).Q;
                if (rd5Var.I1.getVisibility() == 0 && rd5Var.E4) {
                    rd5Var.z0(this, true);
                    return;
                }
                return;
            default:
                super.onAttachedToWindow();
                of5 of5Var = (of5) qb9Var;
                if (of5Var.r && getParticipant() != null) {
                    of5Var.E(this, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        byte b = this.h;
        qb9 qb9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                rd5 rd5Var = ((md5) qb9Var).Q;
                rd5 rd5Var2 = rd5.r5;
                rd5Var.z0(this, false);
                return;
            default:
                super.onDetachedFromWindow();
                ((of5) qb9Var).E(this, false);
                return;
        }
    }

    public ld5(md5 md5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = md5Var;
    }
}
