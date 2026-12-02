package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.TwoStepVerificationActivity;
public final class adc extends lc9 {
    public final Context c;
    public final TwoStepVerificationActivity d;

    public adc(TwoStepVerificationActivity twoStepVerificationActivity, Context context) {
        this.d = twoStepVerificationActivity;
        this.c = context;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        if (pd9Var.f == 0) {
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
    public final void t(pd9 pd9Var, int i) {
        int i2;
        int i3;
        int i4 = pd9Var.f;
        View view = pd9Var.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i4 != 0) {
            if (i4 == 1) {
                grb grbVar = (grb) view;
                if (i == twoStepVerificationActivity.Q) {
                    grbVar.setText(pf6.M0(2131745263, null));
                    return;
                } else if (i == twoStepVerificationActivity.T) {
                    grbVar.setText(pf6.M0(2131751099, null));
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        osb osbVar = (osb) view;
        int i5 = xtb.G6;
        osbVar.setTag(Integer.valueOf(i5));
        vub.X(osbVar.getTextView(), i5, null);
        i2 = twoStepVerificationActivity.changePasswordRow;
        if (i == i2) {
            osbVar.b(pf6.M0(2131752514, null), true);
        } else if (i != twoStepVerificationActivity.P) {
            i3 = twoStepVerificationActivity.turnPasswordOffRow;
            if (i == i3) {
                osbVar.b(pf6.M0(2131743583, null), true);
            } else if (i == twoStepVerificationActivity.S) {
                osbVar.b(pf6.M0(2131752504, null), false);
            } else if (i == twoStepVerificationActivity.R) {
                osbVar.b(pf6.M0(2131745230, null), false);
            }
        } else {
            osbVar.b(pf6.M0(2131745264, null), true);
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        View osbVar;
        Context context = this.c;
        if (i != 0) {
            osbVar = new grb(context);
        } else {
            osbVar = new osb(context);
            vub.h(xtb.d6, null, osbVar);
        }
        return new pd9(osbVar);
    }
}
