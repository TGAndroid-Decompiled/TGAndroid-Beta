package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
public final class f5a extends Drawable {
    public int a = 255;
    public final kd6 b;
    public final int[] c;
    public final yd2 d;
    public final int[] e;
    public final Bitmap f;
    public final RectF g;
    public final Paint h;
    public final Paint i;
    public final StaticLayout j;

    public f5a(kd6 kd6Var, int[] iArr, yd2 yd2Var, int[] iArr2, Bitmap bitmap, RectF rectF, Paint paint, Paint paint2, StaticLayout staticLayout) {
        this.b = kd6Var;
        this.c = iArr;
        this.d = yd2Var;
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
        RectF rectF = bm.P;
        rectF.set(getBounds());
        float f = rectF.left;
        CornerPathEffect cornerPathEffect = kd6.w;
        rectF.left = f - (bm.M(5.0f) / 2.0f);
        canvas.save();
        canvas.saveLayerAlpha(rectF, this.a, 31);
        int[] iArr = this.c;
        canvas.translate(iArr[0], iArr[1]);
        kd6 kd6Var = this.b;
        yd2 yd2Var = this.d;
        if (yd2Var != null && yd2Var.L0()) {
            eb7 eb7Var = yd2Var.Q6;
            if (eb7Var != null && eb7Var.c != null) {
                canvas.save();
                yd2Var.setBackgroundTopY(true);
                canvas.translate(0.0f, -yd2Var.Q6.r);
                canvas.drawPaint(yd2Var.Q6.c);
                canvas.restore();
            } else {
                canvas.translate(-iArr[0], -iArr[1]);
                int[] iArr2 = this.e;
                canvas.translate(iArr2[0], yd2Var.getPaddingTop() + iArr2[1]);
                yd2Var.M0(canvas, true, false);
                canvas.translate(-iArr2[0], (-iArr2[1]) - yd2Var.getPaddingTop());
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
            canvas.drawPath(kd6Var, this.i);
        }
        canvas.clipPath(kd6Var);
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
