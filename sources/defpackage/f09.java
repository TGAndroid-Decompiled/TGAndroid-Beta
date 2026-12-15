package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ProfileActivity;
public final class f09 implements rxb {
    public final ProfileActivity a;

    public f09(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final boolean a() {
        rxb rxbVar = this.a.A0;
        if (rxbVar != null) {
            return rxbVar.a();
        }
        return vxb.I.o();
    }

    @Override
    public final ColorFilter b() {
        rxb rxbVar = this.a.A0;
        if (rxbVar != null) {
            return rxbVar.b();
        }
        return vxb.p3;
    }

    @Override
    public final Paint c(String str) {
        ProfileActivity profileActivity = this.a;
        Paint paint = profileActivity.N5;
        if (profileActivity.K5 > 0.0f && "paintDivider".equals(str)) {
            paint.setColor(profileActivity.j2(vxb.X6));
            return paint;
        }
        rxb rxbVar = profileActivity.A0;
        if (rxbVar != null) {
            return rxbVar.c(str);
        }
        return vxb.U0(str);
    }

    @Override
    public final sha d() {
        return vxb.L0(this.a.A0);
    }

    @Override
    public final boolean e() {
        return doa.C0;
    }

    @Override
    public final int f(int i) {
        return i(i);
    }

    @Override
    public final boolean g() {
        rxb rxbVar = this.a.A0;
        if (rxbVar != null && rxbVar.g()) {
            return true;
        }
        return false;
    }

    @Override
    public final Drawable getDrawable(String str) {
        rxb rxbVar = this.a.A0;
        if (rxbVar != null) {
            return rxbVar.getDrawable(str);
        }
        return null;
    }

    @Override
    public final rxb h() {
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
