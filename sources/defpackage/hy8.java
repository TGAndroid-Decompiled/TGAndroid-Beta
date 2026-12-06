package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ProfileActivity;
public final class hy8 implements nvb {
    public final ProfileActivity a;

    public hy8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final boolean b() {
        nvb nvbVar = this.a.A0;
        if (nvbVar != null) {
            return nvbVar.b();
        }
        return svb.I.o();
    }

    @Override
    public final void c(float f, float f2, int i, int i2) {
        nvb nvbVar = this.a.A0;
        if (nvbVar != null) {
            nvbVar.c(f, f2, i, i2);
        } else {
            svb.q(f, f2, i, i2);
        }
    }

    @Override
    public final ColorFilter d() {
        nvb nvbVar = this.a.A0;
        if (nvbVar != null) {
            return nvbVar.d();
        }
        return svb.v3;
    }

    @Override
    public final Paint e(String str) {
        ProfileActivity profileActivity = this.a;
        Paint paint = profileActivity.N5;
        if (profileActivity.K5 > 0.0f && "paintDivider".equals(str)) {
            paint.setColor(profileActivity.i2(svb.d7));
            return paint;
        }
        nvb nvbVar = profileActivity.A0;
        if (nvbVar != null) {
            return nvbVar.e(str);
        }
        return svb.U0(str);
    }

    @Override
    public final boolean f() {
        return fma.C0;
    }

    @Override
    public final int g(int i) {
        return j(i);
    }

    @Override
    public final Drawable getDrawable(String str) {
        nvb nvbVar = this.a.A0;
        if (nvbVar != null) {
            return nvbVar.getDrawable(str);
        }
        return null;
    }

    @Override
    public final boolean h() {
        nvb nvbVar = this.a.A0;
        if (nvbVar != null && nvbVar.h()) {
            return true;
        }
        return false;
    }

    @Override
    public final nvb i() {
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
