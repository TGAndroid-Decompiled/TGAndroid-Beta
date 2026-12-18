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
public final class kw8 extends zw8 implements df4 {
    public final fo0 d;
    public final int[] e;
    public final Drawable f;
    public final TextPaint h;
    public StaticLayout n;
    public int r;
    public int s;

    public kw8(Context context, f6c f6cVar) {
        super(f6cVar);
        this.d = new fo0(0, this, i83.h, 320L, false);
        this.e = new int[]{16842910, 16842919};
        this.f = y40.e(context, 2131232518);
        this.h = new TextPaint(j6c.J2);
        int u0 = j6c.u0(j6c.c6, f6cVar);
        if (this.b != u0) {
            j6c.F1(this.a, u0, false);
            this.b = u0;
        }
        b();
        c();
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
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
        rw3.b(canvas, this.f, 1.0f - this.d.e);
        if (this.n != null) {
            canvas.save();
            canvas.translate(cm.M(44.0f) + bounds.left, cm.M(13.66f) + bounds.top);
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
        float M = cm.M(22.33f) + rect.left;
        cm.M(27.0f);
        rw3.d(this.f, M, exactCenterY, 17);
        int width = rect.width() - cm.M(56.0f);
        if (this.n != null && this.r == width) {
            return;
        }
        this.r = width;
        this.n = new StaticLayout(on6.M0(2131746790, null), this.h, width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
    }

    @Override
    public final void z0(float f, int i) {
    }
}
