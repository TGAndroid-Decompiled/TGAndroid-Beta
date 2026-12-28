package defpackage;

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class sy8 extends tb6 {
    public final ProfileActivity I;

    public sy8(ProfileActivity profileActivity) {
        this.I = profileActivity;
    }

    @Override
    public final int n0(int i, ij2 ij2Var, hg9 hg9Var) {
        ProfileActivity profileActivity = this.I;
        View m = profileActivity.c.m(0);
        if (m != null && !profileActivity.J0) {
            int top = m.getTop() - profileActivity.r2();
            boolean z = true;
            if (!profileActivity.s2) {
                if (top > i) {
                    if (!profileActivity.r0.b1.isEmpty() && profileActivity.i0.getImageReceiver().D() && !nm.E1() && ((!profileActivity.r2 && !nm.S1()) || profileActivity.M0)) {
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
        return super.n0(i, ij2Var, hg9Var);
    }

    @Override
    public final boolean x0() {
        if (this.I.u0 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void y0(hg9 hg9Var, int[] iArr) {
        super.y0(hg9Var, iArr);
        int i = iArr[0];
        RectF rectF = ProfileActivity.o7;
        iArr[0] = Math.max(i, this.I.q2());
    }
}
