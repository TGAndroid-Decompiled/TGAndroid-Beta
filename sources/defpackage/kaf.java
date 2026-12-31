package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class kaf extends Drawable {
    public int a = 255;
    public final Paint b;
    public final int c;
    public final maf d;

    public kaf(maf mafVar, Paint paint, int i) {
        this.d = mafVar;
        this.b = paint;
        this.c = i;
    }

    @Override
    public final void draw(Canvas canvas) {
        int i = ave.A8;
        paf pafVar = this.d.r;
        String[] strArr = paf.d2;
        int q1 = ave.q1(this.a / 255.0f, ave.u0(i, pafVar.K0));
        Paint paint = this.b;
        paint.setColor(q1);
        Rect bounds = getBounds();
        int M = pm.M(8.0f);
        float f = this.c;
        canvas.drawRoundRect(bounds.left + M, bounds.top + M, bounds.right - M, bounds.bottom - M, f, f, paint);
    }

    @Override
    public final int getOpacity() {
        return -3;
    }

    @Override
    public final boolean getPadding(Rect rect) {
        rect.set(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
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
