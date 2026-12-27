package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
public final class c8b extends Drawable implements Drawable.Callback {
    public final hp a;
    public final Paint b;

    public c8b() {
        hp hpVar = new hp(false, true, true);
        this.a = hpVar;
        hpVar.setCallback(this);
        hpVar.n(0.3f, 165L, d93.h);
        hpVar.b = 1;
        hpVar.x(an.o());
        hpVar.w(an.M(10.0f));
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        TextPaint textPaint = hpVar.a;
        textPaint.setStyle(style);
        textPaint.setStrokeWidth(an.O(0.6f));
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
        hp hpVar = this.a;
        if (z && TextUtils.equals(hpVar.i, concat)) {
            return;
        }
        hpVar.a();
        hpVar.t(concat, z, true);
        invalidateSelf();
    }

    @Override
    public final void draw(Canvas canvas) {
        hp hpVar = this.a;
        Paint paint = this.b;
        if (paint != null) {
            paint.setStrokeWidth(an.O(1.6f));
            RectF rectF = an.P;
            float M = ((an.M(24.0f) - hpVar.c()) / 2.0f) - an.O(3.0f);
            float O = an.O(0.2f) + ((an.M(24.0f) - hpVar.e) / 2.0f);
            float c = hpVar.c();
            rectF.set(M, O, an.O(3.0f) + ((c + an.M(24.0f)) / 2.0f), (an.M(24.0f) + hpVar.e) / 2.0f);
            canvas.drawRoundRect(rectF, an.O(3.0f), an.O(3.0f), paint);
        }
        hpVar.a.setStrokeWidth(an.O(0.3f));
        hpVar.setBounds(0, (int) ((an.M(24.0f) - hpVar.e) / 2.0f), an.M(24.0f), (int) ((an.M(24.0f) + hpVar.e) / 2.0f));
        hpVar.draw(canvas);
    }

    @Override
    public final int getIntrinsicHeight() {
        return an.M(24.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return an.M(24.0f);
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
