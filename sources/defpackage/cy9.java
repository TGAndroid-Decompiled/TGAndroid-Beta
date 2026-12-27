package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class cy9 extends Drawable {
    public final Context a;
    public final Drawable b;
    public Drawable c;
    public int d;
    public int e;
    public Drawable f;
    public boolean g;

    public cy9(Context context, int i) {
        Drawable e = w50.e(context, i);
        this.d = ord.X5;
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
        drawable.setBounds(xr1.z(2, centerX, drawable), xr1.y(2, centerY, drawable), xr1.w(2, centerX, drawable), xr1.j(2, centerY, drawable));
        drawable.draw(canvas);
        if (this.g) {
            int M = an.M(9.0f) + centerX;
            int M2 = an.M(9.0f) + centerY;
            int v0 = ord.v0(null, this.d, false);
            Drawable drawable2 = this.c;
            Context context = this.a;
            if (drawable2 == null) {
                Drawable e = w50.e(context, 2131232789);
                this.c = e;
                this.e = v0;
                e.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            if (v0 != this.e) {
                Drawable drawable3 = this.c;
                this.e = v0;
                drawable3.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            if (this.f == null) {
                this.f = w50.e(context, 2131232788);
            }
            this.c.setBounds(M - an.M(9.0f), M2 - an.M(9.0f), an.M(9.0f) + M, an.M(9.0f) + M2);
            this.c.draw(canvas);
            this.f.setBounds(M - an.M(9.0f), M2 - an.M(9.0f), an.M(9.0f) + M, an.M(9.0f) + M2);
            this.f.draw(canvas);
        }
    }

    @Override
    public final int getIntrinsicHeight() {
        return Math.max(an.M(38.0f), this.b.getIntrinsicHeight());
    }

    @Override
    public final int getIntrinsicWidth() {
        return Math.max(an.M(38.0f), this.b.getIntrinsicWidth());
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
