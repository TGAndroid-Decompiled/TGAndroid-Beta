package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.TwoStepVerificationActivity;
public final class qfc extends gf9 {
    public final Context c;
    public final TwoStepVerificationActivity d;

    public qfc(TwoStepVerificationActivity twoStepVerificationActivity, Context context) {
        this.d = twoStepVerificationActivity;
        this.c = context;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        if (ig9Var.f == 0) {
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
    public final void t(ig9 ig9Var, int i) {
        int i2;
        int i3;
        int i4 = ig9Var.f;
        View view = ig9Var.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        if (i4 != 0) {
            if (i4 == 1) {
                wtb wtbVar = (wtb) view;
                if (i == twoStepVerificationActivity.Q) {
                    wtbVar.setText(kh6.M0(2131745212, null));
                    return;
                } else if (i == twoStepVerificationActivity.T) {
                    wtbVar.setText(kh6.M0(2131751100, null));
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        evb evbVar = (evb) view;
        int i5 = nwb.G6;
        evbVar.setTag(Integer.valueOf(i5));
        lxb.X(evbVar.getTextView(), i5, null);
        i2 = twoStepVerificationActivity.changePasswordRow;
        if (i == i2) {
            evbVar.b(kh6.M0(2131752515, null), true);
        } else if (i != twoStepVerificationActivity.P) {
            i3 = twoStepVerificationActivity.turnPasswordOffRow;
            if (i == i3) {
                evbVar.b(kh6.M0(2131743530, null), true);
            } else if (i == twoStepVerificationActivity.S) {
                evbVar.b(kh6.M0(2131752505, null), false);
            } else if (i == twoStepVerificationActivity.R) {
                evbVar.b(kh6.M0(2131745179, null), false);
            }
        } else {
            evbVar.b(kh6.M0(2131745213, null), true);
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        View evbVar;
        Context context = this.c;
        if (i != 0) {
            evbVar = new wtb(context);
        } else {
            evbVar = new evb(context);
            lxb.h(nwb.d6, null, evbVar);
        }
        return new ig9(evbVar);
    }
}
