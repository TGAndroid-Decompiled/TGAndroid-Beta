package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ProfileActivity;
public final class n09 extends sh9 {
    public final byte a;
    public final ProfileActivity b;

    public n09(ProfileActivity profileActivity, byte b) {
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
                    nm.x1(profileActivity.getParentActivity().getCurrentFocus());
                    return;
                }
                return;
            default:
                if (i == 1) {
                    nm.x1(profileActivity.getParentActivity().getCurrentFocus());
                }
                if (profileActivity.J0 && i != 2) {
                    profileActivity.J0 = false;
                }
                if (i == 0 && !profileActivity.J1 && (m = profileActivity.c.m(0)) != null) {
                    profileActivity.X3(m, 0.0f);
                }
                nva nvaVar = profileActivity.X0;
                if (nvaVar != null) {
                    if (i != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    profileActivity.C1 = z;
                    if (z || profileActivity.t2) {
                        z2 = false;
                    }
                    nvaVar.setEnabled(z2);
                }
                e09 e09Var = profileActivity.R;
                boolean z3 = profileActivity.a.M1;
                e09Var.getClass();
                return;
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 1:
                ProfileActivity profileActivity = this.b;
                an5 an5Var = profileActivity.a0;
                boolean z = true;
                if (an5Var != null) {
                    an5Var.f(true);
                }
                profileActivity.T1();
                if (profileActivity.F1 != null && !profileActivity.G1 && profileActivity.c.M0() > profileActivity.G4 - 8) {
                    profileActivity.n2(false);
                }
                e09 e09Var = profileActivity.R;
                if (e09Var.getY() > 0.0f) {
                    z = false;
                }
                e09Var.setPinnedToTop(z);
                profileActivity.g4();
                return;
            default:
                return;
        }
    }
}
