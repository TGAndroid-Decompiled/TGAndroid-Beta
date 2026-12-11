package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class n05 extends Drawable {
    public final Paint a;
    private final Path b;
    public float c;
    public ValueAnimator d;
    public boolean e;

    public n05() {
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Path();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(am.M(1.33f));
    }

    public final void a(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.rewind();
        float f5 = f3 * 4.0f;
        float f6 = (f2 - f5) * f;
        this.b.moveTo((27.0f - f4) * f, f6);
        this.b.lineTo(27.0f * f, (f2 + f5) * f);
        this.b.lineTo((27.0f + f4) * f, f6);
        canvas.drawPath(this.b, this.a);
    }

    public final void b(boolean z) {
        float f;
        if (this.e == z) {
            return;
        }
        this.e = z;
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.c;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new wc4(this, (byte) 12));
        this.d.setDuration(200L);
        this.d.setInterpolator(r63.g);
        this.d.start();
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.translate(bounds.left, bounds.top);
        float width = bounds.width() / 54.0f;
        float f = this.c;
        float U1 = am.U1(8.75f, 7.75f, f);
        a(width, am.U1(15.5f, 18.5f, f), am.U1(-1.0f, 1.0f, f), U1, canvas);
        a(width, am.U1(38.5f, 35.5f, f), am.U1(1.0f, -1.0f, f), U1, canvas);
        canvas.restore();
    }

    @Override
    public final int getIntrinsicHeight() {
        return am.M(18.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return am.M(18.0f);
    }

    @Override
    public final int getOpacity() {
        return -3;
    }

    @Override
    public final void setAlpha(int i) {
        this.a.setAlpha(i);
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
