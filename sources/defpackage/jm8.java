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
public final class jm8 extends em8 implements Drawable.Callback, sa4 {
    public final String b;
    public final Drawable d;
    public final sj2 f;
    public dm8 h;
    public TLRPC.WebPage n;
    public final cn0 r;
    public final cn0 s;
    public final wp c = new wp((byte) 11, false);
    public final Paint e = new Paint(1);

    public jm8(String str) {
        sj2 sj2Var = new sj2(-1);
        this.f = sj2Var;
        j63 j63Var = j63.h;
        this.r = new cn0(0, this, j63Var, 320L, false);
        this.s = new cn0(0, this, j63Var, 320L, false);
        this.b = str;
        this.a.q0(ol.M(7.0f));
        this.d = z00.e(a.b, 2131231752);
        sj2Var.setCallback(this);
        sj2Var.b(wtb.w0(null, wtb.o7, false));
        sj2Var.a = ol.M(15.0f);
    }

    @Override
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        dm8 dm8Var = this.h;
        if (dm8Var != null) {
            dm8Var.invalidate();
        }
    }

    @Override
    public final void a(View view) {
        super.a(view);
        this.h = (dm8) view;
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
        imageReceiver.i0(0.0f, 0.0f, f, f2);
        imageReceiver.h(canvas, null);
        sj2 sj2Var = this.f;
        sj2Var.setBounds(0, 0, i, i2);
        int w0 = wtb.w0(null, wtb.a7, false);
        cn0 cn0Var = this.s;
        int f3 = lo2.f(cn0Var.e, w0, 1073741824);
        Paint paint = this.e;
        paint.setColor(f3);
        canvas.drawRoundRect(0.0f, 0.0f, f, f2, ol.M(7.0f), ol.M(7.0f), paint);
        int f4 = lo2.f(cn0Var.e, wtb.w0(null, wtb.o7, false), -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        wp wpVar = this.c;
        wpVar.getClass();
        PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) wpVar.c;
        if (porterDuffColorFilter == null || wpVar.b != f4 || ((PorterDuff.Mode) wpVar.d) != mode) {
            porterDuffColorFilter = new PorterDuffColorFilter(f4, mode);
            wpVar.c = porterDuffColorFilter;
            wpVar.b = f4;
            wpVar.d = mode;
        }
        Drawable drawable = this.d;
        drawable.setColorFilter(porterDuffColorFilter);
        ct3.e(this.d, f / 2.0f, f2 / 2.0f, ol.M(24.0f), ol.M(24.0f), 17);
        cn0 cn0Var2 = this.r;
        ct3.b(canvas, drawable, 1.0f - cn0Var2.e);
        ct3.b(canvas, sj2Var, cn0Var2.e);
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        dm8 dm8Var = this.h;
        if (dm8Var != null) {
            dm8Var.invalidate();
        }
    }

    @Override
    public final void G(float f, int i) {
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
