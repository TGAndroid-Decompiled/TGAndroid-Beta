package defpackage;

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class dv8 extends jl {
    public final ProfileActivity V0;

    public dv8(ProfileActivity profileActivity, Context context) {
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
        int f = yn2.f(profileActivity.G5, i, etb.v0(etb.y6, profileActivity.A0));
        super.setTextColor(f);
        zw8 zw8Var = profileActivity.F6;
        if (zw8Var != null && zw8Var.c != (p1 = etb.p1(1.4f, etb.a(-0.02f, 0.15f, f)))) {
            zw8Var.c = p1;
            zw8Var.invalidateSelf();
        }
    }

    @Override
    public final void setTranslationX(float f) {
        super.setTranslationX(f);
        RectF rectF = ProfileActivity.Z6;
        ProfileActivity profileActivity = this.V0;
        profileActivity.l2();
        j0b j0bVar = profileActivity.T;
        if (j0bVar != null) {
            j0bVar.setTranslationX(f - profileActivity.l2());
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
        j0b j0bVar = profileActivity.T;
        if (j0bVar != null) {
            j0bVar.setTranslationY(f - gl.M(5.0f));
        }
    }
}
