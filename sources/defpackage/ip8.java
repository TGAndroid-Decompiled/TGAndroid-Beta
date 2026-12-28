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
public final class ip8 extends xp8 implements kc4 {
    public final fo0 d;
    public final int[] e;
    public final Drawable f;
    public final TextPaint h;
    public StaticLayout n;
    public int r;
    public int s;

    public ip8(Context context, wie wieVar) {
        super(wieVar);
        this.d = new fo0(0, this, h63.h, 320L, false);
        this.e = new int[]{16842910, 16842919};
        this.f = h50.e(context, 2131232519);
        this.h = new TextPaint(aje.J2);
        int u0 = aje.u0(aje.c6, wieVar);
        if (this.b != u0) {
            aje.G1(this.a, u0, false);
            this.b = u0;
        }
        b();
        c();
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        b();
        c();
        invalidateSelf();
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
        ru3.b(canvas, this.f, 1.0f - this.d.e);
        if (this.n != null) {
            canvas.save();
            canvas.translate(nm.M(44.0f) + bounds.left, nm.M(13.66f) + bounds.top);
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
        float M = nm.M(22.33f) + rect.left;
        nm.M(27.0f);
        ru3.d(this.f, M, exactCenterY, 17);
        int width = rect.width() - nm.M(56.0f);
        if (this.n != null && this.r == width) {
            return;
        }
        this.r = width;
        this.n = new StaticLayout(ki6.M0(2131746748, null), this.h, width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
    }

    @Override
    public final void a0(float f, int i) {
    }
}
