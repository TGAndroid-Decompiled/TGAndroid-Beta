package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.TwoStepVerificationActivity;
public final class bac extends t99 {
    public final Context c;
    public final TwoStepVerificationActivity d;

    public bac(TwoStepVerificationActivity twoStepVerificationActivity, Context context) {
        this.d = twoStepVerificationActivity;
        this.c = context;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        if (xa9Var.f == 0) {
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
    public final void t(xa9 xa9Var, int i) {
        int i2;
        int i3;
        int i4 = xa9Var.f;
        View view = xa9Var.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i4 != 0) {
            if (i4 == 1) {
                job jobVar = (job) view;
                if (i == twoStepVerificationActivity.Q) {
                    jobVar.setText(nd6.M0(2131745244, null));
                    return;
                } else if (i == twoStepVerificationActivity.T) {
                    jobVar.setText(nd6.M0(2131751075, null));
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        rpb rpbVar = (rpb) view;
        int i5 = brb.G6;
        rpbVar.setTag(Integer.valueOf(i5));
        asb.X(rpbVar.getTextView(), i5, null);
        i2 = twoStepVerificationActivity.changePasswordRow;
        if (i == i2) {
            rpbVar.b(nd6.M0(2131752490, null), true);
        } else if (i != twoStepVerificationActivity.P) {
            i3 = twoStepVerificationActivity.turnPasswordOffRow;
            if (i == i3) {
                rpbVar.b(nd6.M0(2131743565, null), true);
            } else if (i == twoStepVerificationActivity.S) {
                rpbVar.b(nd6.M0(2131752480, null), false);
            } else if (i == twoStepVerificationActivity.R) {
                rpbVar.b(nd6.M0(2131745211, null), false);
            }
        } else {
            rpbVar.b(nd6.M0(2131745245, null), true);
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        View rpbVar;
        Context context = this.c;
        if (i != 0) {
            rpbVar = new job(context);
        } else {
            rpbVar = new rpb(context);
            asb.h(brb.d6, null, rpbVar);
        }
        return new xa9(rpbVar);
    }
}
