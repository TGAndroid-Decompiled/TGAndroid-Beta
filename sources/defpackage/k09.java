package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ProfileActivity;
public final class k09 implements yxb {
    public final ProfileActivity a;

    public k09(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final boolean a() {
        yxb yxbVar = this.a.A0;
        if (yxbVar != null) {
            return yxbVar.a();
        }
        return cyb.I.o();
    }

    @Override
    public final ColorFilter b() {
        yxb yxbVar = this.a.A0;
        if (yxbVar != null) {
            return yxbVar.b();
        }
        return cyb.p3;
    }

    @Override
    public final Paint c(String str) {
        ProfileActivity profileActivity = this.a;
        Paint paint = profileActivity.N5;
        if (profileActivity.K5 > 0.0f && "paintDivider".equals(str)) {
            paint.setColor(profileActivity.j2(cyb.X6));
            return paint;
        }
        yxb yxbVar = profileActivity.A0;
        if (yxbVar != null) {
            return yxbVar.c(str);
        }
        return cyb.U0(str);
    }

    @Override
    public final vha d() {
        return cyb.L0(this.a.A0);
    }

    @Override
    public final boolean e() {
        return goa.C0;
    }

    @Override
    public final int f(int i) {
        return i(i);
    }

    @Override
    public final boolean g() {
        yxb yxbVar = this.a.A0;
        if (yxbVar != null && yxbVar.g()) {
            return true;
        }
        return false;
    }

    @Override
    public final Drawable getDrawable(String str) {
        yxb yxbVar = this.a.A0;
        if (yxbVar != null) {
            return yxbVar.getDrawable(str);
        }
        return null;
    }

    @Override
    public final yxb h() {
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
