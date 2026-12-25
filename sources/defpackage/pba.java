package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
public final class pba extends Drawable {
    public int a = 255;
    public final jj6 b;
    public final int[] c;
    public final dg2 d;
    public final int[] e;
    public final Bitmap f;
    public final RectF g;
    public final Paint h;
    public final Paint i;
    public final StaticLayout j;

    public pba(jj6 jj6Var, int[] iArr, dg2 dg2Var, int[] iArr2, Bitmap bitmap, RectF rectF, Paint paint, Paint paint2, StaticLayout staticLayout) {
        this.b = jj6Var;
        this.c = iArr;
        this.d = dg2Var;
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
        RectF rectF = cn.P;
        rectF.set(getBounds());
        float f = rectF.left;
        CornerPathEffect cornerPathEffect = jj6.w;
        rectF.left = f - (cn.M(5.0f) / 2.0f);
        canvas.save();
        canvas.saveLayerAlpha(rectF, this.a, 31);
        int[] iArr = this.c;
        canvas.translate(iArr[0], iArr[1]);
        jj6 jj6Var = this.b;
        dg2 dg2Var = this.d;
        if (dg2Var != null && dg2Var.M0()) {
            qg7 qg7Var = dg2Var.T6;
            if (qg7Var != null && qg7Var.c != null) {
                canvas.save();
                dg2Var.setBackgroundTopY(true);
                canvas.translate(0.0f, -dg2Var.T6.r);
                canvas.drawPaint(dg2Var.T6.c);
                canvas.restore();
            } else {
                canvas.translate(-iArr[0], -iArr[1]);
                int[] iArr2 = this.e;
                canvas.translate(iArr2[0], dg2Var.getPaddingTop() + iArr2[1]);
                dg2Var.N0(canvas, true, false);
                canvas.translate(-iArr2[0], (-iArr2[1]) - dg2Var.getPaddingTop());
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
            canvas.drawPath(jj6Var, this.i);
        }
        canvas.clipPath(jj6Var);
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
