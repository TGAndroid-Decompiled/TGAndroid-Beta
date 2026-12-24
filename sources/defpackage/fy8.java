package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
public final class fy8 extends ay8 implements Drawable.Callback, hg4 {
    public final String b;
    public final Drawable d;
    public final tm2 f;
    public zx8 h;
    public TLRPC.WebPage n;
    public final fp0 r;
    public final fp0 s;
    public final lr c = new lr((byte) 12, false);
    public final Paint e = new Paint(1);

    public fy8(String str) {
        tm2 tm2Var = new tm2(-1);
        this.f = tm2Var;
        m93 m93Var = m93.h;
        this.r = new fp0(0, this, m93Var, 320L, false);
        this.s = new fp0(0, this, m93Var, 320L, false);
        this.b = str;
        this.a.p0(cn.M(7.0f));
        this.d = y50.e(a.b, 2131231758);
        tm2Var.setCallback(this);
        tm2Var.b(l8c.v0(null, l8c.i7, false));
        tm2Var.a = cn.M(15.0f);
    }

    @Override
    public final void a(View view) {
        super.a(view);
        this.h = (zx8) view;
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
        imageReceiver.h0(0.0f, 0.0f, f, f2);
        imageReceiver.g(canvas);
        tm2 tm2Var = this.f;
        tm2Var.setBounds(0, 0, i, i2);
        int v0 = l8c.v0(null, l8c.U6, false);
        fp0 fp0Var = this.s;
        int f3 = or2.f(fp0Var.e, v0, 1073741824);
        Paint paint = this.e;
        paint.setColor(f3);
        canvas.drawRoundRect(0.0f, 0.0f, f, f2, cn.M(7.0f), cn.M(7.0f), paint);
        int f4 = or2.f(fp0Var.e, l8c.v0(null, l8c.i7, false), -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        lr lrVar = this.c;
        lrVar.getClass();
        PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) lrVar.c;
        if (porterDuffColorFilter == null || lrVar.b != f4 || ((PorterDuff.Mode) lrVar.d) != mode) {
            porterDuffColorFilter = new PorterDuffColorFilter(f4, mode);
            lrVar.c = porterDuffColorFilter;
            lrVar.b = f4;
            lrVar.d = mode;
        }
        Drawable drawable = this.d;
        drawable.setColorFilter(porterDuffColorFilter);
        yx3.e(this.d, f / 2.0f, f2 / 2.0f, cn.M(24.0f), cn.M(24.0f), 17);
        fp0 fp0Var2 = this.r;
        yx3.b(canvas, drawable, 1.0f - fp0Var2.e);
        yx3.b(canvas, tm2Var, fp0Var2.e);
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        zx8 zx8Var = this.h;
        if (zx8Var != null) {
            zx8Var.invalidate();
        }
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        zx8 zx8Var = this.h;
        if (zx8Var != null) {
            zx8Var.invalidate();
        }
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override
    public final void v0(float f, int i) {
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
