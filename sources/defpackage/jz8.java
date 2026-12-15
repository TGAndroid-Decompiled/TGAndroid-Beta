package defpackage;

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class jz8 extends em {
    public final ProfileActivity W0;

    public jz8(ProfileActivity profileActivity, Context context) {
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
        int p1;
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
            i = hp2.f(g2, i, i2);
        }
        int f = hp2.f(profileActivity.U5, i, profileActivity.j2(cyb.s6));
        super.setTextColor(f);
        k19 k19Var = profileActivity.Y6;
        if (k19Var != null && k19Var.c != (p1 = cyb.p1(1.4f, cyb.a(-0.02f, 0.15f, f)))) {
            k19Var.c = p1;
            k19Var.invalidateSelf();
        }
    }

    @Override
    public final void setTranslationX(float f) {
        super.setTranslationX(f);
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.W0;
        profileActivity.v2();
        e5b e5bVar = profileActivity.T;
        if (e5bVar != null) {
            e5bVar.setTranslationX(f - profileActivity.v2());
        }
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.W0;
        if (profileActivity.T != null) {
            bm.M(3.0f);
            profileActivity.T.getVisibilityFactor();
        }
        e5b e5bVar = profileActivity.T;
        if (e5bVar != null) {
            e5bVar.setTranslationY(f - bm.M(7.0f));
        }
    }
}
