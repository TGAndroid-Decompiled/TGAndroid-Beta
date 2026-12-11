package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class my8 implements um0 {
    public final ProfileActivity a;

    public my8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final float B0() {
        return a().B0();
    }

    @Override
    public final int F0() {
        int F0 = a().F0();
        RectF rectF = ProfileActivity.s7;
        return vo2.f(this.a.g2(), F0, 352321535);
    }

    @Override
    public final int F1() {
        int F1 = a().F1();
        RectF rectF = ProfileActivity.s7;
        return jwb.r1(1.0f - this.a.g2(), F1);
    }

    @Override
    public final float H0() {
        return -1.0f;
    }

    @Override
    public final float J0() {
        return -1.0f;
    }

    @Override
    public final int U() {
        int U = a().U();
        RectF rectF = ProfileActivity.s7;
        return vo2.f(this.a.g2(), U, 553648127);
    }

    @Override
    public final float W() {
        return ((xm0) a()).h;
    }

    public final um0 a() {
        ProfileActivity profileActivity = this.a;
        xm0 xm0Var = profileActivity.d6;
        if (xm0Var == null) {
            xm0 l = o2e.l(profileActivity.A0);
            profileActivity.d6 = l;
            return l;
        }
        return xm0Var;
    }

    @Override
    public final int b2() {
        xm0 xm0Var = (xm0) a();
        int a = xm0Var.a(xm0Var.e);
        RectF rectF = ProfileActivity.s7;
        return jwb.r1(1.0f - this.a.g2(), a);
    }

    @Override
    public final float e0() {
        ((xm0) a()).getClass();
        return 0.0f;
    }

    @Override
    public final float i1() {
        return a().i1();
    }

    @Override
    public final float l0() {
        return ((xm0) a()).f;
    }

    @Override
    public final float r1() {
        return 0.0f;
    }

    @Override
    public final int s1() {
        return 0;
    }

    @Override
    public final int t0() {
        return 0;
    }
}
