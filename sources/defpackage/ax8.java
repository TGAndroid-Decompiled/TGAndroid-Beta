package defpackage;

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class ax8 extends sl {
    public final ProfileActivity W0;

    public ax8(ProfileActivity profileActivity, Context context) {
        super(context);
        this.W0 = profileActivity;
    }

    @Override
    public final void setAlpha(float f) {
        super.setAlpha(f);
        RectF rectF = ProfileActivity.a7;
        this.W0.I1();
    }

    @Override
    public final void setTextColor(int i) {
        int p1;
        ProfileActivity profileActivity = this.W0;
        profileActivity.K5 = i;
        int f = mo2.f(profileActivity.G5, i, lvb.v0(lvb.y6, profileActivity.A0));
        super.setTextColor(f);
        yy8 yy8Var = profileActivity.G6;
        if (yy8Var != null && yy8Var.c != (p1 = lvb.p1(1.4f, lvb.a(-0.02f, 0.15f, f)))) {
            yy8Var.c = p1;
            yy8Var.invalidateSelf();
        }
    }

    @Override
    public final void setTranslationX(float f) {
        super.setTranslationX(f);
        RectF rectF = ProfileActivity.a7;
        ProfileActivity profileActivity = this.W0;
        profileActivity.l2();
        p2b p2bVar = profileActivity.T;
        if (p2bVar != null) {
            p2bVar.setTranslationX(f - profileActivity.l2());
        }
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        RectF rectF = ProfileActivity.a7;
        ProfileActivity profileActivity = this.W0;
        if (profileActivity.T != null) {
            pl.M(3.0f);
            profileActivity.T.getVisibilityFactor();
        }
        p2b p2bVar = profileActivity.T;
        if (p2bVar != null) {
            p2bVar.setTranslationY(f - pl.M(5.0f));
        }
    }
}
