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
public final class km8 extends fm8 implements Drawable.Callback, ta4 {
    public final String b;
    public final Drawable d;
    public final tj2 f;
    public em8 h;
    public TLRPC.WebPage n;
    public final dn0 r;
    public final dn0 s;
    public final xp c = new xp((byte) 11, false);
    public final Paint e = new Paint(1);

    public km8(String str) {
        tj2 tj2Var = new tj2(-1);
        this.f = tj2Var;
        k63 k63Var = k63.h;
        this.r = new dn0(0, this, k63Var, 320L, false);
        this.s = new dn0(0, this, k63Var, 320L, false);
        this.b = str;
        this.a.q0(pl.M(7.0f));
        this.d = a10.e(a.b, 2131231752);
        tj2Var.setCallback(this);
        tj2Var.b(wtb.w0(null, wtb.o7, false));
        tj2Var.a = pl.M(15.0f);
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        em8 em8Var = this.h;
        if (em8Var != null) {
            em8Var.invalidate();
        }
    }

    @Override
    public final void a(View view) {
        super.a(view);
        this.h = (em8) view;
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
        tj2 tj2Var = this.f;
        tj2Var.setBounds(0, 0, i, i2);
        int w0 = wtb.w0(null, wtb.a7, false);
        dn0 dn0Var = this.s;
        int f3 = mo2.f(dn0Var.e, w0, 1073741824);
        Paint paint = this.e;
        paint.setColor(f3);
        canvas.drawRoundRect(0.0f, 0.0f, f, f2, pl.M(7.0f), pl.M(7.0f), paint);
        int f4 = mo2.f(dn0Var.e, wtb.w0(null, wtb.o7, false), -1);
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
        dt3.e(this.d, f / 2.0f, f2 / 2.0f, pl.M(24.0f), pl.M(24.0f), 17);
        dn0 dn0Var2 = this.r;
        dt3.b(canvas, drawable, 1.0f - dn0Var2.e);
        dt3.b(canvas, tj2Var, dn0Var2.e);
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        em8 em8Var = this.h;
        if (em8Var != null) {
            em8Var.invalidate();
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
