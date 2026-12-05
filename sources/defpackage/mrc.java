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
public final class mrc extends FrameLayout {
    public float E;
    public float F;
    public float G;
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public float R;
    public boolean S;
    public boolean T;
    public int U;
    public float V;
    public float W;
    public float a;
    public float a0;
    public float b;
    public float b0;
    public float c;
    public boolean c0;
    public float d;
    public boolean d0;
    public boolean e;
    public ValueAnimator e0;
    public int f;
    public final af0 f0;
    public ValueAnimator g0;
    public int h;
    public final wwb h0;
    public View.OnClickListener i0;
    public lrc j0;
    public long k0;
    public WindowInsets n;
    public final float r;
    final Path s;
    public final RectF w;
    public final Paint x;
    public final Drawable y;

    public mrc(Activity activity) {
        super(activity);
        this.s = new Path();
        this.w = new RectF();
        new Paint(1);
        Paint paint = new Paint(1);
        this.x = paint;
        this.E = -1.0f;
        this.F = -1.0f;
        this.K = 0.0f;
        this.L = 0.0f;
        this.R = -1.0f;
        this.S = true;
        this.f0 = new af0(this, (byte) 17);
        this.h0 = new wwb(this, (byte) 15);
        this.r = ViewConfiguration.get(activity).getScaledTouchSlop();
        setOutlineProvider(new bm0(this, (byte) 8));
        setClipToOutline(true);
        paint.setColor(mo2.o(-16777216, 102));
        this.y = activity.getDrawable(2131230925);
    }

    public final void a() {
        f();
        float f = this.V;
        if (f >= 0.0f && !this.P) {
            e(f, this.W, getMeasuredWidth(), getMeasuredHeight(), true);
            this.V = -1.0f;
            this.W = -1.0f;
        }
    }

    public final void b() {
        WindowInsets windowInsets;
        float systemWindowInsetTop;
        WindowInsets windowInsets2;
        float systemWindowInsetBottom;
        if (getMeasuredWidth() > 0 && this.E < 0.0f) {
            ViewParent parent = getParent();
            if (parent == null) {
                return;
            }
            if (this.n == null) {
                systemWindowInsetTop = 0.0f;
            } else {
                systemWindowInsetTop = windowInsets.getSystemWindowInsetTop() + this.I;
            }
            if (this.n == null) {
                systemWindowInsetBottom = 0.0f;
            } else {
                systemWindowInsetBottom = windowInsets2.getSystemWindowInsetBottom() + this.J;
            }
            View view = (View) parent;
            this.V = (getTranslationX() - this.G) / (((view.getMeasuredWidth() - this.G) - this.H) - getMeasuredWidth());
            this.W = (getTranslationY() - systemWindowInsetTop) / (((view.getMeasuredHeight() - systemWindowInsetBottom) - systemWindowInsetTop) - getMeasuredHeight());
            this.V = Math.max(0.0f, Math.min(1.0f, this.V));
            this.W = Math.max(0.0f, Math.min(1.0f, this.W));
            return;
        }
        this.V = -1.0f;
        this.W = -1.0f;
    }

    public final void c(boolean z, boolean z2) {
        mrc mrcVar;
        mrc mrcVar2;
        if (getMeasuredWidth() <= 0 || getVisibility() != 0) {
            z2 = false;
        }
        float f = 1.0f;
        if (!z2) {
            if (this.N != z) {
                this.N = z;
                this.O = z;
                if (!z) {
                    f = 0.0f;
                }
                this.K = f;
                requestLayout();
                invalidateOutline();
            }
        } else if (this.P) {
            this.O = z;
        } else {
            boolean z3 = this.N;
            if (z) {
                if (!z3) {
                    this.N = true;
                    this.O = z;
                    f();
                    float f2 = this.E;
                    if (f2 >= 0.0f) {
                        mrcVar2 = this;
                        mrcVar2.e(f2, this.F, (int) (getMeasuredWidth() * 0.23f), (int) (getMeasuredHeight() * 0.23f), false);
                    } else {
                        mrcVar2 = this;
                    }
                    mrcVar2.N = false;
                    mrcVar2.P = true;
                    float translationX = mrcVar2.getTranslationX();
                    float translationY = mrcVar2.getTranslationY();
                    mrcVar2.setTranslationX(0.0f);
                    mrcVar2.setTranslationY(0.0f);
                    mrcVar2.invalidate();
                    ValueAnimator valueAnimator = mrcVar2.e0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(mrcVar2.K, 1.0f);
                    mrcVar2.e0 = ofFloat;
                    ofFloat.addUpdateListener(mrcVar2.f0);
                    mrcVar2.e0.setDuration(300L);
                    mrcVar2.e0.start();
                    mrcVar2.animate().setListener(null).cancel();
                    ViewPropertyAnimator duration = mrcVar2.animate().scaleX(0.23f).scaleY(0.23f).translationX(translationX - ((mrcVar2.getMeasuredWidth() - (mrcVar2.getMeasuredWidth() * 0.23f)) / 2.0f)).translationY(translationY - ((mrcVar2.getMeasuredHeight() - (mrcVar2.getMeasuredHeight() * 0.23f)) / 2.0f)).alpha(1.0f).setStartDelay(0L).setDuration(300L);
                    j63 j63Var = j63.f;
                    duration.setInterpolator(j63Var).setListener(new ra4(mrcVar2, translationX, translationY, (byte) 1)).setInterpolator(j63Var).start();
                    return;
                }
                mrcVar = this;
            } else {
                mrcVar = this;
                if (z3) {
                    mrcVar.O = z;
                    float translationX2 = mrcVar.getTranslationX();
                    float translationY2 = mrcVar.getTranslationY();
                    mrcVar.f();
                    mrcVar.N = false;
                    mrcVar.P = true;
                    mrcVar.requestLayout();
                    mrcVar.animate().setListener(null).cancel();
                    mrcVar.getViewTreeObserver().addOnPreDrawListener(new krc(mrcVar, translationX2, translationY2));
                    return;
                }
                f = 0.0f;
            }
            mrcVar.K = f;
            mrcVar.N = z;
            mrcVar.O = z;
            mrcVar.requestLayout();
        }
    }

    public final void d(float f, float f2) {
        ViewParent parent = getParent();
        if (this.N && parent != null && ((View) parent).getMeasuredWidth() <= 0 && getMeasuredWidth() != 0 && getMeasuredHeight() != 0) {
            e(f, f2, getMeasuredWidth(), getMeasuredHeight(), true);
            return;
        }
        this.E = f;
        this.F = f2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        mrc mrcVar;
        if (this.a0 >= 0.0f) {
            if (!this.d0) {
                animate().setListener(null).cancel();
            }
            setTranslationX(this.a0);
            setTranslationY(this.b0);
            if (!this.d0) {
                setScaleX(1.0f);
                setScaleY(1.0f);
                setAlpha(1.0f);
            }
            this.a0 = -1.0f;
            this.b0 = -1.0f;
        }
        if (this.E >= 0.0f && this.N && getMeasuredWidth() > 0) {
            mrcVar = this;
            mrcVar.e(this.E, this.F, getMeasuredWidth(), getMeasuredHeight(), false);
            mrcVar.E = -1.0f;
            mrcVar.F = -1.0f;
        } else {
            mrcVar = this;
        }
        super.dispatchDraw(canvas);
        if (!mrcVar.P) {
            boolean z = mrcVar.N;
            boolean z2 = mrcVar.O;
            if (z != z2) {
                mrcVar.c(z2, true);
            }
        }
        int measuredWidth = mrcVar.getMeasuredWidth() >> 1;
        int measuredHeight = mrcVar.getMeasuredHeight() - ((int) ((pl.M(18.0f) * 1.0f) / mrcVar.getScaleY()));
        canvas.save();
        float f = measuredWidth;
        float f2 = measuredHeight;
        canvas.scale((1.0f / mrcVar.getScaleX()) * mrcVar.K * mrcVar.L, (1.0f / mrcVar.getScaleY()) * mrcVar.K * mrcVar.L, f, f2);
        canvas.drawCircle(f, f2, pl.M(14.0f), mrcVar.x);
        Drawable drawable = mrcVar.y;
        drawable.setBounds(cq1.A(2, measuredWidth, drawable), cq1.z(2, measuredHeight, drawable), cq1.x(2, measuredWidth, drawable), cq1.j(2, measuredHeight, drawable));
        drawable.draw(canvas);
        canvas.restore();
        if (mrcVar.P) {
            mrcVar.invalidate();
        }
    }

    public final void e(float f, float f2, int i, int i2, boolean z) {
        WindowInsets windowInsets;
        float systemWindowInsetTop;
        WindowInsets windowInsets2;
        long j;
        ViewParent parent = getParent();
        if (parent != null && this.N && !this.P && this.S) {
            float f3 = 0.0f;
            if (this.n == null) {
                systemWindowInsetTop = 0.0f;
            } else {
                systemWindowInsetTop = windowInsets.getSystemWindowInsetTop() + this.I;
            }
            if (this.n != null) {
                f3 = windowInsets2.getSystemWindowInsetBottom() + this.J;
            }
            View view = (View) parent;
            float A = tg4.A((view.getMeasuredWidth() - this.G) - this.H, i, f, this.G);
            float A2 = tg4.A((view.getMeasuredHeight() - f3) - systemWindowInsetTop, i2, f2, systemWindowInsetTop);
            if (z) {
                animate().setListener(null).cancel();
                ViewPropertyAnimator alpha = animate().scaleX(1.0f).scaleY(1.0f).translationX(A).translationY(A2).alpha(1.0f);
                if (this.M) {
                    j = 0;
                } else {
                    j = 150;
                }
                alpha.setStartDelay(j).setDuration(150L).setInterpolator(j63.f).start();
                return;
            }
            if (!this.T) {
                animate().setListener(null).cancel();
                setScaleX(1.0f);
                setScaleY(1.0f);
                animate().alpha(1.0f).setDuration(150L).start();
            }
            setTranslationX(A);
            setTranslationY(A2);
        }
    }

    public final void f() {
        int M;
        float f = 16.0f;
        this.G = pl.M(16.0f);
        this.H = pl.M(16.0f);
        if (this.M) {
            M = pl.M(60.0f);
        } else {
            M = pl.M(16.0f);
        }
        this.I = M;
        if (this.M) {
            f = 100.0f;
        }
        this.J = pl.M(f) + this.U;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        this.Q = false;
        if (this.N) {
            size = (int) (size * 0.23f);
            size2 = (int) (size2 * 0.23f);
            this.Q = true;
        } else if (!this.c0) {
            setTranslationX(0.0f);
            setTranslationY(0.0f);
        }
        lrc lrcVar = this.j0;
        if (lrcVar != null) {
            float f = this.K;
            ((orc) lrcVar).b.e0.d(this.Q, f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        if (getMeasuredHeight() != this.f && getMeasuredWidth() != this.h) {
            this.s.reset();
            RectF rectF = this.w;
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            this.s.addRoundRect(rectF, pl.M(4.0f), pl.M(4.0f), Path.Direction.CW);
            this.s.toggleInverseFillType();
        }
        this.f = getMeasuredHeight();
        this.h = getMeasuredWidth();
        f();
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mrc.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setCornerRadius(float f) {
        this.R = f;
        invalidateOutline();
    }

    public void setDelegate(lrc lrcVar) {
        this.j0 = lrcVar;
    }

    public void setInsets(WindowInsets windowInsets) {
        this.n = windowInsets;
    }

    public void setIsActive(boolean z) {
        this.S = z;
    }

    public void setOnTapListener(View.OnClickListener onClickListener) {
        this.i0 = onClickListener;
    }

    public void setRelativePosition(mrc mrcVar) {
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
            systemWindowInsetTop = windowInsets.getSystemWindowInsetTop() + this.I;
        }
        if (this.n == null) {
            systemWindowInsetBottom = 0.0f;
        } else {
            systemWindowInsetBottom = windowInsets2.getSystemWindowInsetBottom() + this.J;
        }
        View view = (View) parent;
        d(Math.min(1.0f, Math.max(0.0f, (mrcVar.getTranslationX() - this.G) / (((view.getMeasuredWidth() - this.G) - this.H) - mrcVar.getMeasuredWidth()))), Math.min(1.0f, Math.max(0.0f, (mrcVar.getTranslationY() - systemWindowInsetTop) / (((view.getMeasuredHeight() - systemWindowInsetBottom) - systemWindowInsetTop) - mrcVar.getMeasuredHeight()))));
    }

    public void setUiVisible(boolean z) {
        if (getParent() == null) {
            this.M = z;
        } else {
            this.M = z;
        }
    }
}
