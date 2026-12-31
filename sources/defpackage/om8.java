package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
public final class om8 extends jm8 implements Drawable.Callback, ka4 {
    public final String b;
    public final Drawable d;
    public final mi2 f;
    public im8 h;
    public tcd n;
    public final zn0 r;
    public final zn0 s;
    public final yq c = new yq((byte) 13, false);
    public final Paint e = new Paint(1);

    public om8(String str) {
        mi2 mi2Var = new mi2(-1);
        this.f = mi2Var;
        t43 t43Var = t43.h;
        this.r = new zn0(0, this, t43Var, 320L, false);
        this.s = new zn0(0, this, t43Var, 320L, false);
        this.b = str;
        this.a.o0(pm.M(7.0f));
        this.d = c50.e(a.b, 2131231758);
        mi2Var.setCallback(this);
        mi2Var.b(ave.v0(null, ave.i7, false));
        mi2Var.a = pm.M(15.0f);
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        im8 im8Var = this.h;
        if (im8Var != null) {
            im8Var.invalidate();
        }
    }

    @Override
    public final void a(View view) {
        super.a(view);
        this.h = (im8) view;
    }

    @Override
    public final void b() {
        super.b();
        this.h = null;
    }

    @Override
    public final void c(Canvas canvas, int i, int i2) {
        float f = i;
        float f2 = i2;
        ImageReceiver imageReceiver = this.a;
        imageReceiver.g0(0.0f, 0.0f, f, f2);
        imageReceiver.g(canvas);
        mi2 mi2Var = this.f;
        mi2Var.setBounds(0, 0, i, i2);
        int v0 = ave.v0(null, ave.U6, false);
        zn0 zn0Var = this.s;
        int f3 = en2.f(zn0Var.e, v0, 1073741824);
        Paint paint = this.e;
        paint.setColor(f3);
        canvas.drawRoundRect(0.0f, 0.0f, f, f2, pm.M(7.0f), pm.M(7.0f), paint);
        int f4 = en2.f(zn0Var.e, ave.v0(null, ave.i7, false), -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        yq yqVar = this.c;
        yqVar.getClass();
        PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) yqVar.c;
        if (porterDuffColorFilter == null || yqVar.b != f4 || ((PorterDuff.Mode) yqVar.d) != mode) {
            porterDuffColorFilter = new PorterDuffColorFilter(f4, mode);
            yqVar.c = porterDuffColorFilter;
            yqVar.b = f4;
            yqVar.d = mode;
        }
        Drawable drawable = this.d;
        drawable.setColorFilter(porterDuffColorFilter);
        ct3.e(this.d, f / 2.0f, f2 / 2.0f, pm.M(24.0f), pm.M(24.0f), 17);
        zn0 zn0Var2 = this.r;
        ct3.b(canvas, drawable, 1.0f - zn0Var2.e);
        ct3.b(canvas, mi2Var, zn0Var2.e);
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        im8 im8Var = this.h;
        if (im8Var != null) {
            im8Var.invalidate();
        }
    }

    @Override
    public final void G0(float f, int i) {
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
