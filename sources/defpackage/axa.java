package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
public final class axa extends Drawable implements Drawable.Callback {
    public final uo a;
    public final Paint b;

    public axa() {
        uo uoVar = new uo(false, true, true);
        this.a = uoVar;
        uoVar.setCallback(this);
        uoVar.n(0.3f, 165L, h63.h);
        uoVar.b = 1;
        uoVar.x(nm.o());
        uoVar.w(nm.M(10.0f));
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        TextPaint textPaint = uoVar.a;
        textPaint.setStyle(style);
        textPaint.setStrokeWidth(nm.O(0.6f));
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
        uo uoVar = this.a;
        if (z && TextUtils.equals(uoVar.i, concat)) {
            return;
        }
        uoVar.a();
        uoVar.t(concat, z, true);
        invalidateSelf();
    }

    @Override
    public final void draw(Canvas canvas) {
        uo uoVar = this.a;
        Paint paint = this.b;
        if (paint != null) {
            paint.setStrokeWidth(nm.O(1.6f));
            RectF rectF = nm.P;
            float M = ((nm.M(24.0f) - uoVar.c()) / 2.0f) - nm.O(3.0f);
            float O = nm.O(0.2f) + ((nm.M(24.0f) - uoVar.e) / 2.0f);
            float c = uoVar.c();
            rectF.set(M, O, nm.O(3.0f) + ((c + nm.M(24.0f)) / 2.0f), (nm.M(24.0f) + uoVar.e) / 2.0f);
            canvas.drawRoundRect(rectF, nm.O(3.0f), nm.O(3.0f), paint);
        }
        uoVar.a.setStrokeWidth(nm.O(0.3f));
        uoVar.setBounds(0, (int) ((nm.M(24.0f) - uoVar.e) / 2.0f), nm.M(24.0f), (int) ((nm.M(24.0f) + uoVar.e) / 2.0f));
        uoVar.draw(canvas);
    }

    @Override
    public final int getIntrinsicHeight() {
        return nm.M(24.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return nm.M(24.0f);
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
