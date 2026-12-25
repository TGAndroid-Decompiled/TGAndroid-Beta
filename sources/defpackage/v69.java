package defpackage;

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class v69 extends fn {
    public final ProfileActivity Z0;

    public v69(ProfileActivity profileActivity, Context context) {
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
        int f = mr2.f(profileActivity.R5, i, d7c.u0(d7c.s6, profileActivity.D0));
        super.setTextColor(f);
        s89 s89Var = profileActivity.U6;
        if (s89Var != null && s89Var.c != (q1 = d7c.q1(1.4f, d7c.a(-0.02f, 0.15f, f)))) {
            s89Var.c = q1;
            s89Var.invalidateSelf();
        }
    }

    @Override
    public final void setTranslationX(float f) {
        super.setTranslationX(f);
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.Z0;
        profileActivity.B2();
        zdb zdbVar = profileActivity.W;
        if (zdbVar != null) {
            zdbVar.setTranslationX(f - profileActivity.B2());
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
        zdb zdbVar = profileActivity.W;
        if (zdbVar != null) {
            zdbVar.setTranslationY(f - cn.M(7.0f));
        }
    }
}
