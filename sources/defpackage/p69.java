package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ProfileActivity;
public final class p69 extends lo9 {
    public final byte a;
    public final ProfileActivity b;

    public p69(ProfileActivity profileActivity, byte b) {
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
                    cn.x1(profileActivity.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 1) {
                    cn.x1(profileActivity.getParentActivity().getCurrentFocus());
                }
                if (profileActivity.J0 && i != 2) {
                    profileActivity.J0 = false;
                }
                if (i == 0 && !profileActivity.J1 && (m = profileActivity.c.m(0)) != null) {
                    profileActivity.X3(m, 0.0f);
                }
                c4b c4bVar = profileActivity.X0;
                if (c4bVar != null) {
                    if (i != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    profileActivity.C1 = z;
                    if (z || profileActivity.t2) {
                        z2 = false;
                    }
                    c4bVar.setEnabled(z2);
                }
                g69 g69Var = profileActivity.R;
                boolean z3 = profileActivity.a.M1;
                g69Var.getClass();
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                ProfileActivity profileActivity = this.b;
                ss5 ss5Var = profileActivity.a0;
                boolean z = true;
                if (ss5Var != null) {
                    ss5Var.f(true);
                }
                profileActivity.T1();
                if (profileActivity.F1 != null && !profileActivity.G1 && profileActivity.c.M0() > profileActivity.G4 - 8) {
                    profileActivity.n2(false);
                }
                g69 g69Var = profileActivity.R;
                if (g69Var.getY() > 0.0f) {
                    z = false;
                }
                g69Var.setPinnedToTop(z);
                profileActivity.g4();
                return;
            default:
                return;
        }
    }
}
