package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.TwoStepVerificationActivity;
public final class pec extends sd9 {
    public final Context c;
    public final TwoStepVerificationActivity d;

    public pec(TwoStepVerificationActivity twoStepVerificationActivity, Context context) {
        this.d = twoStepVerificationActivity;
        this.c = context;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        if (ue9Var.f == 0) {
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
    public final void t(ue9 ue9Var, int i) {
        int i2;
        int i3;
        int i4 = ue9Var.f;
        View view = ue9Var.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i4 != 0) {
            if (i4 == 1) {
                tsb tsbVar = (tsb) view;
                if (i == twoStepVerificationActivity.Q) {
                    tsbVar.setText(ag6.M0(2131745220, null));
                    return;
                } else if (i == twoStepVerificationActivity.T) {
                    tsbVar.setText(ag6.M0(2131751099, null));
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        bub bubVar = (bub) view;
        int i5 = lvb.G6;
        bubVar.setTag(Integer.valueOf(i5));
        jwb.X(bubVar.getTextView(), i5, null);
        i2 = twoStepVerificationActivity.changePasswordRow;
        if (i == i2) {
            bubVar.b(ag6.M0(2131752514, null), true);
        } else if (i != twoStepVerificationActivity.P) {
            i3 = twoStepVerificationActivity.turnPasswordOffRow;
            if (i == i3) {
                bubVar.b(ag6.M0(2131743538, null), true);
            } else if (i == twoStepVerificationActivity.S) {
                bubVar.b(ag6.M0(2131752504, null), false);
            } else if (i == twoStepVerificationActivity.R) {
                bubVar.b(ag6.M0(2131745187, null), false);
            }
        } else {
            bubVar.b(ag6.M0(2131745221, null), true);
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        View bubVar;
        Context context = this.c;
        if (i != 0) {
            bubVar = new tsb(context);
        } else {
            bubVar = new bub(context);
            jwb.h(lvb.d6, null, bubVar);
        }
        return new ue9(bubVar);
    }
}
