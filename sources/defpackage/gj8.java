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
public final class gj8 extends bj8 implements Drawable.Callback, b94 {
    public final String b;
    public final Drawable d;
    public final li2 f;
    public aj8 h;
    public TLRPC.WebPage n;
    public final fm0 r;
    public final fm0 s;
    public final kp c = new kp((byte) 12, false);
    public final Paint e = new Paint(1);

    public gj8(String str) {
        li2 li2Var = new li2(-1);
        this.f = li2Var;
        t43 t43Var = t43.h;
        this.r = new fm0(0, this, t43Var, 320L, false);
        this.s = new fm0(0, this, t43Var, 320L, false);
        this.b = str;
        this.a.q0(gl.M(7.0f));
        this.d = b00.e(a.b, 2131231752);
        li2Var.setCallback(this);
        li2Var.b(pqb.w0(null, pqb.o7, false));
        li2Var.a = gl.M(15.0f);
    }

    @Override
    public final void a(View view) {
        super.a(view);
        this.h = (aj8) view;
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
        li2 li2Var = this.f;
        li2Var.setBounds(0, 0, i, i2);
        int w0 = pqb.w0(null, pqb.a7, false);
        fm0 fm0Var = this.s;
        int f3 = en2.f(fm0Var.e, w0, 1073741824);
        Paint paint = this.e;
        paint.setColor(f3);
        canvas.drawRoundRect(0.0f, 0.0f, f, f2, gl.M(7.0f), gl.M(7.0f), paint);
        int f4 = en2.f(fm0Var.e, pqb.w0(null, pqb.o7, false), -1);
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
        lr3.e(this.d, f / 2.0f, f2 / 2.0f, gl.M(24.0f), gl.M(24.0f), 17);
        fm0 fm0Var2 = this.r;
        lr3.b(canvas, drawable, 1.0f - fm0Var2.e);
        lr3.b(canvas, li2Var, fm0Var2.e);
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        aj8 aj8Var = this.h;
        if (aj8Var != null) {
            aj8Var.invalidate();
        }
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
        aj8 aj8Var = this.h;
        if (aj8Var != null) {
            aj8Var.invalidate();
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
