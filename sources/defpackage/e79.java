package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ProfileActivity;
public final class e79 implements f6c {
    public final ProfileActivity a;

    public e79(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override
    public final boolean a() {
        f6c f6cVar = this.a.D0;
        if (f6cVar != null) {
            return f6cVar.a();
        }
        return j6c.I.o();
    }

    @Override
    public final ColorFilter b() {
        f6c f6cVar = this.a.D0;
        if (f6cVar != null) {
            return f6cVar.b();
        }
        return j6c.p3;
    }

    @Override
    public final Paint c(String str) {
        ProfileActivity profileActivity = this.a;
        Paint paint = profileActivity.Q5;
        if (profileActivity.N5 > 0.0f && "paintDivider".equals(str)) {
            paint.setColor(profileActivity.q2(j6c.X6));
            return paint;
        }
        f6c f6cVar = profileActivity.D0;
        if (f6cVar != null) {
            return f6cVar.c(str);
        }
        return j6c.U0(str);
    }

    @Override
    public final vpa d() {
        return j6c.L0(this.a.D0);
    }

    @Override
    public final boolean e() {
        return hwa.C0;
    }

    @Override
    public final int f(int i) {
        return i(i);
    }

    @Override
    public final boolean g() {
        f6c f6cVar = this.a.D0;
        if (f6cVar != null && f6cVar.g()) {
            return true;
        }
        return false;
    }

    @Override
    public final Drawable getDrawable(String str) {
        f6c f6cVar = this.a.D0;
        if (f6cVar != null) {
            return f6cVar.getDrawable(str);
        }
        return null;
    }

    @Override
    public final f6c h() {
        return this.a.D0;
    }

    @Override
    public final int i(int i) {
        RectF rectF = ProfileActivity.v7;
        return this.a.q2(i);
    }

    @Override
    public final int k(int i) {
        return i(i);
    }

    @Override
    public final void j(int i, int i2) {
    }
}
