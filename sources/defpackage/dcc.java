package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.TwoStepVerificationActivity;
public final class dcc extends sb9 {
    public final Context c;
    public final TwoStepVerificationActivity d;

    public dcc(TwoStepVerificationActivity twoStepVerificationActivity, Context context) {
        this.d = twoStepVerificationActivity;
        this.c = context;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        if (yc9Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (!twoStepVerificationActivity.H && twoStepVerificationActivity.J != null) {
            return twoStepVerificationActivity.U;
        }
        return 0;
    }

    @Override
    public final int d(int i) {
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i != twoStepVerificationActivity.Q && i != twoStepVerificationActivity.T) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        int i2;
        int i3;
        int i4 = yc9Var.f;
        View view = yc9Var.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i4 != 0) {
            if (i4 == 1) {
                lqb lqbVar = (lqb) view;
                if (i == twoStepVerificationActivity.Q) {
                    lqbVar.setText(ve6.M0(2131745268, null));
                    return;
                } else if (i == twoStepVerificationActivity.T) {
                    lqbVar.setText(ve6.M0(2131751099, null));
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        trb trbVar = (trb) view;
        int i5 = ctb.G6;
        trbVar.setTag(Integer.valueOf(i5));
        aub.X(trbVar.getTextView(), i5, null);
        i2 = twoStepVerificationActivity.changePasswordRow;
        if (i == i2) {
            trbVar.b(ve6.M0(2131752514, null), true);
        } else if (i != twoStepVerificationActivity.P) {
            i3 = twoStepVerificationActivity.turnPasswordOffRow;
            if (i == i3) {
                trbVar.b(ve6.M0(2131743589, null), true);
            } else if (i == twoStepVerificationActivity.S) {
                trbVar.b(ve6.M0(2131752504, null), false);
            } else if (i == twoStepVerificationActivity.R) {
                trbVar.b(ve6.M0(2131745235, null), false);
            }
        } else {
            trbVar.b(ve6.M0(2131745269, null), true);
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        View trbVar;
        Context context = this.c;
        if (i != 0) {
            trbVar = new lqb(context);
        } else {
            trbVar = new trb(context);
            aub.h(ctb.d6, null, trbVar);
        }
        return new yc9(trbVar);
    }
}
