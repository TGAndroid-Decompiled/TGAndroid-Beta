package defpackage;

import android.view.TextureView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class k69 implements nt8, zm0 {
    public final ProfileActivity a;

    public k69(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final int C1() {
        zm0 a = a();
        if (a != null) {
            return a.C1();
        }
        return 0;
    }

    @Override
    public final int G0() {
        z2b z2bVar;
        z2b z2bVar2;
        zm0 a = a();
        if (a != null) {
            ProfileActivity profileActivity = this.a;
            z2bVar = ((e) profileActivity).simpleActionBar;
            if (z2bVar != null) {
                z2bVar2 = ((e) profileActivity).simpleActionBar;
                if (z2bVar2.D0) {
                    return a.G0();
                }
                return 0;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final float J0() {
        zm0 a = a();
        if (a != null) {
            return a.J0();
        }
        return -1.0f;
    }

    @Override
    public final float K0() {
        zm0 a = a();
        if (a != null) {
            return a.K0();
        }
        return -1.0f;
    }

    @Override
    public final TextureView N() {
        return null;
    }

    @Override
    public final int O() {
        z2b z2bVar;
        z2b z2bVar2;
        zm0 a = a();
        if (a != null) {
            ProfileActivity profileActivity = this.a;
            z2bVar = ((e) profileActivity).simpleActionBar;
            if (z2bVar != null) {
                z2bVar2 = ((e) profileActivity).simpleActionBar;
                if (z2bVar2.D0) {
                    return a.O();
                }
                return 0;
            }
            return 0;
        }
        return 0;
    }

    public final zm0 a() {
        z2b z2bVar;
        z2b z2bVar2;
        ProfileActivity profileActivity = this.a;
        z2bVar = ((e) profileActivity).simpleActionBar;
        if (z2bVar != null) {
            z2bVar2 = ((e) profileActivity).simpleActionBar;
            return z2bVar2.getMenuGlassColorProvider();
        }
        return null;
    }

    @Override
    public final void i0(ug7 ug7Var) {
        w89 w89Var = this.a.q0;
        if (w89Var != null && w89Var.a) {
            w89Var.O.e(true, 0.0f);
            w89Var.invalidate();
        }
    }

    @Override
    public final int j() {
        zm0 a = a();
        if (a != null) {
            return a.j();
        }
        return j6c.u0(j6c.A8, this.a.D0);
    }

    @Override
    public final void l(ug7 ug7Var) {
        ProfileActivity profileActivity = this.a;
        profileActivity.a.O0(true);
        s59 s59Var = profileActivity.R;
        if (s59Var != null && s59Var.getCurrentListView() != null) {
            profileActivity.R.getCurrentListView().O0(true);
        }
        profileActivity.g1.setBackgroundColor(lq2.f(0.1f, profileActivity.m2(profileActivity.c5.f), j6c.u0(j6c.U6, profileActivity.D0)));
    }

    @Override
    public final float n1() {
        zm0 a = a();
        if (a != null) {
            return a.n1();
        }
        return 0.0f;
    }

    @Override
    public final int o1() {
        zm0 a = a();
        if (a != null) {
            return a.o1();
        }
        return 0;
    }

    @Override
    public final int z0() {
        zm0 a = a();
        if (a != null) {
            return a.z0();
        }
        return 0;
    }
}
