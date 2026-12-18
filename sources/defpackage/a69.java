package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ProfileActivity;
public final class a69 extends sn9 {
    public final byte a;
    public final ProfileActivity b;

    public a69(ProfileActivity profileActivity, byte b) {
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
                    cm.w1(profileActivity.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 1) {
                    cm.w1(profileActivity.getParentActivity().getCurrentFocus());
                }
                if (profileActivity.J0 && i != 2) {
                    profileActivity.J0 = false;
                }
                if (i == 0 && !profileActivity.J1 && (m = profileActivity.c.m(0)) != null) {
                    profileActivity.S3(m, 0.0f);
                }
                g3b g3bVar = profileActivity.X0;
                if (g3bVar != null) {
                    if (i != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    profileActivity.C1 = z;
                    if (z || profileActivity.t2) {
                        z2 = false;
                    }
                    g3bVar.setEnabled(z2);
                }
                s59 s59Var = profileActivity.R;
                boolean z3 = profileActivity.a.M1;
                s59Var.getClass();
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                ProfileActivity profileActivity = this.b;
                pr5 pr5Var = profileActivity.a0;
                boolean z = true;
                if (pr5Var != null) {
                    pr5Var.f(true);
                }
                profileActivity.T1();
                if (profileActivity.F1 != null && !profileActivity.G1 && profileActivity.c.M0() > profileActivity.B4 - 8) {
                    profileActivity.p2(false);
                }
                s59 s59Var = profileActivity.R;
                if (s59Var.getY() > 0.0f) {
                    z = false;
                }
                s59Var.setPinnedToTop(z);
                profileActivity.b4();
                return;
            default:
                return;
        }
    }
}
