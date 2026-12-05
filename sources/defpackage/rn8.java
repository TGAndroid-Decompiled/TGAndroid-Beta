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
public final class rn8 extends mn8 implements Drawable.Callback, sa4 {
    public final String b;
    public final Drawable d;
    public final sj2 f;
    public ln8 h;
    public TLRPC.WebPage n;
    public final dn0 r;
    public final dn0 s;
    public final xp c = new xp((byte) 11, false);
    public final Paint e = new Paint(1);

    public rn8(String str) {
        sj2 sj2Var = new sj2(-1);
        this.f = sj2Var;
        j63 j63Var = j63.h;
        this.r = new dn0(0, this, j63Var, 320L, false);
        this.s = new dn0(0, this, j63Var, 320L, false);
        this.b = str;
        this.a.q0(pl.M(7.0f));
        this.d = a10.e(a.b, 2131231752);
        sj2Var.setCallback(this);
        sj2Var.b(lvb.w0(null, lvb.o7, false));
        sj2Var.a = pl.M(15.0f);
    }

    @Override
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        ln8 ln8Var = this.h;
        if (ln8Var != null) {
            ln8Var.invalidate();
        }
    }

    @Override
    public final void a(View view) {
        super.a(view);
        this.h = (ln8) view;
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
        int w0 = lvb.w0(null, lvb.a7, false);
        dn0 dn0Var = this.s;
        int f3 = mo2.f(dn0Var.e, w0, 1073741824);
        Paint paint = this.e;
        paint.setColor(f3);
        canvas.drawRoundRect(0.0f, 0.0f, f, f2, pl.M(7.0f), pl.M(7.0f), paint);
        int f4 = mo2.f(dn0Var.e, lvb.w0(null, lvb.o7, false), -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        xp xpVar = this.c;
        xpVar.getClass();
        PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) xpVar.c;
        if (porterDuffColorFilter == null || xpVar.b != f4 || ((PorterDuff.Mode) xpVar.d) != mode) {
            porterDuffColorFilter = new PorterDuffColorFilter(f4, mode);
            xpVar.c = porterDuffColorFilter;
            xpVar.b = f4;
            xpVar.d = mode;
        }
        Drawable drawable = this.d;
        drawable.setColorFilter(porterDuffColorFilter);
        et3.e(this.d, f / 2.0f, f2 / 2.0f, pl.M(24.0f), pl.M(24.0f), 17);
        dn0 dn0Var2 = this.r;
        et3.b(canvas, drawable, 1.0f - dn0Var2.e);
        et3.b(canvas, sj2Var, dn0Var2.e);
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        ln8 ln8Var = this.h;
        if (ln8Var != null) {
            ln8Var.invalidate();
        }
    }

    @Override
    public final void J(float f, int i) {
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
