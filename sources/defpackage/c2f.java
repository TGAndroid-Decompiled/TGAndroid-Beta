package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class c2f extends Drawable {
    public int a = 255;
    public final Paint b;
    public final int c;
    public final e2f d;

    public c2f(e2f e2fVar, Paint paint, int i) {
        this.d = e2fVar;
        this.b = paint;
        this.c = i;
    }

    @Override
    public final void draw(Canvas canvas) {
        int i = yle.A8;
        h2f h2fVar = this.d.r;
        String[] strArr = h2f.d2;
        int q1 = yle.q1(this.a / 255.0f, yle.u0(i, h2fVar.K0));
        Paint paint = this.b;
        paint.setColor(q1);
        Rect bounds = getBounds();
        int M = nm.M(8.0f);
        float f = this.c;
        canvas.drawRoundRect(bounds.left + M, bounds.top + M, bounds.right - M, bounds.bottom - M, f, f, paint);
    }

    @Override
    public final int getOpacity() {
        return -3;
    }

    @Override
    public final boolean getPadding(Rect rect) {
        rect.set(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        return true;
    }

    @Override
    public final void setAlpha(int i) {
        this.a = i;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
