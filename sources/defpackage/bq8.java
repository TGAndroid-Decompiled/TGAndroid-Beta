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
public final class bq8 extends wp8 implements Drawable.Callback, qb4 {
    public final String b;
    public final Drawable d;
    public final nk2 f;
    public vp8 h;
    public TLRPC.WebPage n;
    public final on0 r;
    public final on0 s;
    public final kq c = new kq((byte) 11, false);
    public final Paint e = new Paint(1);

    public bq8(String str) {
        nk2 nk2Var = new nk2(-1);
        this.f = nk2Var;
        f73 f73Var = f73.h;
        this.r = new on0(0, this, f73Var, 320L, false);
        this.s = new on0(0, this, f73Var, 320L, false);
        this.b = str;
        this.a.q0(bm.M(7.0f));
        this.d = o40.e(a.b, 2131231753);
        nk2Var.setCallback(this);
        nk2Var.b(gyb.v0(null, gyb.i7, false));
        nk2Var.a = bm.M(15.0f);
    }

    @Override
    public final void a(View view) {
        super.a(view);
        this.h = (vp8) view;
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
        nk2 nk2Var = this.f;
        nk2Var.setBounds(0, 0, i, i2);
        int v0 = gyb.v0(null, gyb.U6, false);
        on0 on0Var = this.s;
        int f3 = hp2.f(on0Var.e, v0, 1073741824);
        Paint paint = this.e;
        paint.setColor(f3);
        canvas.drawRoundRect(0.0f, 0.0f, f, f2, bm.M(7.0f), bm.M(7.0f), paint);
        int f4 = hp2.f(on0Var.e, gyb.v0(null, gyb.i7, false), -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        kq kqVar = this.c;
        kqVar.getClass();
        PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) kqVar.c;
        if (porterDuffColorFilter == null || kqVar.b != f4 || ((PorterDuff.Mode) kqVar.d) != mode) {
            porterDuffColorFilter = new PorterDuffColorFilter(f4, mode);
            kqVar.c = porterDuffColorFilter;
            kqVar.b = f4;
            kqVar.d = mode;
        }
        Drawable drawable = this.d;
        drawable.setColorFilter(porterDuffColorFilter);
        bu3.e(this.d, f / 2.0f, f2 / 2.0f, bm.M(24.0f), bm.M(24.0f), 17);
        on0 on0Var2 = this.r;
        bu3.b(canvas, drawable, 1.0f - on0Var2.e);
        bu3.b(canvas, nk2Var, on0Var2.e);
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        vp8 vp8Var = this.h;
        if (vp8Var != null) {
            vp8Var.invalidate();
        }
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        vp8 vp8Var = this.h;
        if (vp8Var != null) {
            vp8Var.invalidate();
        }
    }

    @Override
    public final void E(float f, int i) {
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
