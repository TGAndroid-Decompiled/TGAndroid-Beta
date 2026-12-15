package defpackage;

import android.view.TextureView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class oz8 implements um8, jm0 {
    public final ProfileActivity a;

    public oz8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final int A0() {
        bva bvaVar;
        bva bvaVar2;
        jm0 a = a();
        if (a != null) {
            ProfileActivity profileActivity = this.a;
            bvaVar = ((e) profileActivity).simpleActionBar;
            if (bvaVar != null) {
                bvaVar2 = ((e) profileActivity).simpleActionBar;
                if (bvaVar2.A0) {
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
        return cyb.u0(cyb.A8, this.a.A0);
    }

    @Override
    public final int M() {
        bva bvaVar;
        bva bvaVar2;
        jm0 a = a();
        if (a != null) {
            ProfileActivity profileActivity = this.a;
            bvaVar = ((e) profileActivity).simpleActionBar;
            if (bvaVar != null) {
                bvaVar2 = ((e) profileActivity).simpleActionBar;
                if (bvaVar2.A0) {
                    return a.M();
                }
                return 0;
            }
            return 0;
        }
        return 0;
    }

    public final jm0 a() {
        bva bvaVar;
        bva bvaVar2;
        ProfileActivity profileActivity = this.a;
        bvaVar = ((e) profileActivity).simpleActionBar;
        if (bvaVar != null) {
            bvaVar2 = ((e) profileActivity).simpleActionBar;
            return bvaVar2.getMenuGlassColorProvider();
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
    public final void h(ab7 ab7Var) {
        ProfileActivity profileActivity = this.a;
        profileActivity.a.O0(true);
        wy8 wy8Var = profileActivity.O;
        if (wy8Var != null && wy8Var.getCurrentListView() != null) {
            profileActivity.O.getCurrentListView().O0(true);
        }
        profileActivity.d1.setBackgroundColor(hp2.f(0.1f, profileActivity.f2(profileActivity.Z4.f), cyb.u0(cyb.U6, profileActivity.A0)));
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
    public final void w0(ab7 ab7Var) {
        b29 b29Var = this.a.n0;
        if (b29Var != null && b29Var.a) {
            b29Var.L.e(true, 0.0f);
            b29Var.invalidate();
        }
    }
}
