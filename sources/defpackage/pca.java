package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
public final class pca extends Drawable {
    public int a = 255;
    public final lj6 b;
    public final int[] c;
    public final eg2 d;
    public final int[] e;
    public final Bitmap f;
    public final RectF g;
    public final Paint h;
    public final Paint i;
    public final StaticLayout j;

    public pca(lj6 lj6Var, int[] iArr, eg2 eg2Var, int[] iArr2, Bitmap bitmap, RectF rectF, Paint paint, Paint paint2, StaticLayout staticLayout) {
        this.b = lj6Var;
        this.c = iArr;
        this.d = eg2Var;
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
        CornerPathEffect cornerPathEffect = lj6.w;
        rectF.left = f - (cn.M(5.0f) / 2.0f);
        canvas.save();
        canvas.saveLayerAlpha(rectF, this.a, 31);
        int[] iArr = this.c;
        canvas.translate(iArr[0], iArr[1]);
        lj6 lj6Var = this.b;
        eg2 eg2Var = this.d;
        if (eg2Var != null && eg2Var.M0()) {
            fh7 fh7Var = eg2Var.T6;
            if (fh7Var != null && fh7Var.c != null) {
                canvas.save();
                eg2Var.setBackgroundTopY(true);
                canvas.translate(0.0f, -eg2Var.T6.r);
                canvas.drawPaint(eg2Var.T6.c);
                canvas.restore();
            } else {
                canvas.translate(-iArr[0], -iArr[1]);
                int[] iArr2 = this.e;
                canvas.translate(iArr2[0], eg2Var.getPaddingTop() + iArr2[1]);
                eg2Var.N0(canvas, true, false);
                canvas.translate(-iArr2[0], (-iArr2[1]) - eg2Var.getPaddingTop());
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
            canvas.drawPath(lj6Var, this.i);
        }
        canvas.clipPath(lj6Var);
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
