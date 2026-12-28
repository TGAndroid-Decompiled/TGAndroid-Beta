package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
public final class qp8 extends lp8 implements Drawable.Callback, kc4 {
    public final String b;
    public final Drawable d;
    public final xj2 f;
    public kp8 h;
    public j2d n;
    public final fo0 r;
    public final fo0 s;
    public final wq c = new wq((byte) 12, false);
    public final Paint e = new Paint(1);

    public qp8(String str) {
        xj2 xj2Var = new xj2(-1);
        this.f = xj2Var;
        h63 h63Var = h63.h;
        this.r = new fo0(0, this, h63Var, 320L, false);
        this.s = new fo0(0, this, h63Var, 320L, false);
        this.b = str;
        this.a.o0(nm.M(7.0f));
        this.d = h50.e(a.b, 2131231758);
        xj2Var.setCallback(this);
        xj2Var.b(aje.v0(null, aje.i7, false));
        xj2Var.a = nm.M(15.0f);
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        kp8 kp8Var = this.h;
        if (kp8Var != null) {
            kp8Var.invalidate();
        }
    }

    @Override
    public final void a(View view) {
        super.a(view);
        this.h = (kp8) view;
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
        xj2 xj2Var = this.f;
        xj2Var.setBounds(0, 0, i, i2);
        int v0 = aje.v0(null, aje.U6, false);
        fo0 fo0Var = this.s;
        int f3 = ro2.f(fo0Var.e, v0, 1073741824);
        Paint paint = this.e;
        paint.setColor(f3);
        canvas.drawRoundRect(0.0f, 0.0f, f, f2, nm.M(7.0f), nm.M(7.0f), paint);
        int f4 = ro2.f(fo0Var.e, aje.v0(null, aje.i7, false), -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        wq wqVar = this.c;
        wqVar.getClass();
        PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) wqVar.c;
        if (porterDuffColorFilter == null || wqVar.b != f4 || ((PorterDuff.Mode) wqVar.d) != mode) {
            porterDuffColorFilter = new PorterDuffColorFilter(f4, mode);
            wqVar.c = porterDuffColorFilter;
            wqVar.b = f4;
            wqVar.d = mode;
        }
        Drawable drawable = this.d;
        drawable.setColorFilter(porterDuffColorFilter);
        ru3.e(this.d, f / 2.0f, f2 / 2.0f, nm.M(24.0f), nm.M(24.0f), 17);
        fo0 fo0Var2 = this.r;
        ru3.b(canvas, drawable, 1.0f - fo0Var2.e);
        ru3.b(canvas, xj2Var, fo0Var2.e);
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        kp8 kp8Var = this.h;
        if (kp8Var != null) {
            kp8Var.invalidate();
        }
    }

    @Override
    public final void a0(float f, int i) {
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
