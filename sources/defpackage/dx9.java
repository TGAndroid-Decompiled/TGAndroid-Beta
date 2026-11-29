package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
public final class dx9 extends Drawable {
    public int a = 255;
    public final d86 b;
    public final int[] c;
    public final bd2 d;
    public final int[] e;
    public final Bitmap f;
    public final RectF g;
    public final Paint h;
    public final Paint i;
    public final StaticLayout j;

    public dx9(d86 d86Var, int[] iArr, bd2 bd2Var, int[] iArr2, Bitmap bitmap, RectF rectF, Paint paint, Paint paint2, StaticLayout staticLayout) {
        this.b = d86Var;
        this.c = iArr;
        this.d = bd2Var;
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
        RectF rectF = hm.P;
        rectF.set(getBounds());
        float f = rectF.left;
        CornerPathEffect cornerPathEffect = d86.w;
        rectF.left = f - (hm.L(5.0f) / 2.0f);
        canvas.save();
        canvas.saveLayerAlpha(rectF, this.a, 31);
        int[] iArr = this.c;
        canvas.translate(iArr[0], iArr[1]);
        d86 d86Var = this.b;
        bd2 bd2Var = this.d;
        if (bd2Var != null && bd2Var.L0()) {
            s57 s57Var = bd2Var.L6;
            if (s57Var != null && s57Var.c != null) {
                canvas.save();
                bd2Var.setBackgroundTopY(true);
                canvas.translate(0.0f, -bd2Var.L6.r);
                canvas.drawPaint(bd2Var.L6.c);
                canvas.restore();
            } else {
                canvas.translate(-iArr[0], -iArr[1]);
                int[] iArr2 = this.e;
                canvas.translate(iArr2[0], bd2Var.getPaddingTop() + iArr2[1]);
                bd2Var.M0(canvas, true, false);
                canvas.translate(-iArr2[0], (-iArr2[1]) - bd2Var.getPaddingTop());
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
            canvas.drawPath(d86Var, this.i);
        }
        canvas.clipPath(d86Var);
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
