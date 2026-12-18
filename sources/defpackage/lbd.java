package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.LinearInterpolator;
public final class lbd extends View {
    public ValueAnimator H;
    public final Paint a;
    private final Path b;
    public final PathMeasure c;
    public final String d;
    public final RectF e;
    public final float[] f;
    public final float[] h;
    public String n;
    public float[] r;
    public float s;
    public float w;
    public float x;
    public float y;

    public lbd(Context context, String str) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Path();
        this.c = new PathMeasure();
        this.e = new RectF();
        this.f = new float[2];
        this.h = new float[2];
        this.d = vbd.u0(str.toUpperCase().replace('_', ' ').replace('-', ' ')).concat("   ·   ");
        paint.setColor(-16747826);
        paint.setTextSize(cm.M(12.0f));
        paint.setTypeface(cm.q1("fonts/rmono.ttf"));
    }

    public final void a() {
        if (isAttachedToWindow() && this.x > 0.0f) {
            ValueAnimator valueAnimator = this.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.x);
            this.H = ofFloat;
            ofFloat.setDuration(Math.max(1L, (this.x / cm.M(24.0f)) * 1000.0f));
            this.H.setInterpolator(new LinearInterpolator());
            this.H.setRepeatCount(-1);
            this.H.addUpdateListener(new grb(this, (byte) 24));
            this.H.start();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
    }

    @Override
    public final void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.H = null;
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float[] fArr;
        super.onDraw(canvas);
        if (this.r != null && this.w > 0.0f && this.x > 0.0f) {
            int i = 0;
            float f = 0.0f;
            while (i < this.n.length()) {
                float f2 = this.r[i] * this.s;
                float f3 = ((f2 / 2.0f) + f) - this.y;
                float f4 = this.w;
                float f5 = f3 % f4;
                if (f5 < 0.0f) {
                    f5 += f4;
                }
                if (this.n.charAt(i) != ' ') {
                    PathMeasure pathMeasure = this.c;
                    float[] fArr2 = this.f;
                    if (pathMeasure.getPosTan(f5, fArr2, this.h)) {
                        canvas.save();
                        canvas.translate(fArr2[0], fArr2[1]);
                        canvas.rotate((float) Math.toDegrees(Math.atan2(fArr[1], fArr[0])));
                        canvas2 = canvas;
                        canvas2.drawText(this.n, i, i + 1, (-this.r[i]) / 2.0f, cm.M(3.0f), this.a);
                        canvas2.restore();
                        f += f2;
                        i++;
                        canvas = canvas2;
                    }
                }
                canvas2 = canvas;
                f += f2;
                i++;
                canvas = canvas2;
            }
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float M = cm.M(12.0f) + cm.M(266.0f);
        RectF rectF = this.e;
        rectF.set(((i - cm.M(212.0f)) / 2.0f) - cm.M(12.0f), cm.M(22.0f) - cm.M(12.0f), ((cm.M(212.0f) + i) / 2.0f) + cm.M(12.0f), M);
        this.b.reset();
        this.b.addRoundRect(rectF, cm.M(32.0f), cm.M(32.0f), Path.Direction.CW);
        Path path = this.b;
        PathMeasure pathMeasure = this.c;
        pathMeasure.setPath(path, true);
        this.w = pathMeasure.getLength();
        Paint paint = this.a;
        String str = this.d;
        int f = le9.f(this.w, paint.measureText(str), 1);
        StringBuilder sb = new StringBuilder(str.length() * f);
        int i5 = 0;
        for (int i6 = 0; i6 < f; i6++) {
            sb.append(str);
        }
        String sb2 = sb.toString();
        this.n = sb2;
        this.r = new float[sb2.length()];
        float f2 = 0.0f;
        while (i5 < this.n.length()) {
            int i7 = i5 + 1;
            this.r[i5] = paint.measureText(this.n, i5, i7);
            f2 += this.r[i5];
            i5 = i7;
        }
        float f3 = this.w;
        this.s = f3 / f2;
        this.x = f3 / f;
        a();
    }
}
