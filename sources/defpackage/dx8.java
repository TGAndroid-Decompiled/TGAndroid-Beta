package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ProfileActivity;
public final class dx8 extends ue9 {
    public final byte a;
    public final ProfileActivity b;

    public dx8(ProfileActivity profileActivity, byte b) {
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
                    ul.v1(profileActivity.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 1) {
                    ul.v1(profileActivity.getParentActivity().getCurrentFocus());
                }
                if (profileActivity.G0 && i != 2) {
                    profileActivity.G0 = false;
                }
                if (i == 0 && !profileActivity.G1 && (m = profileActivity.c.m(0)) != null) {
                    profileActivity.K3(m, 0.0f);
                }
                hta htaVar = profileActivity.U0;
                if (htaVar != null) {
                    if (i != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    profileActivity.z1 = z;
                    if (z || profileActivity.q2) {
                        z2 = false;
                    }
                    htaVar.setEnabled(z2);
                }
                vw8 vw8Var = profileActivity.O;
                boolean z3 = profileActivity.a.J1;
                vw8Var.getClass();
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                ProfileActivity profileActivity = this.b;
                uk5 uk5Var = profileActivity.X;
                boolean z = true;
                if (uk5Var != null) {
                    uk5Var.f(true);
                }
                profileActivity.L1();
                if (profileActivity.C1 != null && !profileActivity.D1 && profileActivity.c.M0() > profileActivity.y4 - 8) {
                    profileActivity.h2(false);
                }
                vw8 vw8Var = profileActivity.O;
                if (vw8Var.getY() > 0.0f) {
                    z = false;
                }
                vw8Var.setPinnedToTop(z);
                profileActivity.T3();
                return;
            default:
                return;
        }
    }
}
