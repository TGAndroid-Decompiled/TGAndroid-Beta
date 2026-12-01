package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.TwoStepVerificationActivity;
public final class fcc extends tb9 {
    public final Context c;
    public final TwoStepVerificationActivity d;

    public fcc(TwoStepVerificationActivity twoStepVerificationActivity, Context context) {
        this.d = twoStepVerificationActivity;
        this.c = context;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        if (zc9Var.f == 0) {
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
    public final void t(zc9 zc9Var, int i) {
        int i2;
        int i3;
        int i4 = zc9Var.f;
        View view = zc9Var.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i4 != 0) {
            if (i4 == 1) {
                nqb nqbVar = (nqb) view;
                if (i == twoStepVerificationActivity.Q) {
                    nqbVar.setText(ue6.M0(2131745266, null));
                    return;
                } else if (i == twoStepVerificationActivity.T) {
                    nqbVar.setText(ue6.M0(2131751099, null));
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        vrb vrbVar = (vrb) view;
        int i5 = etb.G6;
        vrbVar.setTag(Integer.valueOf(i5));
        cub.X(vrbVar.getTextView(), i5, null);
        i2 = twoStepVerificationActivity.changePasswordRow;
        if (i == i2) {
            vrbVar.b(ue6.M0(2131752514, null), true);
        } else if (i != twoStepVerificationActivity.P) {
            i3 = twoStepVerificationActivity.turnPasswordOffRow;
            if (i == i3) {
                vrbVar.b(ue6.M0(2131743587, null), true);
            } else if (i == twoStepVerificationActivity.S) {
                vrbVar.b(ue6.M0(2131752504, null), false);
            } else if (i == twoStepVerificationActivity.R) {
                vrbVar.b(ue6.M0(2131745233, null), false);
            }
        } else {
            vrbVar.b(ue6.M0(2131745267, null), true);
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        View vrbVar;
        Context context = this.c;
        if (i != 0) {
            vrbVar = new nqb(context);
        } else {
            vrbVar = new vrb(context);
            cub.h(etb.d6, null, vrbVar);
        }
        return new zc9(vrbVar);
    }
}
