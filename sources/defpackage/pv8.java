package defpackage;

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class pv8 extends sm {
    public final ProfileActivity Z0;

    public pv8(ProfileActivity profileActivity, Context context) {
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
        int f = en2.f(profileActivity.R5, i, ave.u0(ave.s6, profileActivity.D0));
        super.setTextColor(f);
        hx8 hx8Var = profileActivity.U6;
        if (hx8Var != null && hx8Var.c != (q1 = ave.q1(1.4f, ave.a(-0.02f, 0.15f, f)))) {
            hx8Var.c = q1;
            hx8Var.invalidateSelf();
        }
    }

    @Override
    public final void setTranslationX(float f) {
        super.setTranslationX(f);
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.Z0;
        profileActivity.B2();
        lya lyaVar = profileActivity.W;
        if (lyaVar != null) {
            lyaVar.setTranslationX(f - profileActivity.B2());
        }
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.Z0;
        if (profileActivity.W != null) {
            pm.M(3.0f);
            profileActivity.W.getVisibilityFactor();
        }
        lya lyaVar = profileActivity.W;
        if (lyaVar != null) {
            lyaVar.setTranslationY(f - pm.M(7.0f));
        }
    }
}
