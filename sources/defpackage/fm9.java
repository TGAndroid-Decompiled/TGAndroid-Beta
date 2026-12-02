package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class fm9 extends Drawable {
    public final Context a;
    public final Drawable b;
    public Drawable c;
    public int d;
    public int e;
    public Drawable f;
    public boolean g;

    public fm9(Context context, int i) {
        Drawable e = z00.e(context, i);
        this.d = xtb.d6;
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
        drawable.setBounds(cq1.A(2, centerX, drawable), cq1.y(2, centerY, drawable), cq1.w(2, centerX, drawable), cq1.i(2, centerY, drawable));
        drawable.draw(canvas);
        if (this.g) {
            int M = ol.M(9.0f) + centerX;
            int M2 = ol.M(9.0f) + centerY;
            int w0 = xtb.w0(null, this.d, false);
            Drawable drawable2 = this.c;
            Context context = this.a;
            if (drawable2 == null) {
                Drawable e = z00.e(context, 2131232777);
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
                this.f = z00.e(context, 2131232776);
            }
            this.c.setBounds(M - ol.M(9.0f), M2 - ol.M(9.0f), ol.M(9.0f) + M, ol.M(9.0f) + M2);
            this.c.draw(canvas);
            this.f.setBounds(M - ol.M(9.0f), M2 - ol.M(9.0f), ol.M(9.0f) + M, ol.M(9.0f) + M2);
            this.f.draw(canvas);
        }
    }

    @Override
    public final int getIntrinsicHeight() {
        return Math.max(ol.M(38.0f), this.b.getIntrinsicHeight());
    }

    @Override
    public final int getIntrinsicWidth() {
        return Math.max(ol.M(38.0f), this.b.getIntrinsicWidth());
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
