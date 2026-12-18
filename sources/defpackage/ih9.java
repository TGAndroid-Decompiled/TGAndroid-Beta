package defpackage;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
public final class ih9 extends Drawable implements Animator.AnimatorListener {
    public static final RectF f0 = new RectF();
    public static final Rect g0 = new Rect();
    public static final int[] h0 = new int[2];
    public static final qn i0 = new qn("openFactor", (byte) 12);
    public static final qn j0 = new qn("openFactor", (byte) 13);
    public final bf2 H;
    public final ug7 I;
    public float J;
    public Bitmap M;
    public BitmapShader N;
    public Paint P;
    public ym0 T;
    public boolean W;
    public boolean X;
    public int Y;
    public int Z;
    public final jh9 a;
    public d41 a0;
    public final of9 b;
    public float b0;
    public float c0;
    public final LinearGradient f;
    public final fh9[] x;
    public final Drawable y;
    public final Paint c = new Paint(1);
    public final Matrix d = new Matrix();
    private final Path e = new Path();
    public final RectF h = new RectF();
    public final RectF n = new RectF();
    public final RectF r = new RectF();
    public final RectF s = new RectF();
    public final RectF w = new RectF();
    public float K = 0.0f;
    public float L = 0.0f;
    public final Matrix O = new Matrix();
    public boolean Q = false;
    public boolean R = false;
    public boolean S = false;
    public boolean U = true;
    public int V = -1;
    public final ObjectAnimator d0 = ObjectAnimator.ofFloat(this, i0, 1.0f).setDuration(560L);
    public final ObjectAnimator e0 = ObjectAnimator.ofFloat(this, j0, 1.0f).setDuration(240L);

    public ih9(jh9 jh9Var, bf2 bf2Var, ArrayList arrayList, of9 of9Var) {
        this.b = of9Var;
        this.a = jh9Var;
        this.H = bf2Var;
        this.I = bf2Var.getMessageObject();
        this.x = new fh9[Math.min(5, arrayList.size())];
        int i = 0;
        while (true) {
            fh9[] fh9VarArr = this.x;
            if (i < fh9VarArr.length) {
                fh9VarArr[i] = new fh9(this, ((Long) arrayList.get(i)).longValue());
                i++;
            } else {
                this.c.setStyle(Paint.Style.FILL);
                Drawable mutate = jh9Var.getContext().getDrawable(2131232703).mutate();
                this.y = mutate;
                bf2Var.setHideSideButtonByQuickShare(true);
                jh9Var.performHapticFeedback(3, 1);
                int u0 = j6c.u0(j6c.A8, this.H.getResourcesProvider());
                mutate.setColorFilter(new PorterDuffColorFilter(j6c.v0(null, j6c.Ee, false), PorterDuff.Mode.MULTIPLY));
                LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, cm.M(100.0f), new int[]{u0, 16777215 & u0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                this.f = linearGradient;
                this.c.setShader(linearGradient);
                ObjectAnimator objectAnimator = this.d0;
                LinearInterpolator linearInterpolator = hh9.b;
                objectAnimator.setInterpolator(linearInterpolator);
                this.d0.addListener(this);
                this.e0.setInterpolator(linearInterpolator);
                this.e0.addListener(this);
                cm.m2(new hi7(this, (byte) 26), 15.0f);
                return;
            }
        }
    }

    public static float b(float f, float f2, float f3, float f4) {
        return (float) Math.toDegrees((float) Math.atan2(f4 - f2, f3 - f));
    }

    public static PointF g(float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
        float f7 = f4 - f;
        float f8 = f5 - f2;
        float sqrt = (float) Math.sqrt(Math.pow(f8, 2.0d) + Math.pow(f7, 2.0d));
        if (sqrt <= f3 + f6 && sqrt >= Math.abs(f3 - f6)) {
            float f9 = f3 * f3;
            float f10 = ((sqrt * sqrt) + (f9 - (f6 * f6))) / (2.0f * sqrt);
            float sqrt2 = (float) Math.sqrt(f9 - (f10 * f10));
            float b = ny6.b(f10, f7, sqrt, f);
            float b2 = ny6.b(f10, f8, sqrt, f2);
            float f11 = (f8 * sqrt2) / sqrt;
            float f12 = b + f11;
            float f13 = (sqrt2 * f7) / sqrt;
            float f14 = b2 - f13;
            float f15 = b - f11;
            float f16 = b2 + f13;
            if (f12 != f15 && f12 < f15) {
                if (z) {
                    return new PointF(f12, f14);
                }
                return new PointF(f15, f16);
            } else if (f14 > f16) {
                return new PointF(f12, f14);
            } else {
                return new PointF(f15, f16);
            }
        }
        return null;
    }

    public static float h(float f, float f2, float f3) {
        return nk4.z(f2, f, f3, f);
    }

    public static gh9 j(Interpolator interpolator, int i, int i2, int i3, boolean z) {
        float f = i3;
        return new gh9(z, i / f, i2 / f, interpolator);
    }

    public static float k(float f) {
        if (f <= 0.0f) {
            return f + 180.0f;
        }
        return f - 180.0f;
    }

    public final void a(Path path, RectF rectF, float f, float f2, boolean z, boolean z2) {
        float f3 = f2 - f;
        if (z) {
            if (f3 > 0.0f) {
                f3 -= 360.0f;
            }
        } else if (f3 < 0.0f) {
            f3 += 360.0f;
        }
        if (Math.abs(f3) > 270.0f && z2) {
            this.U = false;
        }
        path.arcTo(rectF, f, f3);
    }

    public final void c() {
        double sqrt;
        boolean z;
        float f;
        float interpolation = 1.0f - hh9.p.getInterpolation(this.K);
        RectF rectF = this.n;
        RectF rectF2 = this.h;
        rectF.set(rectF2);
        rectF.offset(0.0f, -((hh9.h.getInterpolation(this.K) - hh9.i.getInterpolation(this.K)) * cm.M(13.0f)));
        float h = h(rectF.height(), (cm.M(2.0f) * interpolation) + cm.M(kjf.a), hh9.l.getInterpolation(this.K)) / 2.0f;
        gh9 gh9Var = hh9.m;
        float h2 = h(rectF.width(), (cm.M(10.0f) * interpolation) + i(), gh9Var.getInterpolation(this.K));
        float f2 = h * 2.0f;
        float max = Math.max(h2, f2);
        float interpolation2 = (gh9Var.getInterpolation(this.K) * Math.min(cm.M(-12.0f) + this.J, (max - Math.max(rectF.width(), f2)) / 2.0f)) + rectF2.centerX() + h;
        float interpolation3 = ((rectF2.bottom - h) - 1.0f) - (hh9.n.getInterpolation(this.K) * ((cm.M(6.0f) * interpolation) + cm.M(38.0f)));
        RectF rectF3 = this.r;
        rectF3.left = interpolation2 - max;
        rectF3.top = interpolation3 - h;
        rectF3.right = interpolation2;
        rectF3.bottom = interpolation3 + h;
        if (this.U && !this.Q) {
            float h3 = h(cm.M(5.0f), cm.M(3.0f), hh9.o.getInterpolation(this.K));
            float f3 = rectF3.bottom + h3;
            double width = (rectF.width() / 2.0f) + h3;
            double abs = Math.abs(f3 - rectF.centerY());
            if (width <= abs) {
                sqrt = 0.0d;
            } else {
                sqrt = Math.sqrt((width * width) - (abs * abs));
            }
            float f4 = (float) sqrt;
            float centerX = rectF.centerX() - f4;
            boolean z2 = true;
            if (centerX < (rectF3.height() / 2.0f) + rectF3.left) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                PointF g = g(rectF.centerX(), rectF.centerY(), (rectF.height() / 2.0f) + h3, (rectF3.height() / 2.0f) + rectF3.left, rectF3.centerY(), (rectF3.height() / 2.0f) + h3, true);
                if (g != null) {
                    centerX = g.x;
                    f3 = g.y;
                } else {
                    this.U = false;
                }
            }
            RectF rectF4 = this.s;
            rectF4.set(centerX - h3, f3 - h3, centerX + h3, f3 + h3);
            float f5 = rectF3.bottom + h3;
            float centerX2 = rectF.centerX() + f4;
            if (centerX2 <= rectF3.right - (rectF3.height() / 2.0f)) {
                z2 = false;
            }
            if (z2) {
                PointF g2 = g(rectF.centerX(), rectF.centerY(), (rectF.height() / 2.0f) + h3, rectF3.right - (rectF3.height() / 2.0f), rectF3.centerY(), (rectF3.height() / 2.0f) + h3, false);
                if (g2 != null) {
                    centerX2 = g2.x;
                    f5 = g2.y;
                } else {
                    this.U = false;
                }
            }
            RectF rectF5 = this.w;
            rectF5.set(centerX2 - h3, f5 - h3, centerX2 + h3, f5 + h3);
            float abs2 = Math.abs(rectF4.centerX() - rectF5.centerX());
            float abs3 = Math.abs(rectF4.centerY() - rectF5.centerY());
            if (Math.sqrt((abs3 * abs3) + (abs2 * abs2)) <= (rectF5.width() + rectF4.width()) / 2.0f && this.U) {
                this.U = false;
            }
            if (this.U) {
                Path path = this.e;
                path.reset();
                float b = b(rectF.centerX(), rectF.centerY(), rectF5.centerX(), rectF5.centerY());
                float b2 = b(rectF.centerX(), rectF.centerY(), rectF4.centerX(), rectF4.centerY());
                a(path, rectF, b, b2, false, false);
                float f6 = -90.0f;
                if (z) {
                    f = b(rectF4.centerX(), rectF4.centerY(), (rectF3.height() / 2.0f) + rectF3.left, rectF3.centerY());
                } else {
                    f = -90.0f;
                }
                float k = k(b2);
                float f7 = f;
                a(path, rectF4, k, f7, true, true);
                if (!z) {
                    path.lineTo((rectF3.height() / 2.0f) + rectF3.left, rectF3.bottom);
                }
                float f8 = rectF3.left;
                float f9 = rectF3.bottom;
                RectF rectF6 = f0;
                rectF6.set(f8, rectF3.top, rectF3.height() + f8, f9);
                a(path, rectF6, k(f7), -90.0f, false, false);
                path.lineTo(rectF3.right - (rectF3.height() / 2.0f), rectF3.top);
                if (z2) {
                    f6 = b(rectF5.centerX(), rectF5.centerY(), rectF3.right - (rectF3.height() / 2.0f), rectF3.centerY());
                }
                rectF6.set(rectF3.right - rectF3.height(), rectF3.top, rectF3.right, rectF3.bottom);
                a(path, rectF6, -90.0f, k(f6), false, false);
                if (!z2) {
                    path.lineTo(rectF5.centerX(), rectF3.bottom);
                }
                a(path, rectF5, f6, k(b), true, true);
                path.close();
            }
        }
    }

    public final void d() {
        this.e0.start();
        this.S = true;
        if (this.Q && !this.X) {
            ym0 ym0Var = new ym0(new td8(this, (byte) 26));
            this.T = ym0Var;
            RectF rectF = this.r;
            ym0Var.b((int) rectF.width(), (int) (rectF.height() + cm.M(30.0f)), 4.0f, cm.M(10.0f));
        }
        invalidateSelf();
    }

    @Override
    public final void draw(Canvas canvas) {
        f(canvas, false, 255);
    }

    public final void e() {
        fh9[] fh9VarArr;
        this.H.setHideSideButtonByQuickShare(false);
        if (!this.X) {
            this.X = true;
            Bitmap bitmap = this.M;
            if (bitmap != null) {
                bitmap.recycle();
            }
            ym0 ym0Var = this.T;
            if (ym0Var != null) {
                ym0Var.a();
            }
            for (fh9 fh9Var : this.x) {
                ym0 ym0Var2 = fh9Var.f;
                if (ym0Var2 != null) {
                    ym0Var2.a();
                }
                ym0 ym0Var3 = fh9Var.e;
                if (ym0Var3 != null) {
                    ym0Var3.a();
                }
            }
        }
    }

    public final void f(android.graphics.Canvas r32, boolean r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ih9.f(android.graphics.Canvas, boolean, int):void");
    }

    @Override
    public final int getOpacity() {
        return 0;
    }

    public final int i() {
        return cm.M((53 * this.x.length) + 7);
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ObjectAnimator objectAnimator = this.d0;
        of9 of9Var = this.b;
        if (animator == objectAnimator) {
            this.H.setHideSideButtonByQuickShare(false);
            this.Q = true;
            invalidateSelf();
            if (this.R) {
                of9Var.run();
            }
        } else if (animator == this.e0) {
            this.R = true;
            invalidateSelf();
            d41 d41Var = this.a0;
            if (d41Var != null) {
                d41Var.a.setVisibility(0);
            }
            if (this.Q) {
                of9Var.run();
            }
        }
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
    }

    @Override
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override
    public final void onAnimationStart(Animator animator) {
    }

    @Override
    public final void setAlpha(int i) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
