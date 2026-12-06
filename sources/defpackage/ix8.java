package defpackage;

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class ix8 extends xl {
    public final ProfileActivity W0;

    public ix8(ProfileActivity profileActivity, Context context) {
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
            i = qo2.f(f2, i, i2);
        }
        int f = qo2.f(profileActivity.U5, i, profileActivity.i2(svb.y6));
        super.setTextColor(f);
        hz8 hz8Var = profileActivity.Y6;
        if (hz8Var != null && hz8Var.c != (r1 = svb.r1(1.4f, svb.a(-0.02f, 0.15f, f)))) {
            hz8Var.c = r1;
            hz8Var.invalidateSelf();
        }
    }

    @Override
    public final void setTranslationX(float f) {
        super.setTranslationX(f);
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.W0;
        profileActivity.u2();
        y2b y2bVar = profileActivity.T;
        if (y2bVar != null) {
            y2bVar.setTranslationX(f - profileActivity.u2());
        }
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.W0;
        if (profileActivity.T != null) {
            ul.M(3.0f);
            profileActivity.T.getVisibilityFactor();
        }
        y2b y2bVar = profileActivity.T;
        if (y2bVar != null) {
            y2bVar.setTranslationY(f - ul.M(7.0f));
        }
    }
}
