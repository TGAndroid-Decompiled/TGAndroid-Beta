package defpackage;

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class ps8 extends jl {
    public final ProfileActivity V0;

    public ps8(ProfileActivity profileActivity, Context context) {
        super(context);
        this.V0 = profileActivity;
    }

    @Override
    public final void setAlpha(float f) {
        super.setAlpha(f);
        RectF rectF = ProfileActivity.Z6;
        this.V0.H1();
    }

    @Override
    public final void setTextColor(int i) {
        int p1;
        ProfileActivity profileActivity = this.V0;
        profileActivity.K5 = i;
        int f = en2.f(profileActivity.G5, i, pqb.v0(pqb.y6, profileActivity.A0));
        super.setTextColor(f);
        mu8 mu8Var = profileActivity.F6;
        if (mu8Var != null && mu8Var.c != (p1 = pqb.p1(1.4f, pqb.a(-0.02f, 0.15f, f)))) {
            mu8Var.c = p1;
            mu8Var.invalidateSelf();
        }
    }

    @Override
    public final void setTranslationX(float f) {
        super.setTranslationX(f);
        RectF rectF = ProfileActivity.Z6;
        ProfileActivity profileActivity = this.V0;
        profileActivity.k2();
        xxa xxaVar = profileActivity.T;
        if (xxaVar != null) {
            xxaVar.setTranslationX(f - profileActivity.k2());
        }
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        RectF rectF = ProfileActivity.Z6;
        ProfileActivity profileActivity = this.V0;
        if (profileActivity.T != null) {
            gl.M(3.0f);
            profileActivity.T.getVisibilityFactor();
        }
        xxa xxaVar = profileActivity.T;
        if (xxaVar != null) {
            xxaVar.setTranslationY(f - gl.M(5.0f));
        }
    }
}
