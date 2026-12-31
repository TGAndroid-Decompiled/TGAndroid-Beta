package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
public final class my9 extends Drawable {
    public int a = 255;
    public final q96 b;
    public final int[] c;
    public final hc2 d;
    public final int[] e;
    public final Bitmap f;
    public final RectF g;
    public final Paint h;
    public final Paint i;
    public final StaticLayout j;

    public my9(q96 q96Var, int[] iArr, hc2 hc2Var, int[] iArr2, Bitmap bitmap, RectF rectF, Paint paint, Paint paint2, StaticLayout staticLayout) {
        this.b = q96Var;
        this.c = iArr;
        this.d = hc2Var;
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
        RectF rectF = pm.P;
        rectF.set(getBounds());
        float f = rectF.left;
        CornerPathEffect cornerPathEffect = q96.w;
        rectF.left = f - (pm.M(5.0f) / 2.0f);
        canvas.save();
        canvas.saveLayerAlpha(rectF, this.a, 31);
        int[] iArr = this.c;
        canvas.translate(iArr[0], iArr[1]);
        q96 q96Var = this.b;
        hc2 hc2Var = this.d;
        if (hc2Var != null && hc2Var.M0()) {
            c77 c77Var = hc2Var.T6;
            if (c77Var != null && c77Var.c != null) {
                canvas.save();
                hc2Var.setBackgroundTopY(true);
                canvas.translate(0.0f, -hc2Var.T6.r);
                canvas.drawPaint(hc2Var.T6.c);
                canvas.restore();
            } else {
                canvas.translate(-iArr[0], -iArr[1]);
                int[] iArr2 = this.e;
                canvas.translate(iArr2[0], hc2Var.getPaddingTop() + iArr2[1]);
                hc2Var.N0(canvas, true, false);
                canvas.translate(-iArr2[0], (-iArr2[1]) - hc2Var.getPaddingTop());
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
            canvas.drawPath(q96Var, this.i);
        }
        canvas.clipPath(q96Var);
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
