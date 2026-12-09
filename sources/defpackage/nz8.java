package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ProfileActivity;
public final class nz8 implements iwb {
    public final ProfileActivity a;

    public nz8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final boolean b() {
        iwb iwbVar = this.a.A0;
        if (iwbVar != null) {
            return iwbVar.b();
        }
        return nwb.I.o();
    }

    @Override
    public final void c(float f, float f2, int i, int i2) {
        iwb iwbVar = this.a.A0;
        if (iwbVar != null) {
            iwbVar.c(f, f2, i, i2);
        } else {
            nwb.q(f, f2, i, i2);
        }
    }

    @Override
    public final ColorFilter d() {
        iwb iwbVar = this.a.A0;
        if (iwbVar != null) {
            return iwbVar.d();
        }
        return nwb.v3;
    }

    @Override
    public final Paint e(String str) {
        ProfileActivity profileActivity = this.a;
        Paint paint = profileActivity.N5;
        if (profileActivity.K5 > 0.0f && "paintDivider".equals(str)) {
            paint.setColor(profileActivity.i2(nwb.d7));
            return paint;
        }
        iwb iwbVar = profileActivity.A0;
        if (iwbVar != null) {
            return iwbVar.e(str);
        }
        return nwb.U0(str);
    }

    @Override
    public final boolean f() {
        return bna.C0;
    }

    @Override
    public final int g(int i) {
        return j(i);
    }

    @Override
    public final Drawable getDrawable(String str) {
        iwb iwbVar = this.a.A0;
        if (iwbVar != null) {
            return iwbVar.getDrawable(str);
        }
        return null;
    }

    @Override
    public final boolean h() {
        iwb iwbVar = this.a.A0;
        if (iwbVar != null && iwbVar.h()) {
            return true;
        }
        return false;
    }

    @Override
    public final iwb i() {
        return this.a.A0;
    }

    @Override
    public final int j(int i) {
        RectF rectF = ProfileActivity.s7;
        return this.a.i2(i);
    }

    @Override
    public final int l(int i) {
        return j(i);
    }

    @Override
    public final void k(int i, int i2) {
    }
}
