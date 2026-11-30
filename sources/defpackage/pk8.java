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
public final class pk8 extends kk8 implements Drawable.Callback, d94 {
    public final String b;
    public final Drawable d;
    public final mi2 f;
    public jk8 h;
    public TLRPC.WebPage n;
    public final fm0 r;
    public final fm0 s;
    public final kp c = new kp((byte) 12, false);
    public final Paint e = new Paint(1);

    public pk8(String str) {
        mi2 mi2Var = new mi2(-1);
        this.f = mi2Var;
        v43 v43Var = v43.h;
        this.r = new fm0(0, this, v43Var, 320L, false);
        this.s = new fm0(0, this, v43Var, 320L, false);
        this.b = str;
        this.a.q0(hl.M(7.0f));
        this.d = b00.e(a.b, 2131231752);
        mi2Var.setCallback(this);
        mi2Var.b(xrb.w0(null, xrb.o7, false));
        mi2Var.a = hl.M(15.0f);
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
        jk8 jk8Var = this.h;
        if (jk8Var != null) {
            jk8Var.invalidate();
        }
    }

    @Override
    public final void a(View view) {
        super.a(view);
        this.h = (jk8) view;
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
        mi2 mi2Var = this.f;
        mi2Var.setBounds(0, 0, i, i2);
        int w0 = xrb.w0(null, xrb.a7, false);
        fm0 fm0Var = this.s;
        int f3 = fn2.f(fm0Var.e, w0, 1073741824);
        Paint paint = this.e;
        paint.setColor(f3);
        canvas.drawRoundRect(0.0f, 0.0f, f, f2, hl.M(7.0f), hl.M(7.0f), paint);
        int f4 = fn2.f(fm0Var.e, xrb.w0(null, xrb.o7, false), -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        kp kpVar = this.c;
        kpVar.getClass();
        PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) kpVar.c;
        if (porterDuffColorFilter == null || kpVar.b != f4 || ((PorterDuff.Mode) kpVar.d) != mode) {
            porterDuffColorFilter = new PorterDuffColorFilter(f4, mode);
            kpVar.c = porterDuffColorFilter;
            kpVar.b = f4;
            kpVar.d = mode;
        }
        Drawable drawable = this.d;
        drawable.setColorFilter(porterDuffColorFilter);
        or3.e(this.d, f / 2.0f, f2 / 2.0f, hl.M(24.0f), hl.M(24.0f), 17);
        fm0 fm0Var2 = this.r;
        or3.b(canvas, drawable, 1.0f - fm0Var2.e);
        or3.b(canvas, mi2Var, fm0Var2.e);
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        jk8 jk8Var = this.h;
        if (jk8Var != null) {
            jk8Var.invalidate();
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
