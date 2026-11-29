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
public final class ij8 extends xj8 implements v94 {
    public final fn0 d;
    public final int[] e;
    public final Drawable f;
    public final TextPaint h;
    public StaticLayout n;
    public int r;
    public int s;

    public ij8(Context context, wqb wqbVar) {
        super(wqbVar);
        this.d = new fn0(0, this, r53.h, 320L, false);
        this.e = new int[]{16842910, 16842919};
        this.f = b10.e(context, 2131232505);
        this.h = new TextPaint(brb.P2);
        int v0 = brb.v0(brb.i6, wqbVar);
        if (this.b != v0) {
            brb.F1(this.a, v0, false);
            this.b = v0;
        }
        b();
        c();
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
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
        is3.b(canvas, this.f, 1.0f - this.d.e);
        if (this.n != null) {
            canvas.save();
            canvas.translate(hm.L(44.0f) + bounds.left, hm.L(13.66f) + bounds.top);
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
        float L = hm.L(22.33f) + rect.left;
        hm.L(27.0f);
        is3.d(this.f, L, exactCenterY, 17);
        int width = rect.width() - hm.L(56.0f);
        if (this.n != null && this.r == width) {
            return;
        }
        this.r = width;
        this.n = new StaticLayout(nd6.M0(2131746879, null), this.h, width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
    }

    @Override
    public final void X(float f, int i) {
    }
}
