package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
public final class c1a extends Drawable {
    public int a = 255;
    public final oa6 b;
    public final int[] c;
    public final ld2 d;
    public final int[] e;
    public final Bitmap f;
    public final RectF g;
    public final Paint h;
    public final Paint i;
    public final StaticLayout j;

    public c1a(oa6 oa6Var, int[] iArr, ld2 ld2Var, int[] iArr2, Bitmap bitmap, RectF rectF, Paint paint, Paint paint2, StaticLayout staticLayout) {
        this.b = oa6Var;
        this.c = iArr;
        this.d = ld2Var;
        this.e = iArr2;
        this.f = bitmap;
        this.g = rectF;
        this.h = paint;
        this.i = paint2;
        this.j = staticLayout;
    }

    @Override
    public final void draw(Canvas canvas) {
        if (this.a <= 0) {
            return;
        }
        RectF rectF = pl.P;
        rectF.set(getBounds());
        float f = rectF.left;
        CornerPathEffect cornerPathEffect = oa6.w;
        rectF.left = f - (pl.M(5.0f) / 2.0f);
        canvas.save();
        canvas.saveLayerAlpha(rectF, this.a, 31);
        int[] iArr = this.c;
        canvas.translate(iArr[0], iArr[1]);
        oa6 oa6Var = this.b;
        ld2 ld2Var = this.d;
        if (ld2Var != null && ld2Var.L0()) {
            d87 d87Var = ld2Var.O6;
            if (d87Var != null && d87Var.c != null) {
                canvas.save();
                ld2Var.setBackgroundTopY(true);
                canvas.translate(0.0f, -ld2Var.O6.r);
                canvas.drawPaint(ld2Var.O6.c);
                canvas.restore();
            } else {
                canvas.translate(-iArr[0], -iArr[1]);
                int[] iArr2 = this.e;
                canvas.translate(iArr2[0], ld2Var.getPaddingTop() + iArr2[1]);
                ld2Var.M0(canvas, true, false);
                canvas.translate(-iArr2[0], (-iArr2[1]) - ld2Var.getPaddingTop());
                canvas.translate(iArr[0], iArr[1]);
            }
            Bitmap bitmap = this.f;
            if (bitmap != null) {
                canvas.save();
                RectF rectF2 = this.g;
                canvas.drawBitmap(bitmap, rectF2.left, rectF2.top, this.h);
                canvas.restore();
            }
        } else {
            canvas.drawPath(oa6Var, this.i);
        }
        canvas.clipPath(oa6Var);
        this.j.draw(canvas);
        canvas.restore();
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
        this.a = i;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
