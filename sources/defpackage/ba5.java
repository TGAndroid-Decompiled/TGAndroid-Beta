package defpackage;

import android.content.Context;
import org.telegram.ui.LaunchActivity;
public final class ba5 extends oa5 {
    public final byte h = 0;
    public final k99 n;

    public ba5(qc5 qc5Var, Context context) {
        super(context, true);
        this.n = qc5Var;
    }

    @Override
    public final void onAttachedToWindow() {
        byte b = this.h;
        k99 k99Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                ha5 ha5Var = ((ca5) k99Var).N;
                if (ha5Var.J1.getVisibility() == 0 && ha5Var.F4) {
                    ha5Var.F0(this, true);
                    return;
                }
                return;
            default:
                super.onAttachedToWindow();
                qc5 qc5Var = (qc5) k99Var;
                if (qc5Var.r && getParticipant() != null) {
                    qc5Var.E(this, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        byte b = this.h;
        k99 k99Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                ha5 ha5Var = ((ca5) k99Var).N;
                ha5 ha5Var2 = ha5.s5;
                ha5Var.F0(this, false);
                return;
            default:
                super.onDetachedFromWindow();
                ((qc5) k99Var).E(this, false);
                return;
        }
    }

    public ba5(ca5 ca5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = ca5Var;
    }
}
