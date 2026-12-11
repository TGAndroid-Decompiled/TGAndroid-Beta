package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ProfileActivity;
public final class ay8 extends pf9 {
    public final byte a;
    public final ProfileActivity b;

    public ay8(ProfileActivity profileActivity, byte b) {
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
                    am.w1(profileActivity.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 1) {
                    am.w1(profileActivity.getParentActivity().getCurrentFocus());
                }
                if (profileActivity.G0 && i != 2) {
                    profileActivity.G0 = false;
                }
                if (i == 0 && !profileActivity.G1 && (m = profileActivity.c.m(0)) != null) {
                    profileActivity.L3(m, 0.0f);
                }
                xta xtaVar = profileActivity.U0;
                if (xtaVar != null) {
                    if (i != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    profileActivity.z1 = z;
                    if (z || profileActivity.q2) {
                        z2 = false;
                    }
                    xtaVar.setEnabled(z2);
                }
                sx8 sx8Var = profileActivity.O;
                boolean z3 = profileActivity.a.J1;
                sx8Var.getClass();
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                ProfileActivity profileActivity = this.b;
                xl5 xl5Var = profileActivity.X;
                boolean z = true;
                if (xl5Var != null) {
                    xl5Var.f(true);
                }
                profileActivity.M1();
                if (profileActivity.C1 != null && !profileActivity.D1 && profileActivity.c.M0() > profileActivity.y4 - 8) {
                    profileActivity.i2(false);
                }
                sx8 sx8Var = profileActivity.O;
                if (sx8Var.getY() > 0.0f) {
                    z = false;
                }
                sx8Var.setPinnedToTop(z);
                profileActivity.U3();
                return;
            default:
                return;
        }
    }
}
