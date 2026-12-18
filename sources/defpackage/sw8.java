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
public final class sw8 extends nw8 implements Drawable.Callback, df4 {
    public final String b;
    public final Drawable d;
    public final ql2 f;
    public mw8 h;
    public TLRPC.WebPage n;
    public final fo0 r;
    public final fo0 s;
    public final lq c = new lq((byte) 12, false);
    public final Paint e = new Paint(1);

    public sw8(String str) {
        ql2 ql2Var = new ql2(-1);
        this.f = ql2Var;
        i83 i83Var = i83.h;
        this.r = new fo0(0, this, i83Var, 320L, false);
        this.s = new fo0(0, this, i83Var, 320L, false);
        this.b = str;
        this.a.p0(cm.M(7.0f));
        this.d = y40.e(a.b, 2131231757);
        ql2Var.setCallback(this);
        ql2Var.b(j6c.v0(null, j6c.i7, false));
        ql2Var.a = cm.M(15.0f);
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        mw8 mw8Var = this.h;
        if (mw8Var != null) {
            mw8Var.invalidate();
        }
    }

    @Override
    public final void a(View view) {
        super.a(view);
        this.h = (mw8) view;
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
        ql2 ql2Var = this.f;
        ql2Var.setBounds(0, 0, i, i2);
        int v0 = j6c.v0(null, j6c.U6, false);
        fo0 fo0Var = this.s;
        int f3 = lq2.f(fo0Var.e, v0, 1073741824);
        Paint paint = this.e;
        paint.setColor(f3);
        canvas.drawRoundRect(0.0f, 0.0f, f, f2, cm.M(7.0f), cm.M(7.0f), paint);
        int f4 = lq2.f(fo0Var.e, j6c.v0(null, j6c.i7, false), -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        lq lqVar = this.c;
        lqVar.getClass();
        PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) lqVar.c;
        if (porterDuffColorFilter == null || lqVar.b != f4 || ((PorterDuff.Mode) lqVar.d) != mode) {
            porterDuffColorFilter = new PorterDuffColorFilter(f4, mode);
            lqVar.c = porterDuffColorFilter;
            lqVar.b = f4;
            lqVar.d = mode;
        }
        Drawable drawable = this.d;
        drawable.setColorFilter(porterDuffColorFilter);
        rw3.e(this.d, f / 2.0f, f2 / 2.0f, cm.M(24.0f), cm.M(24.0f), 17);
        fo0 fo0Var2 = this.r;
        rw3.b(canvas, drawable, 1.0f - fo0Var2.e);
        rw3.b(canvas, ql2Var, fo0Var2.e);
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        mw8 mw8Var = this.h;
        if (mw8Var != null) {
            mw8Var.invalidate();
        }
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override
    public final void z0(float f, int i) {
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
