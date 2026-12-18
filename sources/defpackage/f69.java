package defpackage;

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
public final class f69 extends fm {
    public final ProfileActivity Z0;

    public f69(ProfileActivity profileActivity, Context context) {
        super(context);
        this.Z0 = profileActivity;
    }

    @Override
    public final void setAlpha(float f) {
        super.setAlpha(f);
        RectF rectF = ProfileActivity.v7;
        this.Z0.V1();
    }

    @Override
    public final void setTextColor(int i) {
        int p1;
        int i2;
        ProfileActivity profileActivity = this.Z0;
        profileActivity.b6 = i;
        float n2 = profileActivity.n2() * profileActivity.N5;
        if (n2 > 0.0f) {
            if (profileActivity.N0[0]) {
                i2 = -1;
            } else {
                i2 = -855638017;
            }
            i = lq2.f(n2, i, i2);
        }
        int f = lq2.f(profileActivity.X5, i, profileActivity.q2(j6c.s6));
        super.setTextColor(f);
        f89 f89Var = profileActivity.b7;
        if (f89Var != null && f89Var.c != (p1 = j6c.p1(1.4f, j6c.a(-0.02f, 0.15f, f)))) {
            f89Var.c = p1;
            f89Var.invalidateSelf();
        }
    }

    @Override
    public final void setTranslationX(float f) {
        super.setTranslationX(f);
        RectF rectF = ProfileActivity.v7;
        ProfileActivity profileActivity = this.Z0;
        profileActivity.C2();
        bdb bdbVar = profileActivity.W;
        if (bdbVar != null) {
            bdbVar.setTranslationX(f - profileActivity.C2());
        }
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        RectF rectF = ProfileActivity.v7;
        ProfileActivity profileActivity = this.Z0;
        if (profileActivity.W != null) {
            cm.M(3.0f);
            profileActivity.W.getVisibilityFactor();
        }
        bdb bdbVar = profileActivity.W;
        if (bdbVar != null) {
            bdbVar.setTranslationY(f - cm.M(7.0f));
        }
    }
}
