package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
public final class qp8 extends fq8 implements pb4 {
    public final on0 d;
    public final int[] e;
    public final Drawable f;
    public final TextPaint h;
    public StaticLayout n;
    public int r;
    public int s;

    public qp8(Context context, yxb yxbVar) {
        super(yxbVar);
        this.d = new on0(0, this, f73.h, 320L, false);
        this.e = new int[]{16842910, 16842919};
        this.f = o40.e(context, 2131232514);
        this.h = new TextPaint(cyb.J2);
        int u0 = cyb.u0(cyb.c6, yxbVar);
        if (this.b != u0) {
            cyb.F1(this.a, u0, false);
            this.b = u0;
        }
        b();
        c();
    }

    @Override
    public final void a(int i) {
        this.a.setAlpha(i);
        b();
        c();
    }

    public final void b() {
        Drawable drawable = this.f;
        drawable.setAlpha((int) ((1.0f - this.d.e) * this.c));
    }

    public final void c() {
        TextPaint textPaint = this.h;
        textPaint.setAlpha((int) ((1.0f - this.d.e) * this.c));
    }

    public final void d(boolean z, boolean z2) {
        this.d.a(z, z2);
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        this.a.draw(canvas);
        au3.b(canvas, this.f, 1.0f - this.d.e);
        if (this.n != null) {
            canvas.save();
            canvas.translate(bm.M(44.0f) + bounds.left, bm.M(13.66f) + bounds.top);
            this.n.draw(canvas);
            canvas.restore();
        }
    }

    public final void e(int i) {
        if (this.s != i) {
            this.s = i;
            this.h.setColor(i);
            this.f.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            c();
        }
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        float exactCenterY = rect.exactCenterY();
        float M = bm.M(22.33f) + rect.left;
        bm.M(27.0f);
        au3.d(this.f, M, exactCenterY, 17);
        int width = rect.width() - bm.M(56.0f);
        if (this.n != null && this.r == width) {
            return;
        }
        this.r = width;
        this.n = new StaticLayout(hi6.M0(2131746826, null), this.h, width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
    }

    @Override
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        b();
        c();
        invalidateSelf();
    }

    @Override
    public final void E(float f, int i) {
    }
}
