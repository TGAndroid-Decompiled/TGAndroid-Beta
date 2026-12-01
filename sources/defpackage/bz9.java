package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
public final class bz9 extends Drawable {
    public int a = 255;
    public final j96 b;
    public final int[] c;
    public final yc2 d;
    public final int[] e;
    public final Bitmap f;
    public final RectF g;
    public final Paint h;
    public final Paint i;
    public final StaticLayout j;

    public bz9(j96 j96Var, int[] iArr, yc2 yc2Var, int[] iArr2, Bitmap bitmap, RectF rectF, Paint paint, Paint paint2, StaticLayout staticLayout) {
        this.b = j96Var;
        this.c = iArr;
        this.d = yc2Var;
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
        RectF rectF = gl.P;
        rectF.set(getBounds());
        float f = rectF.left;
        CornerPathEffect cornerPathEffect = j96.w;
        rectF.left = f - (gl.M(5.0f) / 2.0f);
        canvas.save();
        canvas.saveLayerAlpha(rectF, this.a, 31);
        int[] iArr = this.c;
        canvas.translate(iArr[0], iArr[1]);
        j96 j96Var = this.b;
        yc2 yc2Var = this.d;
        if (yc2Var != null && yc2Var.L0()) {
            y67 y67Var = yc2Var.L6;
            if (y67Var != null && y67Var.c != null) {
                canvas.save();
                yc2Var.setBackgroundTopY(true);
                canvas.translate(0.0f, -yc2Var.L6.r);
                canvas.drawPaint(yc2Var.L6.c);
                canvas.restore();
            } else {
                canvas.translate(-iArr[0], -iArr[1]);
                int[] iArr2 = this.e;
                canvas.translate(iArr2[0], yc2Var.getPaddingTop() + iArr2[1]);
                yc2Var.M0(canvas, true, false);
                canvas.translate(-iArr2[0], (-iArr2[1]) - yc2Var.getPaddingTop());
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
            canvas.drawPath(j96Var, this.i);
        }
        canvas.clipPath(j96Var);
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
