package defpackage;

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class fy8 extends dm {
    public final ProfileActivity W0;

    public fy8(ProfileActivity profileActivity, Context context) {
        super(context);
        this.W0 = profileActivity;
    }

    @Override
    public final void setAlpha(float f) {
        super.setAlpha(f);
        RectF rectF = ProfileActivity.s7;
        this.W0.O1();
    }

    @Override
    public final void setTextColor(int i) {
        int r1;
        int i2;
        ProfileActivity profileActivity = this.W0;
        profileActivity.Y5 = i;
        float g2 = profileActivity.g2() * profileActivity.K5;
        if (g2 > 0.0f) {
            if (profileActivity.K0[0]) {
                i2 = -1;
            } else {
                i2 = -855638017;
            }
            i = vo2.f(g2, i, i2);
        }
        int f = vo2.f(profileActivity.U5, i, profileActivity.j2(jwb.y6));
        super.setTextColor(f);
        f09 f09Var = profileActivity.Y6;
        if (f09Var != null && f09Var.c != (r1 = jwb.r1(1.4f, jwb.a(-0.02f, 0.15f, f)))) {
            f09Var.c = r1;
            f09Var.invalidateSelf();
        }
    }

    @Override
    public final void setTranslationX(float f) {
        super.setTranslationX(f);
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.W0;
        profileActivity.v2();
        p3b p3bVar = profileActivity.T;
        if (p3bVar != null) {
            p3bVar.setTranslationX(f - profileActivity.v2());
        }
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.W0;
        if (profileActivity.T != null) {
            am.M(3.0f);
            profileActivity.T.getVisibilityFactor();
        }
        p3b p3bVar = profileActivity.T;
        if (p3bVar != null) {
            p3bVar.setTranslationY(f - am.M(7.0f));
        }
    }
}
