package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
public final class dsa extends Drawable implements Drawable.Callback {
    public final wo a;
    public final Paint b;

    public dsa() {
        wo woVar = new wo(false, true, true);
        this.a = woVar;
        woVar.setCallback(this);
        woVar.n(0.3f, 165L, t43.h);
        woVar.b = 1;
        woVar.x(pm.o());
        woVar.w(pm.M(10.0f));
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        TextPaint textPaint = woVar.a;
        textPaint.setStyle(style);
        textPaint.setStrokeWidth(pm.O(0.6f));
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
        wo woVar = this.a;
        if (z && TextUtils.equals(woVar.i, concat)) {
            return;
        }
        woVar.a();
        woVar.t(concat, z, true);
        invalidateSelf();
    }

    @Override
    public final void draw(Canvas canvas) {
        wo woVar = this.a;
        Paint paint = this.b;
        if (paint != null) {
            paint.setStrokeWidth(pm.O(1.6f));
            RectF rectF = pm.P;
            float M = ((pm.M(24.0f) - woVar.c()) / 2.0f) - pm.O(3.0f);
            float O = pm.O(0.2f) + ((pm.M(24.0f) - woVar.e) / 2.0f);
            float c = woVar.c();
            rectF.set(M, O, pm.O(3.0f) + ((c + pm.M(24.0f)) / 2.0f), (pm.M(24.0f) + woVar.e) / 2.0f);
            canvas.drawRoundRect(rectF, pm.O(3.0f), pm.O(3.0f), paint);
        }
        woVar.a.setStrokeWidth(pm.O(0.3f));
        woVar.setBounds(0, (int) ((pm.M(24.0f) - woVar.e) / 2.0f), pm.M(24.0f), (int) ((pm.M(24.0f) + woVar.e) / 2.0f));
        woVar.draw(canvas);
    }

    @Override
    public final int getIntrinsicHeight() {
        return pm.M(24.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return pm.M(24.0f);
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
