package defpackage;

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class s79 extends fn {
    public final ProfileActivity Z0;

    public s79(ProfileActivity profileActivity, Context context) {
        super(context);
        this.Z0 = profileActivity;
    }

    @Override
    public final void setAlpha(float f) {
        super.setAlpha(f);
        RectF rectF = ProfileActivity.o7;
        this.Z0.V1();
    }

    @Override
    public final void setTextColor(int i) {
        int q1;
        ProfileActivity profileActivity = this.Z0;
        profileActivity.V5 = i;
        int f = or2.f(profileActivity.R5, i, l8c.u0(l8c.s6, profileActivity.D0));
        super.setTextColor(f);
        r99 r99Var = profileActivity.U6;
        if (r99Var != null && r99Var.c != (q1 = l8c.q1(1.4f, l8c.a(-0.02f, 0.15f, f)))) {
            r99Var.c = q1;
            r99Var.invalidateSelf();
        }
    }

    @Override
    public final void setTranslationX(float f) {
        super.setTranslationX(f);
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.Z0;
        profileActivity.B2();
        yeb yebVar = profileActivity.W;
        if (yebVar != null) {
            yebVar.setTranslationX(f - profileActivity.B2());
        }
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.Z0;
        if (profileActivity.W != null) {
            cn.M(3.0f);
            profileActivity.W.getVisibilityFactor();
        }
        yeb yebVar = profileActivity.W;
        if (yebVar != null) {
            yebVar.setTranslationY(f - cn.M(7.0f));
        }
    }
}
