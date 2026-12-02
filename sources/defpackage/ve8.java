package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
public final class ve8 extends i64 {
    public final Paint n;
    private Path r;

    public ve8(we8 we8Var, Context context) {
        super(we8Var, context);
        Paint paint = new Paint(1);
        this.n = paint;
        this.r = new Path();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    @Override
    public final int a(float f, float f2) {
        float M = ol.M(19.5f);
        float M2 = ol.M(1.0f) + M;
        float f3 = M2 * 2.0f;
        float measuredWidth = getMeasuredWidth() - f3;
        float measuredHeight = getMeasuredHeight() - f3;
        float f4 = (measuredHeight / 2.0f) + M2;
        if (f > M2 - M && f2 > f4 - M && f < M2 + M && f2 < f4 + M) {
            return 1;
        }
        float f5 = M2 + measuredWidth;
        if (f > f5 - M && f2 > f4 - M && f < f5 + M && f2 < f4 + M) {
            return 2;
        }
        if (f > M2 && f < measuredWidth && f2 > M2 && f2 < measuredHeight) {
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
        float O = ol.O(5.66f);
        float M = ol.M(2.0f) + O + ol.M(15.0f);
        float f = M * 2.0f;
        float measuredWidth = getMeasuredWidth() - f;
        float measuredHeight = getMeasuredHeight() - f;
        RectF rectF = ol.P;
        float f2 = M + measuredWidth;
        float f3 = M + measuredHeight;
        rectF.set(M, M, f2, f3);
        float M2 = ol.M(12.0f);
        float min = Math.min(M2, measuredWidth / 2.0f);
        float f4 = measuredHeight / 2.0f;
        float min2 = Math.min(M2, f4);
        this.r.rewind();
        float f5 = min * 2.0f;
        float f6 = M + f5;
        float f7 = 2.0f * min2;
        float f8 = M + f7;
        rectF.set(M, M, f6, f8);
        this.r.arcTo(rectF, 180.0f, 90.0f);
        float f9 = f2 - f5;
        rectF.set(f9, M, f2, f8);
        this.r.arcTo(rectF, 270.0f, 90.0f);
        Path path = this.r;
        Paint paint = this.a;
        canvas2.drawPath(path, paint);
        this.r.rewind();
        float f10 = f3 - f7;
        rectF.set(M, f10, f6, f3);
        this.r.arcTo(rectF, 180.0f, -90.0f);
        rectF.set(f9, f10, f2, f3);
        this.r.arcTo(rectF, 90.0f, -90.0f);
        canvas2.drawPath(this.r, paint);
        float f11 = M + f4;
        Paint paint2 = this.c;
        canvas2.drawCircle(M, f11, O, paint2);
        Paint paint3 = this.b;
        canvas2.drawCircle(M, f11, (O - ol.M(1.0f)) + 1.0f, paint3);
        canvas2.drawCircle(f2, f11, O, paint2);
        canvas2.drawCircle(f2, f11, (O - ol.M(1.0f)) + 1.0f, paint3);
        canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        float f12 = M + min2;
        float f13 = f3 - min2;
        canvas.drawLine(M, f12, M, f13, paint);
        canvas.drawLine(f2, f12, f2, f13, paint);
        Paint paint4 = this.n;
        canvas.drawCircle(f2, f11, (ol.M(1.0f) + O) - 1.0f, paint4);
        canvas.drawCircle(M, f11, (O + ol.M(1.0f)) - 1.0f, paint4);
        canvas.restoreToCount(saveCount);
    }
}
