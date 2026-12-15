package defpackage;

import android.view.TextureView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class rz8 implements xm8, jm0 {
    public final ProfileActivity a;

    public rz8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final int A0() {
        eva evaVar;
        eva evaVar2;
        jm0 a = a();
        if (a != null) {
            ProfileActivity profileActivity = this.a;
            evaVar = ((e) profileActivity).simpleActionBar;
            if (evaVar != null) {
                evaVar2 = ((e) profileActivity).simpleActionBar;
                if (evaVar2.A0) {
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
        return gyb.u0(gyb.A8, this.a.A0);
    }

    @Override
    public final int M() {
        eva evaVar;
        eva evaVar2;
        jm0 a = a();
        if (a != null) {
            ProfileActivity profileActivity = this.a;
            evaVar = ((e) profileActivity).simpleActionBar;
            if (evaVar != null) {
                evaVar2 = ((e) profileActivity).simpleActionBar;
                if (evaVar2.A0) {
                    return a.M();
                }
                return 0;
            }
            return 0;
        }
        return 0;
    }

    public final jm0 a() {
        eva evaVar;
        eva evaVar2;
        ProfileActivity profileActivity = this.a;
        evaVar = ((e) profileActivity).simpleActionBar;
        if (evaVar != null) {
            evaVar2 = ((e) profileActivity).simpleActionBar;
            return evaVar2.getMenuGlassColorProvider();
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
    public final void h(db7 db7Var) {
        ProfileActivity profileActivity = this.a;
        profileActivity.a.O0(true);
        zy8 zy8Var = profileActivity.O;
        if (zy8Var != null && zy8Var.getCurrentListView() != null) {
            profileActivity.O.getCurrentListView().O0(true);
        }
        profileActivity.d1.setBackgroundColor(hp2.f(0.1f, profileActivity.f2(profileActivity.Z4.f), gyb.u0(gyb.U6, profileActivity.A0)));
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
    public final void w0(db7 db7Var) {
        e29 e29Var = this.a.n0;
        if (e29Var != null && e29Var.a) {
            e29Var.L.e(true, 0.0f);
            e29Var.invalidate();
        }
    }
}
