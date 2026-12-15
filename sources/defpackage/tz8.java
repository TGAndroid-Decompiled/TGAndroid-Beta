package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class tz8 implements um0 {
    public final ProfileActivity a;

    public tz8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final int A0() {
        int A0 = a().A0();
        RectF rectF = ProfileActivity.s7;
        return hp2.f(this.a.g2(), A0, 352321535);
    }

    @Override
    public final float J0() {
        return -1.0f;
    }

    @Override
    public final float K0() {
        return -1.0f;
    }

    @Override
    public final int K1() {
        xm0 xm0Var = (xm0) a();
        int a = xm0Var.a(xm0Var.e);
        RectF rectF = ProfileActivity.s7;
        return gyb.p1(1.0f - this.a.g2(), a);
    }

    @Override
    public final int M() {
        int M = a().M();
        RectF rectF = ProfileActivity.s7;
        return hp2.f(this.a.g2(), M, 553648127);
    }

    @Override
    public final float O() {
        return ((xm0) a()).h;
    }

    @Override
    public final float T() {
        ((xm0) a()).getClass();
        return 0.0f;
    }

    @Override
    public final float W0() {
        return a().W0();
    }

    public final um0 a() {
        ProfileActivity profileActivity = this.a;
        xm0 xm0Var = profileActivity.d6;
        if (xm0Var == null) {
            xm0 l = u4e.l(profileActivity.A0);
            profileActivity.d6 = l;
            return l;
        }
        return xm0Var;
    }

    @Override
    public final float c1() {
        return 0.0f;
    }

    @Override
    public final int g1() {
        return 0;
    }

    @Override
    public final int h1() {
        int h1 = a().h1();
        RectF rectF = ProfileActivity.s7;
        return gyb.p1(1.0f - this.a.g2(), h1);
    }

    @Override
    public final float i0() {
        return ((xm0) a()).f;
    }

    @Override
    public final int j0() {
        return 0;
    }

    @Override
    public final float r0() {
        return a().r0();
    }
}
