package defpackage;

import android.view.TextureView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class pz8 implements vm8, jm0 {
    public final ProfileActivity a;

    public pz8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final int A0() {
        cva cvaVar;
        cva cvaVar2;
        jm0 a = a();
        if (a != null) {
            ProfileActivity profileActivity = this.a;
            cvaVar = ((e) profileActivity).simpleActionBar;
            if (cvaVar != null) {
                cvaVar2 = ((e) profileActivity).simpleActionBar;
                if (cvaVar2.A0) {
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
        return eyb.u0(eyb.A8, this.a.A0);
    }

    @Override
    public final int M() {
        cva cvaVar;
        cva cvaVar2;
        jm0 a = a();
        if (a != null) {
            ProfileActivity profileActivity = this.a;
            cvaVar = ((e) profileActivity).simpleActionBar;
            if (cvaVar != null) {
                cvaVar2 = ((e) profileActivity).simpleActionBar;
                if (cvaVar2.A0) {
                    return a.M();
                }
                return 0;
            }
            return 0;
        }
        return 0;
    }

    public final jm0 a() {
        cva cvaVar;
        cva cvaVar2;
        ProfileActivity profileActivity = this.a;
        cvaVar = ((e) profileActivity).simpleActionBar;
        if (cvaVar != null) {
            cvaVar2 = ((e) profileActivity).simpleActionBar;
            return cvaVar2.getMenuGlassColorProvider();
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
    public final void h(bb7 bb7Var) {
        ProfileActivity profileActivity = this.a;
        profileActivity.a.O0(true);
        xy8 xy8Var = profileActivity.O;
        if (xy8Var != null && xy8Var.getCurrentListView() != null) {
            profileActivity.O.getCurrentListView().O0(true);
        }
        profileActivity.d1.setBackgroundColor(hp2.f(0.1f, profileActivity.f2(profileActivity.Z4.f), eyb.u0(eyb.U6, profileActivity.A0)));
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
    public final void w0(bb7 bb7Var) {
        c29 c29Var = this.a.n0;
        if (c29Var != null && c29Var.a) {
            c29Var.L.e(true, 0.0f);
            c29Var.invalidate();
        }
    }
}
