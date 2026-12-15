package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import android.view.View;
public final class o05 extends View {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final RectF d;
    private final Path e;
    private final Path f;
    public final PathMeasure h;
    public float n;
    public boolean r;
    public float s;
    public ValueAnimator w;

    public o05(Context context, rxb rxbVar) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        this.c = paint3;
        this.d = new RectF();
        this.e = new Path();
        this.f = new Path();
        this.h = new PathMeasure();
        this.n = -1.0f;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(bm.M(1.4f));
        paint.setColor(hp2.f(0.15f, vxb.u0(vxb.u6, rxbVar), vxb.u0(vxb.X5, rxbVar)));
        paint2.setColor(vxb.u0(vxb.xi, rxbVar));
        paint3.setStyle(style);
        paint3.setStrokeWidth(bm.M(1.6f));
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint3.setStrokeJoin(Paint.Join.ROUND);
        paint3.setColor(vxb.u0(vxb.Bi, rxbVar));
    }

    public final void a(boolean z, boolean z2) {
        if (this.r == z && (z2 || this.w == null)) {
            return;
        }
        this.r = z;
        ValueAnimator valueAnimator = this.w;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.w = null;
        }
        float f = 0.0f;
        if (z2 && isAttachedToWindow()) {
            float f2 = this.s;
            if (z) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.w = ofFloat;
            ofFloat.addUpdateListener(new kd4(this, (byte) 11));
            this.w.addListener(new nx4(this, (byte) 1));
            this.w.setDuration(200L);
            this.w.setInterpolator(f73.g);
            this.w.start();
            return;
        }
        if (z) {
            f = 1.0f;
        }
        this.s = f;
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float width = getWidth();
        float height = getHeight();
        float min = Math.min(1.0f, this.s / 0.6f);
        float g = zu2.g(this.s, 0.3f, 0.7f, 1.0f, 0.0f);
        int i = (min > 1.0f ? 1 : (min == 1.0f ? 0 : -1));
        RectF rectF = this.d;
        if (i < 0) {
            Paint paint = this.a;
            float strokeWidth = paint.getStrokeWidth() / 2.0f;
            f = 0.6f;
            rectF.set(strokeWidth, strokeWidth, width - strokeWidth, height - strokeWidth);
            paint.setAlpha((int) ((1.0f - min) * 255.0f));
            canvas.drawRoundRect(rectF, bm.M(5.0f) - strokeWidth, bm.M(5.0f) - strokeWidth, paint);
        } else {
            f = 0.6f;
        }
        if (min > 0.0f) {
            float interpolation = (f73.k.getInterpolation(min) * 0.4f) + f;
            canvas.save();
            canvas.scale(interpolation, interpolation, width / 2.0f, height / 2.0f);
            Paint paint2 = this.b;
            paint2.setAlpha((int) (min * 255.0f));
            rectF.set(0.0f, 0.0f, width, height);
            canvas.drawRoundRect(rectF, bm.M(5.0f), bm.M(5.0f), paint2);
            canvas.restore();
        }
        if (g > 0.0f) {
            int i2 = (this.n > width ? 1 : (this.n == width ? 0 : -1));
            PathMeasure pathMeasure = this.h;
            if (i2 != 0) {
                this.n = width;
                float f2 = width / 18.0f;
                this.e.rewind();
                this.e.moveTo(4.5f * f2, 9.3f * f2);
                this.e.lineTo(7.6f * f2, 12.3f * f2);
                this.e.lineTo(13.6f * f2, f2 * 6.2f);
                pathMeasure.setPath(this.e, false);
            }
            this.f.rewind();
            pathMeasure.getSegment(0.0f, pathMeasure.getLength() * g, this.f, true);
            canvas.drawPath(this.f, this.c);
        }
    }

    public void setChecked(boolean z) {
        a(z, false);
    }
}
