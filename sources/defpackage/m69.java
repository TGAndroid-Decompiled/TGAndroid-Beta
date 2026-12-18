package defpackage;

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class m69 implements kn0 {
    public final ProfileActivity a;

    public m69(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final float C0() {
        return a().C0();
    }

    @Override
    public final int C1() {
        int C1 = a().C1();
        RectF rectF = ProfileActivity.v7;
        return j6c.p1(1.0f - this.a.n2(), C1);
    }

    @Override
    public final int G0() {
        int G0 = a().G0();
        RectF rectF = ProfileActivity.v7;
        return lq2.f(this.a.n2(), G0, 352321535);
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
    public final int O() {
        int O = a().O();
        RectF rectF = ProfileActivity.v7;
        return lq2.f(this.a.n2(), O, 553648127);
    }

    public final kn0 a() {
        ProfileActivity profileActivity = this.a;
        nn0 nn0Var = profileActivity.g6;
        if (nn0Var == null) {
            nn0 l = pfe.l(profileActivity.D0);
            profileActivity.g6 = l;
            return l;
        }
        return nn0Var;
    }

    @Override
    public final float b0() {
        return ((nn0) a()).h;
    }

    @Override
    public final float d1() {
        return a().d1();
    }

    @Override
    public final int j() {
        nn0 nn0Var = (nn0) a();
        int a = nn0Var.a(nn0Var.e);
        RectF rectF = ProfileActivity.v7;
        return j6c.p1(1.0f - this.a.n2(), a);
    }

    @Override
    public final float n0() {
        ((nn0) a()).getClass();
        return 0.0f;
    }

    @Override
    public final float n1() {
        return 0.0f;
    }

    @Override
    public final int o1() {
        return 0;
    }

    @Override
    public final float s0() {
        return ((nn0) a()).f;
    }

    @Override
    public final int z0() {
        return 0;
    }
}
