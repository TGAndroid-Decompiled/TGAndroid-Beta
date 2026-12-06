package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class px8 implements om0 {
    public final ProfileActivity a;

    public px8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final int D0() {
        int D0 = a().D0();
        RectF rectF = ProfileActivity.s7;
        return qo2.f(this.a.f2(), D0, 352321535);
    }

    @Override
    public final int D1() {
        int D1 = a().D1();
        RectF rectF = ProfileActivity.s7;
        return svb.r1(1.0f - this.a.f2(), D1);
    }

    @Override
    public final float E0() {
        return -1.0f;
    }

    @Override
    public final float G0() {
        return -1.0f;
    }

    @Override
    public final int U() {
        int U = a().U();
        RectF rectF = ProfileActivity.s7;
        return qo2.f(this.a.f2(), U, 553648127);
    }

    @Override
    public final float W() {
        return ((rm0) a()).h;
    }

    public final om0 a() {
        ProfileActivity profileActivity = this.a;
        rm0 rm0Var = profileActivity.d6;
        if (rm0Var == null) {
            rm0 l = c2e.l(profileActivity.A0);
            profileActivity.d6 = l;
            return l;
        }
        return rm0Var;
    }

    @Override
    public final float a0() {
        ((rm0) a()).getClass();
        return 0.0f;
    }

    @Override
    public final int a2() {
        rm0 rm0Var = (rm0) a();
        int a = rm0Var.a(rm0Var.e);
        RectF rectF = ProfileActivity.s7;
        return svb.r1(1.0f - this.a.f2(), a);
    }

    @Override
    public final float h1() {
        return a().h1();
    }

    @Override
    public final float l0() {
        return ((rm0) a()).f;
    }

    @Override
    public final float q1() {
        return 0.0f;
    }

    @Override
    public final int r1() {
        return 0;
    }

    @Override
    public final int s0() {
        return 0;
    }

    @Override
    public final float u0() {
        return a().u0();
    }
}
