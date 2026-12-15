package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class v05 extends Drawable {
    public final Paint a;
    private final Path b;
    public boolean c;
    public float d;
    public float e;
    public ValueAnimator f;
    public ValueAnimator g;

    public v05(int i) {
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Path();
        this.c = false;
        this.d = 0.0f;
        paint.setColor(i);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.M(1.33f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
    }

    public final void a(Canvas canvas, float f, float f2, float f3) {
        this.b.rewind();
        float f4 = f3 * 4.0f;
        float f5 = (f2 - f4) * f;
        this.b.moveTo(18.25f * f, f5);
        this.b.lineTo(27.0f * f, (f2 + f4) * f);
        this.b.lineTo(f * 35.75f, f5);
        canvas.drawPath(this.b, this.a);
    }

    public final void b(int i, boolean z) {
        float f;
        boolean z2;
        boolean z3;
        ValueAnimator valueAnimator;
        float f2 = 0.0f;
        if (i == 0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (i != 0) {
            if (i == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z && this.e < 0.5f) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (this.c != z2 || ((valueAnimator = this.g) != null && valueAnimator.isRunning())) {
                this.c = z2;
                ValueAnimator valueAnimator2 = this.g;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                if (!z3) {
                    if (z2) {
                        f2 = 1.0f;
                    }
                    this.d = f2;
                    invalidateSelf();
                } else {
                    float f3 = this.d;
                    if (z2) {
                        f2 = 1.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f2);
                    this.g = ofFloat;
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                        public final v05 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                            byte b = r2;
                            v05 v05Var = this.b;
                            switch (b) {
                                case 0:
                                    v05Var.e = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                    v05Var.invalidateSelf();
                                    return;
                                default:
                                    v05Var.d = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                                    v05Var.invalidateSelf();
                                    return;
                            }
                        }
                    });
                    this.g.setDuration(260L);
                    this.g.setInterpolator(f73.h);
                    this.g.start();
                }
            }
        }
        ValueAnimator valueAnimator3 = this.f;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        if (!z) {
            this.e = f;
            invalidateSelf();
            return;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.e, f);
        this.f = ofFloat2;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final v05 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator32) {
                byte b = r2;
                v05 v05Var = this.b;
                switch (b) {
                    case 0:
                        v05Var.e = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        v05Var.invalidateSelf();
                        return;
                    default:
                        v05Var.d = ((Float) valueAnimator32.getAnimatedValue()).floatValue();
                        v05Var.invalidateSelf();
                        return;
                }
            }
        });
        this.f.setDuration(220L);
        this.f.setInterpolator(f73.h);
        this.f.start();
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        float width = bounds.width() / 54.0f;
        float f = this.e;
        float f2 = this.d;
        float f3 = ((1.0f - f) * f2) + f;
        float z = jo4.z(1.0f, f2, 1.0f - f, f);
        float f4 = 1.0f - f;
        Paint paint = this.a;
        int alpha = paint.getAlpha();
        canvas.save();
        canvas.translate(bounds.left, bounds.top);
        if (f3 > 0.0f) {
            paint.setAlpha(Math.round(alpha * f3));
            a(canvas, width, bm.U1(15.5f, 27.0f, f4), -1.0f);
        }
        if (z > 0.0f) {
            paint.setAlpha(Math.round(alpha * z));
            a(canvas, width, bm.U1(38.5f, 27.0f, f4), 1.0f);
        }
        paint.setAlpha(alpha);
        canvas.restore();
    }

    @Override
    public final int getIntrinsicHeight() {
        return bm.M(14.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return bm.M(14.0f);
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
        this.a.setColorFilter(colorFilter);
    }
}
