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
public final class qn8 extends fo8 implements wa4 {
    public final in0 d;
    public final int[] e;
    public final Drawable f;
    public final TextPaint h;
    public StaticLayout n;
    public int r;
    public int s;

    public qn8(Context context, nvb nvbVar) {
        super(nvbVar);
        this.d = new in0(0, this, n63.h, 320L, false);
        this.e = new int[]{16842910, 16842919};
        this.f = f10.e(context, 2131232512);
        this.h = new TextPaint(svb.P2);
        int w0 = svb.w0(svb.i6, nvbVar);
        if (this.b != w0) {
            svb.H1(this.a, w0, false);
            this.b = w0;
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
        it3.b(canvas, this.f, 1.0f - this.d.e);
        if (this.n != null) {
            canvas.save();
            canvas.translate(ul.M(44.0f) + bounds.left, ul.M(13.66f) + bounds.top);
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
        float M = ul.M(22.33f) + rect.left;
        ul.M(27.0f);
        it3.d(this.f, M, exactCenterY, 17);
        int width = rect.width() - ul.M(56.0f);
        if (this.n != null && this.r == width) {
            return;
        }
        this.r = width;
        this.n = new StaticLayout(fg6.M0(2131746859, null), this.h, width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        b();
        c();
        invalidateSelf();
    }

    @Override
    public final void J(float f, int i) {
    }
}
