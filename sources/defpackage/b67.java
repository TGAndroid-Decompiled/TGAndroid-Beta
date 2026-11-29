package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
public final class b67 extends l54 {
    public final Paint n;
    private Path r;

    public b67(c67 c67Var, Context context) {
        super(c67Var, context);
        Paint paint = new Paint(1);
        this.n = paint;
        this.r = new Path();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    @Override
    public final int a(float f, float f2) {
        float L = hm.L(19.5f);
        float L2 = hm.L(1.0f) + L;
        float f3 = L2 * 2.0f;
        float measuredWidth = getMeasuredWidth() - f3;
        float measuredHeight = getMeasuredHeight() - f3;
        float f4 = (measuredHeight / 2.0f) + L2;
        if (f > L2 - L && f2 > f4 - L && f < L2 + L && f2 < f4 + L) {
            return 1;
        }
        float f5 = L2 + measuredWidth;
        if (f > f5 - L && f2 > f4 - L && f < f5 + L && f2 < f4 + L) {
            return 2;
        }
        if (f > L2 && f < measuredWidth && f2 > L2 && f2 < measuredHeight) {
            return 3;
        }
        return 0;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        super.onDraw(canvas);
        int saveCount = canvas.getSaveCount();
        float showAlpha = getShowAlpha();
        if (showAlpha <= 0.0f) {
            return;
        }
        if (showAlpha < 1.0f) {
            int i = (int) (showAlpha * 255.0f);
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), i, 31);
        } else {
            canvas2 = canvas;
        }
        float N = hm.N(5.66f);
        float L = hm.L(2.0f) + N + hm.L(15.0f);
        float f = L * 2.0f;
        float measuredWidth = getMeasuredWidth() - f;
        float measuredHeight = getMeasuredHeight() - f;
        RectF rectF = hm.P;
        float f2 = L + measuredWidth;
        float f3 = L + measuredHeight;
        rectF.set(L, L, f2, f3);
        float L2 = hm.L(12.0f);
        float min = Math.min(L2, measuredWidth / 2.0f);
        float f4 = measuredHeight / 2.0f;
        float min2 = Math.min(L2, f4);
        this.r.rewind();
        float f5 = min * 2.0f;
        float f6 = L + f5;
        float f7 = 2.0f * min2;
        float f8 = L + f7;
        rectF.set(L, L, f6, f8);
        this.r.arcTo(rectF, 180.0f, 90.0f);
        float f9 = f2 - f5;
        rectF.set(f9, L, f2, f8);
        this.r.arcTo(rectF, 270.0f, 90.0f);
        Path path = this.r;
        Paint paint = this.a;
        canvas2.drawPath(path, paint);
        this.r.rewind();
        float f10 = f3 - f7;
        rectF.set(L, f10, f6, f3);
        this.r.arcTo(rectF, 180.0f, -90.0f);
        rectF.set(f9, f10, f2, f3);
        this.r.arcTo(rectF, 90.0f, -90.0f);
        canvas2.drawPath(this.r, paint);
        float f11 = L + f4;
        Paint paint2 = this.c;
        canvas2.drawCircle(L, f11, N, paint2);
        Paint paint3 = this.b;
        canvas2.drawCircle(L, f11, (N - hm.L(1.0f)) + 1.0f, paint3);
        canvas2.drawCircle(f2, f11, N, paint2);
        canvas2.drawCircle(f2, f11, (N - hm.L(1.0f)) + 1.0f, paint3);
        canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        float f12 = L + min2;
        float f13 = f3 - min2;
        canvas.drawLine(L, f12, L, f13, paint);
        canvas.drawLine(f2, f12, f2, f13, paint);
        Paint paint4 = this.n;
        canvas.drawCircle(f2, f11, (hm.L(1.0f) + N) - 1.0f, paint4);
        canvas.drawCircle(L, f11, (N + hm.L(1.0f)) - 1.0f, paint4);
        canvas.restoreToCount(saveCount);
    }
}
