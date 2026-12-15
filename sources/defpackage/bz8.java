package defpackage;

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class bz8 extends ob6 {
    public final ProfileActivity I;

    public bz8(ProfileActivity profileActivity) {
        this.I = profileActivity;
    }

    @Override
    public final int n0(int i, yj2 yj2Var, ch9 ch9Var) {
        ProfileActivity profileActivity = this.I;
        View m = profileActivity.c.m(0);
        if (m != null && !profileActivity.G0) {
            int top = m.getTop() - profileActivity.o2();
            boolean z = true;
            if (!profileActivity.p2) {
                if (top > i) {
                    if (!profileActivity.o0.Y0.isEmpty() && profileActivity.f0.getImageReceiver().E() && !bm.D1() && ((!profileActivity.o2 && !bm.R1()) || profileActivity.J0)) {
                        if (profileActivity.K2 != null) {
                            z = false;
                        }
                        profileActivity.p2 = z;
                    }
                    i = top;
                }
            } else if (i >= top) {
                profileActivity.p2 = false;
                i = top;
            } else if (profileActivity.a.getScrollState() == 1 && !profileActivity.q2) {
                i /= 2;
            }
        }
        if (profileActivity.O1 && !profileActivity.a.Q0) {
            return 0;
        }
        return super.n0(i, yj2Var, ch9Var);
    }

    @Override
    public final boolean x0() {
        if (this.I.r0 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void y0(ch9 ch9Var, int[] iArr) {
        super.y0(ch9Var, iArr);
        int i = iArr[0];
        RectF rectF = ProfileActivity.s7;
        iArr[0] = Math.max(i, this.I.m2());
    }
}
