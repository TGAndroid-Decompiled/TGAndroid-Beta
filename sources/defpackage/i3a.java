package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
public final class i3a extends Drawable {
    public int a = 255;
    public final vc6 b;
    public final int[] c;
    public final yd2 d;
    public final int[] e;
    public final Bitmap f;
    public final RectF g;
    public final Paint h;
    public final Paint i;
    public final StaticLayout j;

    public i3a(vc6 vc6Var, int[] iArr, yd2 yd2Var, int[] iArr2, Bitmap bitmap, RectF rectF, Paint paint, Paint paint2, StaticLayout staticLayout) {
        this.b = vc6Var;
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
        CornerPathEffect cornerPathEffect = vc6.w;
        rectF.left = f - (bm.M(5.0f) / 2.0f);
        canvas.save();
        canvas.saveLayerAlpha(rectF, this.a, 31);
        int[] iArr = this.c;
        canvas.translate(iArr[0], iArr[1]);
        vc6 vc6Var = this.b;
        yd2 yd2Var = this.d;
        if (yd2Var != null && yd2Var.K0()) {
            z97 z97Var = yd2Var.Q6;
            if (z97Var != null && z97Var.c != null) {
                canvas.save();
                yd2Var.setBackgroundTopY(true);
                canvas.translate(0.0f, -yd2Var.Q6.r);
                canvas.drawPaint(yd2Var.Q6.c);
                canvas.restore();
            } else {
                canvas.translate(-iArr[0], -iArr[1]);
                int[] iArr2 = this.e;
                canvas.translate(iArr2[0], yd2Var.getPaddingTop() + iArr2[1]);
                yd2Var.L0(canvas, true, false);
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
            canvas.drawPath(vc6Var, this.i);
        }
        canvas.clipPath(vc6Var);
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
