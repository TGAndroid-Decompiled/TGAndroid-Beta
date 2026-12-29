package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.WindowInsets;
import android.widget.FrameLayout;
public final class skf extends FrameLayout {
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public float M;
    public float N;
    public float O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public float U;
    public boolean V;
    public boolean W;
    public float a;
    public int a0;
    public float b;
    public float b0;
    public float c;
    public float c0;
    public float d;
    public float d0;
    public boolean e;
    public float e0;
    public int f;
    public boolean f0;
    public boolean g0;
    public int h;
    public ValueAnimator h0;
    public final bg0 i0;
    public ValueAnimator j0;
    public final jib k0;
    public View.OnClickListener l0;
    public rkf m0;
    public WindowInsets n;
    public long n0;
    public final float r;
    final Path s;
    public final RectF w;
    public final Paint x;
    public final Drawable y;

    public skf(Activity activity) {
        super(activity);
        this.s = new Path();
        this.w = new RectF();
        new Paint(1);
        Paint paint = new Paint(1);
        this.x = paint;
        this.H = -1.0f;
        this.I = -1.0f;
        this.N = 0.0f;
        this.O = 0.0f;
        this.U = -1.0f;
        this.V = true;
        this.i0 = new bg0(this, (byte) 16);
        this.k0 = new jib(this, (byte) 23);
        this.r = ViewConfiguration.get(activity).getScaledTouchSlop();
        setOutlineProvider(new cn0(this, (byte) 10));
        setClipToOutline(true);
        paint.setColor(so2.p(-16777216, 102));
        this.y = activity.getDrawable(2131230926);
    }

    public final void a() {
        f();
        float f = this.b0;
        if (f >= 0.0f && !this.S) {
            e(f, this.c0, getMeasuredWidth(), getMeasuredHeight(), true);
            this.b0 = -1.0f;
            this.c0 = -1.0f;
        }
    }

    public final void b() {
        WindowInsets windowInsets;
        float systemWindowInsetTop;
        WindowInsets windowInsets2;
        float systemWindowInsetBottom;
        if (getMeasuredWidth() > 0 && this.H < 0.0f) {
            ViewParent parent = getParent();
            if (parent == null) {
                return;
            }
            if (this.n == null) {
                systemWindowInsetTop = 0.0f;
            } else {
                systemWindowInsetTop = windowInsets.getSystemWindowInsetTop() + this.L;
            }
            if (this.n == null) {
                systemWindowInsetBottom = 0.0f;
            } else {
                systemWindowInsetBottom = windowInsets2.getSystemWindowInsetBottom() + this.M;
            }
            View view = (View) parent;
            this.b0 = (getTranslationX() - this.J) / (((view.getMeasuredWidth() - this.J) - this.K) - getMeasuredWidth());
            this.c0 = (getTranslationY() - systemWindowInsetTop) / (((view.getMeasuredHeight() - systemWindowInsetBottom) - systemWindowInsetTop) - getMeasuredHeight());
            this.b0 = Math.max(0.0f, Math.min(1.0f, this.b0));
            this.c0 = Math.max(0.0f, Math.min(1.0f, this.c0));
            return;
        }
        this.b0 = -1.0f;
        this.c0 = -1.0f;
    }

    public final void c(boolean z, boolean z2) {
        skf skfVar;
        skf skfVar2;
        if (getMeasuredWidth() <= 0 || getVisibility() != 0) {
            z2 = false;
        }
        float f = 1.0f;
        if (!z2) {
            if (this.Q != z) {
                this.Q = z;
                this.R = z;
                if (!z) {
                    f = 0.0f;
                }
                this.N = f;
                requestLayout();
                invalidateOutline();
            }
        } else if (this.S) {
            this.R = z;
        } else {
            boolean z3 = this.Q;
            if (z) {
                if (!z3) {
                    this.Q = true;
                    this.R = z;
                    f();
                    float f2 = this.H;
                    if (f2 >= 0.0f) {
                        skfVar2 = this;
                        skfVar2.e(f2, this.I, (int) (getMeasuredWidth() * 0.23f), (int) (getMeasuredHeight() * 0.23f), false);
                    } else {
                        skfVar2 = this;
                    }
                    skfVar2.Q = false;
                    skfVar2.S = true;
                    float translationX = skfVar2.getTranslationX();
                    float translationY = skfVar2.getTranslationY();
                    skfVar2.setTranslationX(0.0f);
                    skfVar2.setTranslationY(0.0f);
                    skfVar2.invalidate();
                    ValueAnimator valueAnimator = skfVar2.h0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(skfVar2.N, 1.0f);
                    skfVar2.h0 = ofFloat;
                    ofFloat.addUpdateListener(skfVar2.i0);
                    skfVar2.h0.setDuration(300L);
                    skfVar2.h0.start();
                    skfVar2.animate().setListener(null).cancel();
                    ViewPropertyAnimator duration = skfVar2.animate().scaleX(0.23f).scaleY(0.23f).translationX(translationX - ((skfVar2.getMeasuredWidth() - (skfVar2.getMeasuredWidth() * 0.23f)) / 2.0f)).translationY(translationY - ((skfVar2.getMeasuredHeight() - (skfVar2.getMeasuredHeight() * 0.23f)) / 2.0f)).alpha(1.0f).setStartDelay(0L).setDuration(300L);
                    i63 i63Var = i63.f;
                    duration.setInterpolator(i63Var).setListener(new kc4(skfVar2, translationX, translationY, (byte) 1)).setInterpolator(i63Var).start();
                    return;
                }
                skfVar = this;
            } else {
                skfVar = this;
                if (z3) {
                    skfVar.R = z;
                    float translationX2 = skfVar.getTranslationX();
                    float translationY2 = skfVar.getTranslationY();
                    skfVar.f();
                    skfVar.Q = false;
                    skfVar.S = true;
                    skfVar.requestLayout();
                    skfVar.animate().setListener(null).cancel();
                    skfVar.getViewTreeObserver().addOnPreDrawListener(new qkf(skfVar, translationX2, translationY2));
                    return;
                }
                f = 0.0f;
            }
            skfVar.N = f;
            skfVar.Q = z;
            skfVar.R = z;
            skfVar.requestLayout();
        }
    }

    public final void d(float f, float f2) {
        ViewParent parent = getParent();
        if (this.Q && parent != null && ((View) parent).getMeasuredWidth() <= 0 && getMeasuredWidth() != 0 && getMeasuredHeight() != 0) {
            e(f, f2, getMeasuredWidth(), getMeasuredHeight(), true);
            return;
        }
        this.H = f;
        this.I = f2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        skf skfVar;
        if (this.d0 >= 0.0f) {
            if (!this.g0) {
                animate().setListener(null).cancel();
            }
            setTranslationX(this.d0);
            setTranslationY(this.e0);
            if (!this.g0) {
                setScaleX(1.0f);
                setScaleY(1.0f);
                setAlpha(1.0f);
            }
            this.d0 = -1.0f;
            this.e0 = -1.0f;
        }
        if (this.H >= 0.0f && this.Q && getMeasuredWidth() > 0) {
            skfVar = this;
            skfVar.e(this.H, this.I, getMeasuredWidth(), getMeasuredHeight(), false);
            skfVar.H = -1.0f;
            skfVar.I = -1.0f;
        } else {
            skfVar = this;
        }
        super.dispatchDraw(canvas);
        if (!skfVar.S) {
            boolean z = skfVar.Q;
            boolean z2 = skfVar.R;
            if (z != z2) {
                skfVar.c(z2, true);
            }
        }
        int measuredWidth = skfVar.getMeasuredWidth() >> 1;
        int measuredHeight = skfVar.getMeasuredHeight() - ((int) ((nm.M(18.0f) * 1.0f) / skfVar.getScaleY()));
        canvas.save();
        float f = measuredWidth;
        float f2 = measuredHeight;
        canvas.scale((1.0f / skfVar.getScaleX()) * skfVar.N * skfVar.O, (1.0f / skfVar.getScaleY()) * skfVar.N * skfVar.O, f, f2);
        canvas.drawCircle(f, f2, nm.M(14.0f), skfVar.x);
        Drawable drawable = skfVar.y;
        drawable.setBounds(oq1.z(2, measuredWidth, drawable), oq1.y(2, measuredHeight, drawable), oq1.w(2, measuredWidth, drawable), oq1.j(2, measuredHeight, drawable));
        drawable.draw(canvas);
        canvas.restore();
        if (skfVar.S) {
            skfVar.invalidate();
        }
    }

    public final void e(float f, float f2, int i, int i2, boolean z) {
        WindowInsets windowInsets;
        float systemWindowInsetTop;
        WindowInsets windowInsets2;
        long j;
        ViewParent parent = getParent();
        if (parent != null && this.Q && !this.S && this.V) {
            float f3 = 0.0f;
            if (this.n == null) {
                systemWindowInsetTop = 0.0f;
            } else {
                systemWindowInsetTop = windowInsets.getSystemWindowInsetTop() + this.L;
            }
            if (this.n != null) {
                f3 = windowInsets2.getSystemWindowInsetBottom() + this.M;
            }
            View view = (View) parent;
            float z2 = sh4.z((view.getMeasuredWidth() - this.J) - this.K, i, f, this.J);
            float z3 = sh4.z((view.getMeasuredHeight() - f3) - systemWindowInsetTop, i2, f2, systemWindowInsetTop);
            if (z) {
                animate().setListener(null).cancel();
                ViewPropertyAnimator alpha = animate().scaleX(1.0f).scaleY(1.0f).translationX(z2).translationY(z3).alpha(1.0f);
                if (this.P) {
                    j = 0;
                } else {
                    j = 150;
                }
                alpha.setStartDelay(j).setDuration(150L).setInterpolator(i63.f).start();
                return;
            }
            if (!this.W) {
                animate().setListener(null).cancel();
                setScaleX(1.0f);
                setScaleY(1.0f);
                animate().alpha(1.0f).setDuration(150L).start();
            }
            setTranslationX(z2);
            setTranslationY(z3);
        }
    }

    public final void f() {
        int M;
        float f = 16.0f;
        this.J = nm.M(16.0f);
        this.K = nm.M(16.0f);
        if (this.P) {
            M = nm.M(60.0f);
        } else {
            M = nm.M(16.0f);
        }
        this.L = M;
        if (this.P) {
            f = 100.0f;
        }
        this.M = nm.M(f) + this.a0;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        this.T = false;
        if (this.Q) {
            size = (int) (size * 0.23f);
            size2 = (int) (size2 * 0.23f);
            this.T = true;
        } else if (!this.f0) {
            setTranslationX(0.0f);
            setTranslationY(0.0f);
        }
        rkf rkfVar = this.m0;
        if (rkfVar != null) {
            float f = this.N;
            ((ukf) rkfVar).b.h0.d(this.T, f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        if (getMeasuredHeight() != this.f && getMeasuredWidth() != this.h) {
            this.s.reset();
            RectF rectF = this.w;
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            this.s.addRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), Path.Direction.CW);
            this.s.toggleInverseFillType();
        }
        this.f = getMeasuredHeight();
        this.h = getMeasuredWidth();
        f();
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.skf.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setCornerRadius(float f) {
        this.U = f;
        invalidateOutline();
    }

    public void setDelegate(rkf rkfVar) {
        this.m0 = rkfVar;
    }

    public void setInsets(WindowInsets windowInsets) {
        this.n = windowInsets;
    }

    public void setIsActive(boolean z) {
        this.V = z;
    }

    public void setOnTapListener(View.OnClickListener onClickListener) {
        this.l0 = onClickListener;
    }

    public void setRelativePosition(skf skfVar) {
        WindowInsets windowInsets;
        float systemWindowInsetTop;
        WindowInsets windowInsets2;
        float systemWindowInsetBottom;
        ViewParent parent = getParent();
        if (parent == null) {
            return;
        }
        if (this.n == null) {
            systemWindowInsetTop = 0.0f;
        } else {
            systemWindowInsetTop = windowInsets.getSystemWindowInsetTop() + this.L;
        }
        if (this.n == null) {
            systemWindowInsetBottom = 0.0f;
        } else {
            systemWindowInsetBottom = windowInsets2.getSystemWindowInsetBottom() + this.M;
        }
        View view = (View) parent;
        d(Math.min(1.0f, Math.max(0.0f, (skfVar.getTranslationX() - this.J) / (((view.getMeasuredWidth() - this.J) - this.K) - skfVar.getMeasuredWidth()))), Math.min(1.0f, Math.max(0.0f, (skfVar.getTranslationY() - systemWindowInsetTop) / (((view.getMeasuredHeight() - systemWindowInsetBottom) - systemWindowInsetTop) - skfVar.getMeasuredHeight()))));
    }

    public void setUiVisible(boolean z) {
        if (getParent() == null) {
            this.P = z;
        } else {
            this.P = z;
        }
    }
}
