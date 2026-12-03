package defpackage;

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class sv8 extends rl {
    public final ProfileActivity V0;

    public sv8(ProfileActivity profileActivity, Context context) {
        super(context);
        this.V0 = profileActivity;
    }

    @Override
    public final void setAlpha(float f) {
        super.setAlpha(f);
        RectF rectF = ProfileActivity.Z6;
        this.V0.I1();
    }

    @Override
    public final void setTextColor(int i) {
        int p1;
        ProfileActivity profileActivity = this.V0;
        profileActivity.K5 = i;
        int f = lo2.f(profileActivity.G5, i, wtb.v0(wtb.y6, profileActivity.A0));
        super.setTextColor(f);
        px8 px8Var = profileActivity.F6;
        if (px8Var != null && px8Var.c != (p1 = wtb.p1(1.4f, wtb.a(-0.02f, 0.15f, f)))) {
            px8Var.c = p1;
            px8Var.invalidateSelf();
        }
    }

    @Override
    public final void setTranslationX(float f) {
        super.setTranslationX(f);
        RectF rectF = ProfileActivity.Z6;
        ProfileActivity profileActivity = this.V0;
        profileActivity.l2();
        b1b b1bVar = profileActivity.T;
        if (b1bVar != null) {
            b1bVar.setTranslationX(f - profileActivity.l2());
        }
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        RectF rectF = ProfileActivity.Z6;
        ProfileActivity profileActivity = this.V0;
        if (profileActivity.T != null) {
            ol.M(3.0f);
            profileActivity.T.getVisibilityFactor();
        }
        b1b b1bVar = profileActivity.T;
        if (b1bVar != null) {
            b1bVar.setTranslationY(f - ol.M(5.0f));
        }
    }
}
