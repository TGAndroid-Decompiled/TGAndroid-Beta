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
public final class vo8 extends qo8 implements Drawable.Callback, za4 {
    public final String b;
    public final Drawable d;
    public final bk2 f;
    public po8 h;
    public TLRPC.WebPage n;
    public final on0 r;
    public final on0 s;
    public final jq c = new jq((byte) 11, false);
    public final Paint e = new Paint(1);

    public vo8(String str) {
        bk2 bk2Var = new bk2(-1);
        this.f = bk2Var;
        r63 r63Var = r63.h;
        this.r = new on0(0, this, r63Var, 320L, false);
        this.s = new on0(0, this, r63Var, 320L, false);
        this.b = str;
        this.a.q0(am.M(7.0f));
        this.d = j10.e(a.b, 2131231753);
        bk2Var.setCallback(this);
        bk2Var.b(jwb.x0(null, jwb.o7, false));
        bk2Var.a = am.M(15.0f);
    }

    @Override
    public final void a(View view) {
        super.a(view);
        this.h = (po8) view;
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
        bk2 bk2Var = this.f;
        bk2Var.setBounds(0, 0, i, i2);
        int x0 = jwb.x0(null, jwb.a7, false);
        on0 on0Var = this.s;
        int f3 = vo2.f(on0Var.e, x0, 1073741824);
        Paint paint = this.e;
        paint.setColor(f3);
        canvas.drawRoundRect(0.0f, 0.0f, f, f2, am.M(7.0f), am.M(7.0f), paint);
        int f4 = vo2.f(on0Var.e, jwb.x0(null, jwb.o7, false), -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        jq jqVar = this.c;
        jqVar.getClass();
        PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) jqVar.c;
        if (porterDuffColorFilter == null || jqVar.b != f4 || ((PorterDuff.Mode) jqVar.d) != mode) {
            porterDuffColorFilter = new PorterDuffColorFilter(f4, mode);
            jqVar.c = porterDuffColorFilter;
            jqVar.b = f4;
            jqVar.d = mode;
        }
        Drawable drawable = this.d;
        drawable.setColorFilter(porterDuffColorFilter);
        kt3.e(this.d, f / 2.0f, f2 / 2.0f, am.M(24.0f), am.M(24.0f), 17);
        on0 on0Var2 = this.r;
        kt3.b(canvas, drawable, 1.0f - on0Var2.e);
        kt3.b(canvas, bk2Var, on0Var2.e);
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        po8 po8Var = this.h;
        if (po8Var != null) {
            po8Var.invalidate();
        }
    }

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        po8 po8Var = this.h;
        if (po8Var != null) {
            po8Var.invalidate();
        }
    }

    @Override
    public final void I(float f, int i) {
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
