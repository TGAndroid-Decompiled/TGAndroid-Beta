package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
public final class bba extends Drawable {
    public int a = 255;
    public final ci6 b;
    public final int[] c;
    public final bf2 d;
    public final int[] e;
    public final Bitmap f;
    public final RectF g;
    public final Paint h;
    public final Paint i;
    public final StaticLayout j;

    public bba(ci6 ci6Var, int[] iArr, bf2 bf2Var, int[] iArr2, Bitmap bitmap, RectF rectF, Paint paint, Paint paint2, StaticLayout staticLayout) {
        this.b = ci6Var;
        this.c = iArr;
        this.d = bf2Var;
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
        RectF rectF = cm.P;
        rectF.set(getBounds());
        float f = rectF.left;
        CornerPathEffect cornerPathEffect = ci6.w;
        rectF.left = f - (cm.M(5.0f) / 2.0f);
        canvas.save();
        canvas.saveLayerAlpha(rectF, this.a, 31);
        int[] iArr = this.c;
        canvas.translate(iArr[0], iArr[1]);
        ci6 ci6Var = this.b;
        bf2 bf2Var = this.d;
        if (bf2Var != null && bf2Var.K0()) {
            sf7 sf7Var = bf2Var.T6;
            if (sf7Var != null && sf7Var.c != null) {
                canvas.save();
                bf2Var.setBackgroundTopY(true);
                canvas.translate(0.0f, -bf2Var.T6.r);
                canvas.drawPaint(bf2Var.T6.c);
                canvas.restore();
            } else {
                canvas.translate(-iArr[0], -iArr[1]);
                int[] iArr2 = this.e;
                canvas.translate(iArr2[0], bf2Var.getPaddingTop() + iArr2[1]);
                bf2Var.L0(canvas, true, false);
                canvas.translate(-iArr2[0], (-iArr2[1]) - bf2Var.getPaddingTop());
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
            canvas.drawPath(ci6Var, this.i);
        }
        canvas.clipPath(ci6Var);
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
