package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
public final class tj2 extends Drawable implements Animatable {
    public static final LinearInterpolator h = new LinearInterpolator();
    public static final xa4 n = new xa4((byte) 1);
    public static final int[] r = {-16777216};
    public final rj2 a;
    public float b;
    public final Resources c;
    public final ValueAnimator d;
    public float e;
    public boolean f;

    public tj2(Context context) {
        context.getClass();
        this.c = context.getResources();
        rj2 rj2Var = new rj2();
        this.a = rj2Var;
        rj2Var.i = r;
        rj2Var.a(0);
        rj2Var.h = 2.5f;
        rj2Var.b.setStrokeWidth(2.5f);
        invalidateSelf();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new pj2(this, rj2Var, (byte) 0));
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(1);
        ofFloat.setInterpolator(h);
        ofFloat.addListener(new qj2(this, rj2Var));
        this.d = ofFloat;
    }

    public static void b(float f, rj2 rj2Var) {
        if (f > 0.75f) {
            float f2 = (f - 0.75f) / 0.25f;
            int[] iArr = rj2Var.i;
            int i = rj2Var.j;
            int i2 = iArr[i];
            int i3 = iArr[(i + 1) % iArr.length];
            int i4 = (i2 >> 24) & 255;
            int i5 = (i2 >> 16) & 255;
            int i6 = (i2 >> 8) & 255;
            int i7 = i2 & 255;
            rj2Var.u = ((i4 + ((int) ((((i3 >> 24) & 255) - i4) * f2))) << 24) | ((i5 + ((int) ((((i3 >> 16) & 255) - i5) * f2))) << 16) | ((i6 + ((int) ((((i3 >> 8) & 255) - i6) * f2))) << 8) | (i7 + ((int) (f2 * ((i3 & 255) - i7))));
            return;
        }
        rj2Var.u = rj2Var.i[rj2Var.j];
    }

    public final void a(float f, rj2 rj2Var, boolean z) {
        float f2;
        if (this.f) {
            b(f, rj2Var);
            float f3 = rj2Var.k;
            float f4 = rj2Var.l;
            rj2Var.e = (((f4 - 0.01f) - f3) * f) + f3;
            rj2Var.f = f4;
            float f5 = rj2Var.m;
            rj2Var.g = ig4.A((float) (Math.floor(rj2Var.m / 0.8f) + 1.0d), f5, f, f5);
        } else if (f == 1.0f && !z) {
        } else {
            float f6 = rj2Var.m;
            int i = (f > 0.5f ? 1 : (f == 0.5f ? 0 : -1));
            float f7 = rj2Var.k;
            xa4 xa4Var = n;
            if (i < 0) {
                f2 = (xa4Var.getInterpolation(f / 0.5f) * 0.79f) + 0.01f + f7;
            } else {
                float f8 = f7 + 0.79f;
                f7 = f8 - (((1.0f - xa4Var.getInterpolation((f - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                f2 = f8;
            }
            rj2Var.e = f7;
            rj2Var.f = f2;
            rj2Var.g = (0.20999998f * f) + f6;
            this.b = (f + this.e) * 216.0f;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.b, bounds.exactCenterX(), bounds.exactCenterY());
        rj2 rj2Var = this.a;
        Paint paint = rj2Var.b;
        RectF rectF = rj2Var.a;
        float f = rj2Var.q;
        float f2 = (rj2Var.h / 2.0f) + f;
        if (f <= 0.0f) {
            f2 = (Math.min(bounds.width(), bounds.height()) / 2.0f) - Math.max((rj2Var.r * rj2Var.p) / 2.0f, rj2Var.h / 2.0f);
        }
        rectF.set(bounds.centerX() - f2, bounds.centerY() - f2, bounds.centerX() + f2, bounds.centerY() + f2);
        float f3 = rj2Var.e;
        float f4 = rj2Var.g;
        float f5 = (f3 + f4) * 360.0f;
        float f6 = ((rj2Var.f + f4) * 360.0f) - f5;
        paint.setColor(rj2Var.u);
        paint.setAlpha(rj2Var.t);
        float f7 = rj2Var.h / 2.0f;
        rectF.inset(f7, f7);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, rj2Var.d);
        float f8 = -f7;
        rectF.inset(f8, f8);
        canvas.drawArc(rectF, f5, f6, false, paint);
        Paint paint2 = rj2Var.c;
        if (rj2Var.n) {
            Path path = rj2Var.o;
            if (path == null) {
                Path path2 = new Path();
                rj2Var.o = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            rj2Var.o.moveTo(0.0f, 0.0f);
            rj2Var.o.lineTo(rj2Var.r * rj2Var.p, 0.0f);
            Path path3 = rj2Var.o;
            float f9 = rj2Var.p;
            path3.lineTo((rj2Var.r * f9) / 2.0f, rj2Var.s * f9);
            rj2Var.o.offset((rectF.centerX() + (Math.min(rectF.width(), rectF.height()) / 2.0f)) - ((rj2Var.r * rj2Var.p) / 2.0f), (rj2Var.h / 2.0f) + rectF.centerY());
            rj2Var.o.close();
            paint2.setColor(rj2Var.u);
            paint2.setAlpha(rj2Var.t);
            canvas.save();
            canvas.rotate(f5 + f6, rectF.centerX(), rectF.centerY());
            canvas.drawPath(rj2Var.o, paint2);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override
    public final int getAlpha() {
        return this.a.t;
    }

    @Override
    public final int getOpacity() {
        return -3;
    }

    @Override
    public final boolean isRunning() {
        return this.d.isRunning();
    }

    @Override
    public final void setAlpha(int i) {
        this.a.t = i;
        invalidateSelf();
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        this.a.b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override
    public final void start() {
        ValueAnimator valueAnimator = this.d;
        valueAnimator.cancel();
        rj2 rj2Var = this.a;
        float f = rj2Var.e;
        rj2Var.k = f;
        float f2 = rj2Var.f;
        rj2Var.l = f2;
        rj2Var.m = rj2Var.g;
        if (f2 != f) {
            this.f = true;
            valueAnimator.setDuration(666L);
            valueAnimator.start();
            return;
        }
        rj2Var.a(0);
        rj2Var.k = 0.0f;
        rj2Var.l = 0.0f;
        rj2Var.m = 0.0f;
        rj2Var.e = 0.0f;
        rj2Var.f = 0.0f;
        rj2Var.g = 0.0f;
        valueAnimator.setDuration(1332L);
        valueAnimator.start();
    }

    @Override
    public final void stop() {
        this.d.cancel();
        this.b = 0.0f;
        rj2 rj2Var = this.a;
        if (rj2Var.n) {
            rj2Var.n = false;
        }
        rj2Var.a(0);
        rj2Var.k = 0.0f;
        rj2Var.l = 0.0f;
        rj2Var.m = 0.0f;
        rj2Var.e = 0.0f;
        rj2Var.f = 0.0f;
        rj2Var.g = 0.0f;
        invalidateSelf();
    }
}
