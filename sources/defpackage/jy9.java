package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class jy9 extends Drawable {
    public final Context a;
    public final Drawable b;
    public Drawable c;
    public int d;
    public int e;
    public Drawable f;
    public boolean g;

    public jy9(Context context, int i) {
        Drawable e = y50.e(context, i);
        this.d = l8c.X5;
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
        drawable.setBounds(ds1.z(2, centerX, drawable), ds1.y(2, centerY, drawable), ds1.w(2, centerX, drawable), ds1.j(2, centerY, drawable));
        drawable.draw(canvas);
        if (this.g) {
            int M = cn.M(9.0f) + centerX;
            int M2 = cn.M(9.0f) + centerY;
            int v0 = l8c.v0(null, this.d, false);
            Drawable drawable2 = this.c;
            Context context = this.a;
            if (drawable2 == null) {
                Drawable e = y50.e(context, 2131232789);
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
                this.f = y50.e(context, 2131232788);
            }
            this.c.setBounds(M - cn.M(9.0f), M2 - cn.M(9.0f), cn.M(9.0f) + M, cn.M(9.0f) + M2);
            this.c.draw(canvas);
            this.f.setBounds(M - cn.M(9.0f), M2 - cn.M(9.0f), cn.M(9.0f) + M, cn.M(9.0f) + M2);
            this.f.draw(canvas);
        }
    }

    @Override
    public final int getIntrinsicHeight() {
        return Math.max(cn.M(38.0f), this.b.getIntrinsicHeight());
    }

    @Override
    public final int getIntrinsicWidth() {
        return Math.max(cn.M(38.0f), this.b.getIntrinsicWidth());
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
