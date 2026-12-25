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
public final class fx8 extends ax8 implements Drawable.Callback, fg4 {
    public final String b;
    public final Drawable d;
    public final rm2 f;
    public zw8 h;
    public TLRPC.WebPage n;
    public final ep0 r;
    public final ep0 s;
    public final lr c = new lr((byte) 12, false);
    public final Paint e = new Paint(1);

    public fx8(String str) {
        rm2 rm2Var = new rm2(-1);
        this.f = rm2Var;
        k93 k93Var = k93.h;
        this.r = new ep0(0, this, k93Var, 320L, false);
        this.s = new ep0(0, this, k93Var, 320L, false);
        this.b = str;
        this.a.p0(cn.M(7.0f));
        this.d = y50.e(a.b, 2131231758);
        rm2Var.setCallback(this);
        rm2Var.b(d7c.v0(null, d7c.i7, false));
        rm2Var.a = cn.M(15.0f);
    }

    @Override
    public final void a(View view) {
        super.a(view);
        this.h = (zw8) view;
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
        rm2 rm2Var = this.f;
        rm2Var.setBounds(0, 0, i, i2);
        int v0 = d7c.v0(null, d7c.U6, false);
        ep0 ep0Var = this.s;
        int f3 = mr2.f(ep0Var.e, v0, 1073741824);
        Paint paint = this.e;
        paint.setColor(f3);
        canvas.drawRoundRect(0.0f, 0.0f, f, f2, cn.M(7.0f), cn.M(7.0f), paint);
        int f4 = mr2.f(ep0Var.e, d7c.v0(null, d7c.i7, false), -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        lr lrVar = this.c;
        lrVar.getClass();
        PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) lrVar.c;
        if (porterDuffColorFilter == null || lrVar.b != f4 || ((PorterDuff.Mode) lrVar.d) != mode) {
            porterDuffColorFilter = new PorterDuffColorFilter(f4, mode);
            lrVar.c = porterDuffColorFilter;
            lrVar.b = f4;
            lrVar.d = mode;
        }
        Drawable drawable = this.d;
        drawable.setColorFilter(porterDuffColorFilter);
        wx3.e(this.d, f / 2.0f, f2 / 2.0f, cn.M(24.0f), cn.M(24.0f), 17);
        ep0 ep0Var2 = this.r;
        wx3.b(canvas, drawable, 1.0f - ep0Var2.e);
        wx3.b(canvas, rm2Var, ep0Var2.e);
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        zw8 zw8Var = this.h;
        if (zw8Var != null) {
            zw8Var.invalidate();
        }
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        zw8 zw8Var = this.h;
        if (zw8Var != null) {
            zw8Var.invalidate();
        }
    }

    @Override
    public final void u0(float f, int i) {
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }
}
