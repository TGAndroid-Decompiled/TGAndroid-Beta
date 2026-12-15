package defpackage;

import android.view.TextureView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class kz8 implements rm8, jm0 {
    public final ProfileActivity a;

    public kz8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final int A0() {
        yua yuaVar;
        yua yuaVar2;
        jm0 a = a();
        if (a != null) {
            ProfileActivity profileActivity = this.a;
            yuaVar = ((e) profileActivity).simpleActionBar;
            if (yuaVar != null) {
                yuaVar2 = ((e) profileActivity).simpleActionBar;
                if (yuaVar2.A0) {
                    return a.A0();
                }
                return 0;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final float J0() {
        jm0 a = a();
        if (a != null) {
            return a.J0();
        }
        return -1.0f;
    }

    @Override
    public final float K0() {
        jm0 a = a();
        if (a != null) {
            return a.K0();
        }
        return -1.0f;
    }

    @Override
    public final int K1() {
        jm0 a = a();
        if (a != null) {
            return a.K1();
        }
        return vxb.u0(vxb.A8, this.a.A0);
    }

    @Override
    public final int M() {
        yua yuaVar;
        yua yuaVar2;
        jm0 a = a();
        if (a != null) {
            ProfileActivity profileActivity = this.a;
            yuaVar = ((e) profileActivity).simpleActionBar;
            if (yuaVar != null) {
                yuaVar2 = ((e) profileActivity).simpleActionBar;
                if (yuaVar2.A0) {
                    return a.M();
                }
                return 0;
            }
            return 0;
        }
        return 0;
    }

    public final jm0 a() {
        yua yuaVar;
        yua yuaVar2;
        ProfileActivity profileActivity = this.a;
        yuaVar = ((e) profileActivity).simpleActionBar;
        if (yuaVar != null) {
            yuaVar2 = ((e) profileActivity).simpleActionBar;
            return yuaVar2.getMenuGlassColorProvider();
        }
        return null;
    }

    @Override
    public final float c1() {
        jm0 a = a();
        if (a != null) {
            return a.c1();
        }
        return 0.0f;
    }

    @Override
    public final int g1() {
        jm0 a = a();
        if (a != null) {
            return a.g1();
        }
        return 0;
    }

    @Override
    public final void h(xa7 xa7Var) {
        ProfileActivity profileActivity = this.a;
        profileActivity.a.O0(true);
        sy8 sy8Var = profileActivity.O;
        if (sy8Var != null && sy8Var.getCurrentListView() != null) {
            profileActivity.O.getCurrentListView().O0(true);
        }
        profileActivity.d1.setBackgroundColor(hp2.f(0.1f, profileActivity.f2(profileActivity.Z4.f), vxb.u0(vxb.U6, profileActivity.A0)));
    }

    @Override
    public final int h1() {
        jm0 a = a();
        if (a != null) {
            return a.h1();
        }
        return 0;
    }

    @Override
    public final int j0() {
        jm0 a = a();
        if (a != null) {
            return a.j0();
        }
        return 0;
    }

    @Override
    public final TextureView m0() {
        return null;
    }

    @Override
    public final void w0(xa7 xa7Var) {
        y19 y19Var = this.a.n0;
        if (y19Var != null && y19Var.a) {
            y19Var.L.e(true, 0.0f);
            y19Var.invalidate();
        }
    }
}
