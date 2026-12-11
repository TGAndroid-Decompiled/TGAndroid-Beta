package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ProfileActivity;
public final class ez8 implements ewb {
    public final ProfileActivity a;

    public ez8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final boolean b() {
        ewb ewbVar = this.a.A0;
        if (ewbVar != null) {
            return ewbVar.b();
        }
        return jwb.I.o();
    }

    @Override
    public final void c(float f, float f2, int i, int i2) {
        ewb ewbVar = this.a.A0;
        if (ewbVar != null) {
            ewbVar.c(f, f2, i, i2);
        } else {
            jwb.q(f, f2, i, i2);
        }
    }

    @Override
    public final ColorFilter d() {
        ewb ewbVar = this.a.A0;
        if (ewbVar != null) {
            return ewbVar.d();
        }
        return jwb.v3;
    }

    @Override
    public final Paint e(String str) {
        ProfileActivity profileActivity = this.a;
        Paint paint = profileActivity.N5;
        if (profileActivity.K5 > 0.0f && "paintDivider".equals(str)) {
            paint.setColor(profileActivity.j2(jwb.d7));
            return paint;
        }
        ewb ewbVar = profileActivity.A0;
        if (ewbVar != null) {
            return ewbVar.e(str);
        }
        return jwb.U0(str);
    }

    @Override
    public final boolean f() {
        return uma.C0;
    }

    @Override
    public final int g(int i) {
        return j(i);
    }

    @Override
    public final Drawable getDrawable(String str) {
        ewb ewbVar = this.a.A0;
        if (ewbVar != null) {
            return ewbVar.getDrawable(str);
        }
        return null;
    }

    @Override
    public final boolean h() {
        ewb ewbVar = this.a.A0;
        if (ewbVar != null && ewbVar.h()) {
            return true;
        }
        return false;
    }

    @Override
    public final ewb i() {
        return this.a.A0;
    }

    @Override
    public final int j(int i) {
        RectF rectF = ProfileActivity.s7;
        return this.a.j2(i);
    }

    @Override
    public final int l(int i) {
        return j(i);
    }

    @Override
    public final void k(int i, int i2) {
    }
}
