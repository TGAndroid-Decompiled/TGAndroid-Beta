package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
public final class mwa extends Drawable implements Drawable.Callback {
    public final zn a;
    public final Paint b;

    public mwa() {
        zn znVar = new zn(false, true, true);
        this.a = znVar;
        znVar.setCallback(this);
        znVar.n(0.3f, 165L, n63.h);
        znVar.b = 1;
        znVar.x(ul.o());
        znVar.w(ul.M(10.0f));
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        TextPaint textPaint = znVar.a;
        textPaint.setStyle(style);
        textPaint.setStrokeWidth(ul.O(0.6f));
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
        zn znVar = this.a;
        if (z && TextUtils.equals(znVar.i, concat)) {
            return;
        }
        znVar.a();
        znVar.t(concat, z, true);
        invalidateSelf();
    }

    @Override
    public final void draw(Canvas canvas) {
        zn znVar = this.a;
        Paint paint = this.b;
        if (paint != null) {
            paint.setStrokeWidth(ul.O(1.6f));
            RectF rectF = ul.P;
            float M = ((ul.M(24.0f) - znVar.c()) / 2.0f) - ul.O(3.0f);
            float O = ul.O(0.2f) + ((ul.M(24.0f) - znVar.e) / 2.0f);
            float c = znVar.c();
            rectF.set(M, O, ul.O(3.0f) + ((c + ul.M(24.0f)) / 2.0f), (ul.M(24.0f) + znVar.e) / 2.0f);
            canvas.drawRoundRect(rectF, ul.O(3.0f), ul.O(3.0f), paint);
        }
        znVar.a.setStrokeWidth(ul.O(0.3f));
        znVar.setBounds(0, (int) ((ul.M(24.0f) - znVar.e) / 2.0f), ul.M(24.0f), (int) ((ul.M(24.0f) + znVar.e) / 2.0f));
        znVar.draw(canvas);
    }

    @Override
    public final int getIntrinsicHeight() {
        return ul.M(24.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return ul.M(24.0f);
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
