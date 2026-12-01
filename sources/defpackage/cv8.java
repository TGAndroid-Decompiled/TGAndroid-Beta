package defpackage;

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class cv8 extends jl {
    public final ProfileActivity V0;

    public cv8(ProfileActivity profileActivity, Context context) {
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
        int f = yn2.f(profileActivity.G5, i, ctb.v0(ctb.y6, profileActivity.A0));
        super.setTextColor(f);
        yw8 yw8Var = profileActivity.F6;
        if (yw8Var != null && yw8Var.c != (p1 = ctb.p1(1.4f, ctb.a(-0.02f, 0.15f, f)))) {
            yw8Var.c = p1;
            yw8Var.invalidateSelf();
        }
    }

    @Override
    public final void setTranslationX(float f) {
        super.setTranslationX(f);
        RectF rectF = ProfileActivity.Z6;
        ProfileActivity profileActivity = this.V0;
        profileActivity.k2();
        i0b i0bVar = profileActivity.T;
        if (i0bVar != null) {
            i0bVar.setTranslationX(f - profileActivity.k2());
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
        i0b i0bVar = profileActivity.T;
        if (i0bVar != null) {
            i0bVar.setTranslationY(f - gl.M(5.0f));
        }
    }
}
