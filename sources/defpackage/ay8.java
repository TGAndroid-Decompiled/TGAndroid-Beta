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
public final class ay8 extends vx8 implements Drawable.Callback, ag4 {
    public final String b;
    public final Drawable d;
    public final lm2 f;
    public ux8 h;
    public TLRPC.WebPage n;
    public final bp0 r;
    public final bp0 s;
    public final jr c = new jr((byte) 12, false);
    public final Paint e = new Paint(1);

    public ay8(String str) {
        lm2 lm2Var = new lm2(-1);
        this.f = lm2Var;
        d93 d93Var = d93.h;
        this.r = new bp0(0, this, d93Var, 320L, false);
        this.s = new bp0(0, this, d93Var, 320L, false);
        this.b = str;
        this.a.p0(an.M(7.0f));
        this.d = w50.e(a.b, 2131231758);
        lm2Var.setCallback(this);
        lm2Var.b(ord.v0(null, ord.i7, false));
        lm2Var.a = an.M(15.0f);
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        ux8 ux8Var = this.h;
        if (ux8Var != null) {
            ux8Var.invalidate();
        }
    }

    @Override
    public final void a(View view) {
        super.a(view);
        this.h = (ux8) view;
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
        lm2 lm2Var = this.f;
        lm2Var.setBounds(0, 0, i, i2);
        int v0 = ord.v0(null, ord.U6, false);
        bp0 bp0Var = this.s;
        int f3 = gr2.f(bp0Var.e, v0, 1073741824);
        Paint paint = this.e;
        paint.setColor(f3);
        canvas.drawRoundRect(0.0f, 0.0f, f, f2, an.M(7.0f), an.M(7.0f), paint);
        int f4 = gr2.f(bp0Var.e, ord.v0(null, ord.i7, false), -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        jr jrVar = this.c;
        jrVar.getClass();
        PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) jrVar.c;
        if (porterDuffColorFilter == null || jrVar.b != f4 || ((PorterDuff.Mode) jrVar.d) != mode) {
            porterDuffColorFilter = new PorterDuffColorFilter(f4, mode);
            jrVar.c = porterDuffColorFilter;
            jrVar.b = f4;
            jrVar.d = mode;
        }
        Drawable drawable = this.d;
        drawable.setColorFilter(porterDuffColorFilter);
        sx3.e(this.d, f / 2.0f, f2 / 2.0f, an.M(24.0f), an.M(24.0f), 17);
        bp0 bp0Var2 = this.r;
        sx3.b(canvas, drawable, 1.0f - bp0Var2.e);
        sx3.b(canvas, lm2Var, bp0Var2.e);
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        ux8 ux8Var = this.h;
        if (ux8Var != null) {
            ux8Var.invalidate();
        }
    }

    @Override
    public final void e0(float f, int i) {
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
