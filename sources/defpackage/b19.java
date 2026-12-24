package defpackage;

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class b19 extends em {
    public final ProfileActivity W0;

    public b19(ProfileActivity profileActivity, Context context) {
        super(context);
        this.W0 = profileActivity;
    }

    @Override
    public final void setAlpha(float f) {
        super.setAlpha(f);
        RectF rectF = ProfileActivity.g7;
        this.W0.N1();
    }

    @Override
    public final void setTextColor(int i) {
        int p1;
        ProfileActivity profileActivity = this.W0;
        profileActivity.N5 = i;
        int f = fp2.f(profileActivity.J5, i, p0c.u0(p0c.s6, profileActivity.A0));
        super.setTextColor(f);
        z29 z29Var = profileActivity.M6;
        if (z29Var != null && z29Var.c != (p1 = p0c.p1(1.4f, p0c.a(-0.02f, 0.15f, f)))) {
            z29Var.c = p1;
            z29Var.invalidateSelf();
        }
    }

    @Override
    public final void setTranslationX(float f) {
        super.setTranslationX(f);
        RectF rectF = ProfileActivity.g7;
        ProfileActivity profileActivity = this.W0;
        profileActivity.t2();
        a7b a7bVar = profileActivity.T;
        if (a7bVar != null) {
            a7bVar.setTranslationX(f - profileActivity.t2());
        }
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        RectF rectF = ProfileActivity.g7;
        ProfileActivity profileActivity = this.W0;
        if (profileActivity.T != null) {
            bm.M(3.0f);
            profileActivity.T.getVisibilityFactor();
        }
        a7b a7bVar = profileActivity.T;
        if (a7bVar != null) {
            a7bVar.setTranslationY(f - bm.M(7.0f));
        }
    }
}
