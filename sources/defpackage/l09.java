package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ProfileActivity;
public final class l09 implements ayb {
    public final ProfileActivity a;

    public l09(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final boolean a() {
        ayb aybVar = this.a.A0;
        if (aybVar != null) {
            return aybVar.a();
        }
        return eyb.I.o();
    }

    @Override
    public final ColorFilter b() {
        ayb aybVar = this.a.A0;
        if (aybVar != null) {
            return aybVar.b();
        }
        return eyb.p3;
    }

    @Override
    public final Paint c(String str) {
        ProfileActivity profileActivity = this.a;
        Paint paint = profileActivity.N5;
        if (profileActivity.K5 > 0.0f && "paintDivider".equals(str)) {
            paint.setColor(profileActivity.j2(eyb.X6));
            return paint;
        }
        ayb aybVar = profileActivity.A0;
        if (aybVar != null) {
            return aybVar.c(str);
        }
        return eyb.U0(str);
    }

    @Override
    public final wha d() {
        return eyb.L0(this.a.A0);
    }

    @Override
    public final boolean e() {
        return hoa.C0;
    }

    @Override
    public final int f(int i) {
        return i(i);
    }

    @Override
    public final boolean g() {
        ayb aybVar = this.a.A0;
        if (aybVar != null && aybVar.g()) {
            return true;
        }
        return false;
    }

    @Override
    public final Drawable getDrawable(String str) {
        ayb aybVar = this.a.A0;
        if (aybVar != null) {
            return aybVar.getDrawable(str);
        }
        return null;
    }

    @Override
    public final ayb h() {
        return this.a.A0;
    }

    @Override
    public final int i(int i) {
        RectF rectF = ProfileActivity.s7;
        return this.a.j2(i);
    }

    @Override
    public final int k(int i) {
        return i(i);
    }

    @Override
    public final void j(int i, int i2) {
    }
}
