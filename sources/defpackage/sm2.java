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
public final class sm2 extends Drawable implements Animatable {
    public static final LinearInterpolator h = new LinearInterpolator();
    public static final kg4 n = new kg4((byte) 1);
    public static final int[] r = {-16777216};
    public final qm2 a;
    public float b;
    public final Resources c;
    public final ValueAnimator d;
    public float e;
    public boolean f;

    public sm2(Context context) {
        context.getClass();
        this.c = context.getResources();
        qm2 qm2Var = new qm2();
        this.a = qm2Var;
        qm2Var.i = r;
        qm2Var.a(0);
        qm2Var.h = 2.5f;
        qm2Var.b.setStrokeWidth(2.5f);
        invalidateSelf();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new om2(this, qm2Var, (byte) 0));
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(1);
        ofFloat.setInterpolator(h);
        ofFloat.addListener(new pm2(this, qm2Var));
        this.d = ofFloat;
    }

    public static void b(float f, qm2 qm2Var) {
        if (f > 0.75f) {
            float f2 = (f - 0.75f) / 0.25f;
            int[] iArr = qm2Var.i;
            int i = qm2Var.j;
            int i2 = iArr[i];
            int i3 = iArr[(i + 1) % iArr.length];
            int i4 = (i2 >> 24) & 255;
            int i5 = (i2 >> 16) & 255;
            int i6 = (i2 >> 8) & 255;
            int i7 = i2 & 255;
            qm2Var.u = ((i4 + ((int) ((((i3 >> 24) & 255) - i4) * f2))) << 24) | ((i5 + ((int) ((((i3 >> 16) & 255) - i5) * f2))) << 16) | ((i6 + ((int) ((((i3 >> 8) & 255) - i6) * f2))) << 8) | (i7 + ((int) (f2 * ((i3 & 255) - i7))));
            return;
        }
        qm2Var.u = qm2Var.i[qm2Var.j];
    }

    public final void a(float f, qm2 qm2Var, boolean z) {
        float f2;
        if (this.f) {
            b(f, qm2Var);
            float f3 = qm2Var.k;
            float f4 = qm2Var.l;
            qm2Var.e = (((f4 - 0.01f) - f3) * f) + f3;
            qm2Var.f = f4;
            float f5 = qm2Var.m;
            qm2Var.g = pl4.z((float) (Math.floor(qm2Var.m / 0.8f) + 1.0d), f5, f, f5);
        } else if (f == 1.0f && !z) {
        } else {
            float f6 = qm2Var.m;
            int i = (f > 0.5f ? 1 : (f == 0.5f ? 0 : -1));
            float f7 = qm2Var.k;
            kg4 kg4Var = n;
            if (i < 0) {
                f2 = (kg4Var.getInterpolation(f / 0.5f) * 0.79f) + 0.01f + f7;
            } else {
                float f8 = f7 + 0.79f;
                f7 = f8 - (((1.0f - kg4Var.getInterpolation((f - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                f2 = f8;
            }
            qm2Var.e = f7;
            qm2Var.f = f2;
            qm2Var.g = (0.20999998f * f) + f6;
            this.b = (f + this.e) * 216.0f;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.b, bounds.exactCenterX(), bounds.exactCenterY());
        qm2 qm2Var = this.a;
        Paint paint = qm2Var.b;
        RectF rectF = qm2Var.a;
        float f = qm2Var.q;
        float f2 = (qm2Var.h / 2.0f) + f;
        if (f <= 0.0f) {
            f2 = (Math.min(bounds.width(), bounds.height()) / 2.0f) - Math.max((qm2Var.r * qm2Var.p) / 2.0f, qm2Var.h / 2.0f);
        }
        rectF.set(bounds.centerX() - f2, bounds.centerY() - f2, bounds.centerX() + f2, bounds.centerY() + f2);
        float f3 = qm2Var.e;
        float f4 = qm2Var.g;
        float f5 = (f3 + f4) * 360.0f;
        float f6 = ((qm2Var.f + f4) * 360.0f) - f5;
        paint.setColor(qm2Var.u);
        paint.setAlpha(qm2Var.t);
        float f7 = qm2Var.h / 2.0f;
        rectF.inset(f7, f7);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, qm2Var.d);
        float f8 = -f7;
        rectF.inset(f8, f8);
        canvas.drawArc(rectF, f5, f6, false, paint);
        Paint paint2 = qm2Var.c;
        if (qm2Var.n) {
            Path path = qm2Var.o;
            if (path == null) {
                Path path2 = new Path();
                qm2Var.o = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            qm2Var.o.moveTo(0.0f, 0.0f);
            qm2Var.o.lineTo(qm2Var.r * qm2Var.p, 0.0f);
            Path path3 = qm2Var.o;
            float f9 = qm2Var.p;
            path3.lineTo((qm2Var.r * f9) / 2.0f, qm2Var.s * f9);
            qm2Var.o.offset((rectF.centerX() + (Math.min(rectF.width(), rectF.height()) / 2.0f)) - ((qm2Var.r * qm2Var.p) / 2.0f), (qm2Var.h / 2.0f) + rectF.centerY());
            qm2Var.o.close();
            paint2.setColor(qm2Var.u);
            paint2.setAlpha(qm2Var.t);
            canvas.save();
            canvas.rotate(f5 + f6, rectF.centerX(), rectF.centerY());
            canvas.drawPath(qm2Var.o, paint2);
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
        qm2 qm2Var = this.a;
        float f = qm2Var.e;
        qm2Var.k = f;
        float f2 = qm2Var.f;
        qm2Var.l = f2;
        qm2Var.m = qm2Var.g;
        if (f2 != f) {
            this.f = true;
            valueAnimator.setDuration(666L);
            valueAnimator.start();
            return;
        }
        qm2Var.a(0);
        qm2Var.k = 0.0f;
        qm2Var.l = 0.0f;
        qm2Var.m = 0.0f;
        qm2Var.e = 0.0f;
        qm2Var.f = 0.0f;
        qm2Var.g = 0.0f;
        valueAnimator.setDuration(1332L);
        valueAnimator.start();
    }

    @Override
    public final void stop() {
        this.d.cancel();
        this.b = 0.0f;
        qm2 qm2Var = this.a;
        if (qm2Var.n) {
            qm2Var.n = false;
        }
        qm2Var.a(0);
        qm2Var.k = 0.0f;
        qm2Var.l = 0.0f;
        qm2Var.m = 0.0f;
        qm2Var.e = 0.0f;
        qm2Var.f = 0.0f;
        qm2Var.g = 0.0f;
        invalidateSelf();
    }
}
