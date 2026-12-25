package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
public final class k7b extends Drawable implements Drawable.Callback {
    public final jp a;
    public final Paint b;

    public k7b() {
        jp jpVar = new jp(false, true, true);
        this.a = jpVar;
        jpVar.setCallback(this);
        jpVar.n(0.3f, 165L, k93.h);
        jpVar.b = 1;
        jpVar.x(cn.o());
        jpVar.w(cn.M(10.0f));
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        TextPaint textPaint = jpVar.a;
        textPaint.setStyle(style);
        textPaint.setStrokeWidth(cn.O(0.6f));
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    public static String a(float f) {
        float round = Math.round(f * 10.0f) / 10.0f;
        long j = round;
        if (round == ((float) j)) {
            return String.valueOf(j);
        }
        return String.valueOf(round);
    }

    public final void b(boolean z, float f) {
        String concat = a(f).concat("X");
        jp jpVar = this.a;
        if (z && TextUtils.equals(jpVar.i, concat)) {
            return;
        }
        jpVar.a();
        jpVar.t(concat, z, true);
        invalidateSelf();
    }

    @Override
    public final void draw(Canvas canvas) {
        jp jpVar = this.a;
        Paint paint = this.b;
        if (paint != null) {
            paint.setStrokeWidth(cn.O(1.6f));
            RectF rectF = cn.P;
            float M = ((cn.M(24.0f) - jpVar.c()) / 2.0f) - cn.O(3.0f);
            float O = cn.O(0.2f) + ((cn.M(24.0f) - jpVar.e) / 2.0f);
            float c = jpVar.c();
            rectF.set(M, O, cn.O(3.0f) + ((c + cn.M(24.0f)) / 2.0f), (cn.M(24.0f) + jpVar.e) / 2.0f);
            canvas.drawRoundRect(rectF, cn.O(3.0f), cn.O(3.0f), paint);
        }
        jpVar.a.setStrokeWidth(cn.O(0.3f));
        jpVar.setBounds(0, (int) ((cn.M(24.0f) - jpVar.e) / 2.0f), cn.M(24.0f), (int) ((cn.M(24.0f) + jpVar.e) / 2.0f));
        jpVar.draw(canvas);
    }

    @Override
    public final int getIntrinsicHeight() {
        return cn.M(24.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return cn.M(24.0f);
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        scheduleSelf(runnable, j);
    }

    @Override
    public final void setAlpha(int i) {
        this.a.C = i;
        Paint paint = this.b;
        if (paint != null) {
            paint.setAlpha(i);
        }
    }

    @Override
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
