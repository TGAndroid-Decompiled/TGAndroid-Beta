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
public final class fp8 extends ap8 implements Drawable.Callback, ab4 {
    public final String b;
    public final Drawable d;
    public final bk2 f;
    public zo8 h;
    public TLRPC.WebPage n;
    public final nn0 r;
    public final nn0 s;
    public final jq c = new jq((byte) 11, false);
    public final Paint e = new Paint(1);

    public fp8(String str) {
        bk2 bk2Var = new bk2(-1);
        this.f = bk2Var;
        t63 t63Var = t63.h;
        this.r = new nn0(0, this, t63Var, 320L, false);
        this.s = new nn0(0, this, t63Var, 320L, false);
        this.b = str;
        this.a.q0(bm.M(7.0f));
        this.d = k10.e(a.b, 2131231753);
        bk2Var.setCallback(this);
        bk2Var.b(nwb.x0(null, nwb.o7, false));
        bk2Var.a = bm.M(15.0f);
    }

    @Override
    public final void a(View view) {
        super.a(view);
        this.h = (zo8) view;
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
        int x0 = nwb.x0(null, nwb.a7, false);
        nn0 nn0Var = this.s;
        int f3 = vo2.f(nn0Var.e, x0, 1073741824);
        Paint paint = this.e;
        paint.setColor(f3);
        canvas.drawRoundRect(0.0f, 0.0f, f, f2, bm.M(7.0f), bm.M(7.0f), paint);
        int f4 = vo2.f(nn0Var.e, nwb.x0(null, nwb.o7, false), -1);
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
        mt3.e(this.d, f / 2.0f, f2 / 2.0f, bm.M(24.0f), bm.M(24.0f), 17);
        nn0 nn0Var2 = this.r;
        mt3.b(canvas, drawable, 1.0f - nn0Var2.e);
        mt3.b(canvas, bk2Var, nn0Var2.e);
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        zo8 zo8Var = this.h;
        if (zo8Var != null) {
            zo8Var.invalidate();
        }
    }

    @Override
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        zo8 zo8Var = this.h;
        if (zo8Var != null) {
            zo8Var.invalidate();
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
