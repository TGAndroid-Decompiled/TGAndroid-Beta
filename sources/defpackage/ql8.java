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
public final class ql8 extends ll8 implements Drawable.Callback, y94 {
    public final String b;
    public final Drawable d;
    public final fj2 f;
    public kl8 h;
    public TLRPC.WebPage n;
    public final qm0 r;
    public final qm0 s;
    public final jp c = new jp((byte) 12, false);
    public final Paint e = new Paint(1);

    public ql8(String str) {
        fj2 fj2Var = new fj2(-1);
        this.f = fj2Var;
        q53 q53Var = q53.h;
        this.r = new qm0(0, this, q53Var, 320L, false);
        this.s = new qm0(0, this, q53Var, 320L, false);
        this.b = str;
        this.a.q0(gl.M(7.0f));
        this.d = m00.e(a.b, 2131231752);
        fj2Var.setCallback(this);
        fj2Var.b(zsb.w0(null, zsb.o7, false));
        fj2Var.a = gl.M(15.0f);
    }

    @Override
    public final void a(View view) {
        super.a(view);
        this.h = (kl8) view;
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
        fj2 fj2Var = this.f;
        fj2Var.setBounds(0, 0, i, i2);
        int w0 = zsb.w0(null, zsb.a7, false);
        qm0 qm0Var = this.s;
        int f3 = yn2.f(qm0Var.e, w0, 1073741824);
        Paint paint = this.e;
        paint.setColor(f3);
        canvas.drawRoundRect(0.0f, 0.0f, f, f2, gl.M(7.0f), gl.M(7.0f), paint);
        int f4 = yn2.f(qm0Var.e, zsb.w0(null, zsb.o7, false), -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        jp jpVar = this.c;
        jpVar.getClass();
        PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) jpVar.c;
        if (porterDuffColorFilter == null || jpVar.b != f4 || ((PorterDuff.Mode) jpVar.d) != mode) {
            porterDuffColorFilter = new PorterDuffColorFilter(f4, mode);
            jpVar.c = porterDuffColorFilter;
            jpVar.b = f4;
            jpVar.d = mode;
        }
        Drawable drawable = this.d;
        drawable.setColorFilter(porterDuffColorFilter);
        is3.e(this.d, f / 2.0f, f2 / 2.0f, gl.M(24.0f), gl.M(24.0f), 17);
        qm0 qm0Var2 = this.r;
        is3.b(canvas, drawable, 1.0f - qm0Var2.e);
        is3.b(canvas, fj2Var, qm0Var2.e);
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        kl8 kl8Var = this.h;
        if (kl8Var != null) {
            kl8Var.invalidate();
        }
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        kl8 kl8Var = this.h;
        if (kl8Var != null) {
            kl8Var.invalidate();
        }
    }

    @Override
    public final void D(float f, int i) {
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
