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
public final class rr8 extends mr8 implements Drawable.Callback, nb4 {
    public final String b;
    public final Drawable d;
    public final nk2 f;
    public lr8 h;
    public TLRPC.WebPage n;
    public final mn0 r;
    public final mn0 s;
    public final kq c = new kq((byte) 12, false);
    public final Paint e = new Paint(1);

    public rr8(String str) {
        nk2 nk2Var = new nk2(-1);
        this.f = nk2Var;
        a73 a73Var = a73.h;
        this.r = new mn0(0, this, a73Var, 320L, false);
        this.s = new mn0(0, this, a73Var, 320L, false);
        this.b = str;
        this.a.o0(bm.M(7.0f));
        this.d = o40.e(a.b, 2131231757);
        nk2Var.setCallback(this);
        nk2Var.b(p0c.v0(null, p0c.i7, false));
        nk2Var.a = bm.M(15.0f);
    }

    @Override
    public final void a(View view) {
        super.a(view);
        this.h = (lr8) view;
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
        nk2 nk2Var = this.f;
        nk2Var.setBounds(0, 0, i, i2);
        int v0 = p0c.v0(null, p0c.U6, false);
        mn0 mn0Var = this.s;
        int f3 = fp2.f(mn0Var.e, v0, 1073741824);
        Paint paint = this.e;
        paint.setColor(f3);
        canvas.drawRoundRect(0.0f, 0.0f, f, f2, bm.M(7.0f), bm.M(7.0f), paint);
        int f4 = fp2.f(mn0Var.e, p0c.v0(null, p0c.i7, false), -1);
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
        eu3.e(this.d, f / 2.0f, f2 / 2.0f, bm.M(24.0f), bm.M(24.0f), 17);
        mn0 mn0Var2 = this.r;
        eu3.b(canvas, drawable, 1.0f - mn0Var2.e);
        eu3.b(canvas, nk2Var, mn0Var2.e);
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        lr8 lr8Var = this.h;
        if (lr8Var != null) {
            lr8Var.invalidate();
        }
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        lr8 lr8Var = this.h;
        if (lr8Var != null) {
            lr8Var.invalidate();
        }
    }

    @Override
    public final void o0(float f, int i) {
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
