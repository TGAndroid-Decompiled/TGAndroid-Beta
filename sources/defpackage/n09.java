package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ProfileActivity;
public final class n09 implements cyb {
    public final ProfileActivity a;

    public n09(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final boolean a() {
        cyb cybVar = this.a.A0;
        if (cybVar != null) {
            return cybVar.a();
        }
        return gyb.I.o();
    }

    @Override
    public final ColorFilter b() {
        cyb cybVar = this.a.A0;
        if (cybVar != null) {
            return cybVar.b();
        }
        return gyb.p3;
    }

    @Override
    public final Paint c(String str) {
        ProfileActivity profileActivity = this.a;
        Paint paint = profileActivity.N5;
        if (profileActivity.K5 > 0.0f && "paintDivider".equals(str)) {
            paint.setColor(profileActivity.j2(gyb.X6));
            return paint;
        }
        cyb cybVar = profileActivity.A0;
        if (cybVar != null) {
            return cybVar.c(str);
        }
        return gyb.U0(str);
    }

    @Override
    public final yha d() {
        return gyb.L0(this.a.A0);
    }

    @Override
    public final boolean e() {
        return joa.C0;
    }

    @Override
    public final int f(int i) {
        return i(i);
    }

    @Override
    public final boolean g() {
        cyb cybVar = this.a.A0;
        if (cybVar != null && cybVar.g()) {
            return true;
        }
        return false;
    }

    @Override
    public final Drawable getDrawable(String str) {
        cyb cybVar = this.a.A0;
        if (cybVar != null) {
            return cybVar.getDrawable(str);
        }
        return null;
    }

    @Override
    public final cyb h() {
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
