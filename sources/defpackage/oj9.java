package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class oj9 extends Drawable {
    public final Context a;
    public final Drawable b;
    public Drawable c;
    public int d;
    public int e;
    public Drawable f;
    public boolean g;

    public oj9(Context context, int i) {
        Drawable e = b10.e(context, i);
        this.d = brb.d6;
        this.g = true;
        this.a = context;
        this.b = e;
    }

    public final void a(boolean z) {
        if (this.g == z) {
            return;
        }
        this.g = z;
        invalidateSelf();
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int centerX = bounds.centerX();
        int centerY = bounds.centerY();
        Drawable drawable = this.b;
        drawable.setBounds(bq1.A(2, centerX, drawable), bq1.y(2, centerY, drawable), bq1.w(2, centerX, drawable), bq1.i(2, centerY, drawable));
        drawable.draw(canvas);
        if (this.g) {
            int L = hm.L(9.0f) + centerX;
            int L2 = hm.L(9.0f) + centerY;
            int w0 = brb.w0(null, this.d, false);
            Drawable drawable2 = this.c;
            Context context = this.a;
            if (drawable2 == null) {
                Drawable e = b10.e(context, 2131232774);
                this.c = e;
                this.e = w0;
                e.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
            }
            if (w0 != this.e) {
                Drawable drawable3 = this.c;
                this.e = w0;
                drawable3.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
            }
            if (this.f == null) {
                this.f = b10.e(context, 2131232773);
            }
            this.c.setBounds(L - hm.L(9.0f), L2 - hm.L(9.0f), hm.L(9.0f) + L, hm.L(9.0f) + L2);
            this.c.draw(canvas);
            this.f.setBounds(L - hm.L(9.0f), L2 - hm.L(9.0f), hm.L(9.0f) + L, hm.L(9.0f) + L2);
            this.f.draw(canvas);
        }
    }

    @Override
    public final int getIntrinsicHeight() {
        return Math.max(hm.L(38.0f), this.b.getIntrinsicHeight());
    }

    @Override
    public final int getIntrinsicWidth() {
        return Math.max(hm.L(38.0f), this.b.getIntrinsicWidth());
    }

    @Override
    public final int getOpacity() {
        return this.b.getOpacity();
    }

    @Override
    public final void setAlpha(int i) {
        this.b.setAlpha(i);
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        this.b.setColorFilter(colorFilter);
    }
}
