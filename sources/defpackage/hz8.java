package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ProfileActivity;
public final class hz8 extends xg9 {
    public final byte a;
    public final ProfileActivity b;

    public hz8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        View m;
        byte b = this.a;
        boolean z2 = true;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    bm.w1(profileActivity.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 1) {
                    bm.w1(profileActivity.getParentActivity().getCurrentFocus());
                }
                if (profileActivity.G0 && i != 2) {
                    profileActivity.G0 = false;
                }
                if (i == 0 && !profileActivity.G1 && (m = profileActivity.c.m(0)) != null) {
                    profileActivity.L3(m, 0.0f);
                }
                lva lvaVar = profileActivity.U0;
                if (lvaVar != null) {
                    if (i != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    profileActivity.z1 = z;
                    if (z || profileActivity.q2) {
                        z2 = false;
                    }
                    lvaVar.setEnabled(z2);
                }
                zy8 zy8Var = profileActivity.O;
                boolean z3 = profileActivity.a.J1;
                zy8Var.getClass();
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                ProfileActivity profileActivity = this.b;
                xm5 xm5Var = profileActivity.X;
                boolean z = true;
                if (xm5Var != null) {
                    xm5Var.f(true);
                }
                profileActivity.M1();
                if (profileActivity.C1 != null && !profileActivity.D1 && profileActivity.c.M0() > profileActivity.y4 - 8) {
                    profileActivity.i2(false);
                }
                zy8 zy8Var = profileActivity.O;
                if (zy8Var.getY() > 0.0f) {
                    z = false;
                }
                zy8Var.setPinnedToTop(z);
                profileActivity.U3();
                return;
            default:
                return;
        }
    }
}
