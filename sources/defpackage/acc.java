package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.TwoStepVerificationActivity;
public final class acc extends pb9 {
    public final Context c;
    public final TwoStepVerificationActivity d;

    public acc(TwoStepVerificationActivity twoStepVerificationActivity, Context context) {
        this.d = twoStepVerificationActivity;
        this.c = context;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        if (vc9Var.f == 0) {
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
    public final void t(vc9 vc9Var, int i) {
        int i2;
        int i3;
        int i4 = vc9Var.f;
        View view = vc9Var.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i4 != 0) {
            if (i4 == 1) {
                iqb iqbVar = (iqb) view;
                if (i == twoStepVerificationActivity.Q) {
                    iqbVar.setText(ue6.M0(2131745268, null));
                    return;
                } else if (i == twoStepVerificationActivity.T) {
                    iqbVar.setText(ue6.M0(2131751099, null));
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        qrb qrbVar = (qrb) view;
        int i5 = zsb.G6;
        qrbVar.setTag(Integer.valueOf(i5));
        xtb.X(qrbVar.getTextView(), i5, null);
        i2 = twoStepVerificationActivity.changePasswordRow;
        if (i == i2) {
            qrbVar.b(ue6.M0(2131752514, null), true);
        } else if (i != twoStepVerificationActivity.P) {
            i3 = twoStepVerificationActivity.turnPasswordOffRow;
            if (i == i3) {
                qrbVar.b(ue6.M0(2131743589, null), true);
            } else if (i == twoStepVerificationActivity.S) {
                qrbVar.b(ue6.M0(2131752504, null), false);
            } else if (i == twoStepVerificationActivity.R) {
                qrbVar.b(ue6.M0(2131745235, null), false);
            }
        } else {
            qrbVar.b(ue6.M0(2131745269, null), true);
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        View qrbVar;
        Context context = this.c;
        if (i != 0) {
            qrbVar = new iqb(context);
        } else {
            qrbVar = new qrb(context);
            xtb.h(zsb.d6, null, qrbVar);
        }
        return new vc9(qrbVar);
    }
}
