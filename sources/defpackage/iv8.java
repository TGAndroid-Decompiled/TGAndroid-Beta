package defpackage;

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class iv8 extends l86 {
    public final ProfileActivity I;

    public iv8(ProfileActivity profileActivity) {
        this.I = profileActivity;
    }

    @Override
    public final int n0(int i, xh2 xh2Var, oc9 oc9Var) {
        ProfileActivity profileActivity = this.I;
        View m = profileActivity.c.m(0);
        if (m != null && !profileActivity.J0) {
            int top = m.getTop() - profileActivity.r2();
            boolean z = true;
            if (!profileActivity.s2) {
                if (top > i) {
                    if (!profileActivity.r0.b1.isEmpty() && profileActivity.i0.getImageReceiver().D() && !pm.E1() && ((!profileActivity.r2 && !pm.S1()) || profileActivity.M0)) {
                        if (profileActivity.N2 != null) {
                            z = false;
                        }
                        profileActivity.s2 = z;
                    }
                    i = top;
                }
            } else if (i >= top) {
                profileActivity.s2 = false;
                i = top;
            } else if (profileActivity.a.getScrollState() == 1 && !profileActivity.t2) {
                i /= 2;
            }
        }
        if (profileActivity.R1 && !profileActivity.a.T0) {
            return 0;
        }
        return super.n0(i, xh2Var, oc9Var);
    }

    @Override
    public final boolean x0() {
        if (this.I.u0 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void y0(oc9 oc9Var, int[] iArr) {
        super.y0(oc9Var, iArr);
        int i = iArr[0];
        RectF rectF = ProfileActivity.o7;
        iArr[0] = Math.max(i, this.I.q2());
    }
}
