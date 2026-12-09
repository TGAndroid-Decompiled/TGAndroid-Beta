package defpackage;

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class oy8 extends em {
    public final ProfileActivity W0;

    public oy8(ProfileActivity profileActivity, Context context) {
        super(context);
        this.W0 = profileActivity;
    }

    @Override
    public final void setAlpha(float f) {
        super.setAlpha(f);
        RectF rectF = ProfileActivity.s7;
        this.W0.N1();
    }

    @Override
    public final void setTextColor(int i) {
        int r1;
        int i2;
        ProfileActivity profileActivity = this.W0;
        profileActivity.Y5 = i;
        float f2 = profileActivity.f2() * profileActivity.K5;
        if (f2 > 0.0f) {
            if (profileActivity.K0[0]) {
                i2 = -1;
            } else {
                i2 = -855638017;
            }
            i = vo2.f(f2, i, i2);
        }
        int f = vo2.f(profileActivity.U5, i, profileActivity.i2(nwb.y6));
        super.setTextColor(f);
        p09 p09Var = profileActivity.Y6;
        if (p09Var != null && p09Var.c != (r1 = nwb.r1(1.4f, nwb.a(-0.02f, 0.15f, f)))) {
            p09Var.c = r1;
            p09Var.invalidateSelf();
        }
    }

    @Override
    public final void setTranslationX(float f) {
        super.setTranslationX(f);
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.W0;
        profileActivity.u2();
        t3b t3bVar = profileActivity.T;
        if (t3bVar != null) {
            t3bVar.setTranslationX(f - profileActivity.u2());
        }
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.W0;
        if (profileActivity.T != null) {
            bm.M(3.0f);
            profileActivity.T.getVisibilityFactor();
        }
        t3b t3bVar = profileActivity.T;
        if (t3bVar != null) {
            t3bVar.setTranslationY(f - bm.M(7.0f));
        }
    }
}
