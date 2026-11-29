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
public final class qj8 extends lj8 implements Drawable.Callback, v94 {
    public final String b;
    public final Drawable d;
    public final kj2 f;
    public kj8 h;
    public TLRPC.WebPage n;
    public final fn0 r;
    public final fn0 s;
    public final kq c = new kq((byte) 12, false);
    public final Paint e = new Paint(1);

    public qj8(String str) {
        kj2 kj2Var = new kj2(-1);
        this.f = kj2Var;
        r53 r53Var = r53.h;
        this.r = new fn0(0, this, r53Var, 320L, false);
        this.s = new fn0(0, this, r53Var, 320L, false);
        this.b = str;
        this.a.q0(hm.L(7.0f));
        this.d = b10.e(a.b, 2131231750);
        kj2Var.setCallback(this);
        kj2Var.b(brb.w0(null, brb.o7, false));
        kj2Var.a = hm.L(15.0f);
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
        kj8 kj8Var = this.h;
        if (kj8Var != null) {
            kj8Var.invalidate();
        }
    }

    @Override
    public final void a(View view) {
        super.a(view);
        this.h = (kj8) view;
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
        kj2 kj2Var = this.f;
        kj2Var.setBounds(0, 0, i, i2);
        int w0 = brb.w0(null, brb.a7, false);
        fn0 fn0Var = this.s;
        int f3 = co2.f(fn0Var.e, w0, 1073741824);
        Paint paint = this.e;
        paint.setColor(f3);
        canvas.drawRoundRect(0.0f, 0.0f, f, f2, hm.L(7.0f), hm.L(7.0f), paint);
        int f4 = co2.f(fn0Var.e, brb.w0(null, brb.o7, false), -1);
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
        is3.e(this.d, f / 2.0f, f2 / 2.0f, hm.L(24.0f), hm.L(24.0f), 17);
        fn0 fn0Var2 = this.r;
        is3.b(canvas, drawable, 1.0f - fn0Var2.e);
        is3.b(canvas, kj2Var, fn0Var2.e);
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        kj8 kj8Var = this.h;
        if (kj8Var != null) {
            kj8Var.invalidate();
        }
    }

    @Override
    public final void X(float f, int i) {
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
