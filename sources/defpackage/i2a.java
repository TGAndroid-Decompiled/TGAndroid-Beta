package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
public final class i2a extends Drawable {
    public int a = 255;
    public final yb6 b;
    public final int[] c;
    public final vd2 d;
    public final int[] e;
    public final Bitmap f;
    public final RectF g;
    public final Paint h;
    public final Paint i;
    public final StaticLayout j;

    public i2a(yb6 yb6Var, int[] iArr, vd2 vd2Var, int[] iArr2, Bitmap bitmap, RectF rectF, Paint paint, Paint paint2, StaticLayout staticLayout) {
        this.b = yb6Var;
        this.c = iArr;
        this.d = vd2Var;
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
        CornerPathEffect cornerPathEffect = yb6.w;
        rectF.left = f - (bm.M(5.0f) / 2.0f);
        canvas.save();
        canvas.saveLayerAlpha(rectF, this.a, 31);
        int[] iArr = this.c;
        canvas.translate(iArr[0], iArr[1]);
        yb6 yb6Var = this.b;
        vd2 vd2Var = this.d;
        if (vd2Var != null && vd2Var.K0()) {
            n97 n97Var = vd2Var.N6;
            if (n97Var != null && n97Var.c != null) {
                canvas.save();
                vd2Var.setBackgroundTopY(true);
                canvas.translate(0.0f, -vd2Var.N6.r);
                canvas.drawPaint(vd2Var.N6.c);
                canvas.restore();
            } else {
                canvas.translate(-iArr[0], -iArr[1]);
                int[] iArr2 = this.e;
                canvas.translate(iArr2[0], vd2Var.getPaddingTop() + iArr2[1]);
                vd2Var.L0(canvas, true, false);
                canvas.translate(-iArr2[0], (-iArr2[1]) - vd2Var.getPaddingTop());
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
            canvas.drawPath(yb6Var, this.i);
        }
        canvas.clipPath(yb6Var);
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
