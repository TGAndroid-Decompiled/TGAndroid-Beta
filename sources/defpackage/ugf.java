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
public final class ugf extends FrameLayout {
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
    public final ogb k0;
    public View.OnClickListener l0;
    public tgf m0;
    public WindowInsets n;
    public long n0;
    public final float r;
    final Path s;
    public final RectF w;
    public final Paint x;
    public final Drawable y;

    public ugf(Activity activity) {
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
        this.k0 = new ogb(this, (byte) 23);
        this.r = ViewConfiguration.get(activity).getScaledTouchSlop();
        setOutlineProvider(new cn0(this, (byte) 10));
        setClipToOutline(true);
        paint.setColor(ro2.p(-16777216, 102));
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
        ugf ugfVar;
        ugf ugfVar2;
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
                        ugfVar2 = this;
                        ugfVar2.e(f2, this.I, (int) (getMeasuredWidth() * 0.23f), (int) (getMeasuredHeight() * 0.23f), false);
                    } else {
                        ugfVar2 = this;
                    }
                    ugfVar2.Q = false;
                    ugfVar2.S = true;
                    float translationX = ugfVar2.getTranslationX();
                    float translationY = ugfVar2.getTranslationY();
                    ugfVar2.setTranslationX(0.0f);
                    ugfVar2.setTranslationY(0.0f);
                    ugfVar2.invalidate();
                    ValueAnimator valueAnimator = ugfVar2.h0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(ugfVar2.N, 1.0f);
                    ugfVar2.h0 = ofFloat;
                    ofFloat.addUpdateListener(ugfVar2.i0);
                    ugfVar2.h0.setDuration(300L);
                    ugfVar2.h0.start();
                    ugfVar2.animate().setListener(null).cancel();
                    ViewPropertyAnimator duration = ugfVar2.animate().scaleX(0.23f).scaleY(0.23f).translationX(translationX - ((ugfVar2.getMeasuredWidth() - (ugfVar2.getMeasuredWidth() * 0.23f)) / 2.0f)).translationY(translationY - ((ugfVar2.getMeasuredHeight() - (ugfVar2.getMeasuredHeight() * 0.23f)) / 2.0f)).alpha(1.0f).setStartDelay(0L).setDuration(300L);
                    h63 h63Var = h63.f;
                    duration.setInterpolator(h63Var).setListener(new jc4(ugfVar2, translationX, translationY, (byte) 1)).setInterpolator(h63Var).start();
                    return;
                }
                ugfVar = this;
            } else {
                ugfVar = this;
                if (z3) {
                    ugfVar.R = z;
                    float translationX2 = ugfVar.getTranslationX();
                    float translationY2 = ugfVar.getTranslationY();
                    ugfVar.f();
                    ugfVar.Q = false;
                    ugfVar.S = true;
                    ugfVar.requestLayout();
                    ugfVar.animate().setListener(null).cancel();
                    ugfVar.getViewTreeObserver().addOnPreDrawListener(new sgf(ugfVar, translationX2, translationY2));
                    return;
                }
                f = 0.0f;
            }
            ugfVar.N = f;
            ugfVar.Q = z;
            ugfVar.R = z;
            ugfVar.requestLayout();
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
        ugf ugfVar;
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
            ugfVar = this;
            ugfVar.e(this.H, this.I, getMeasuredWidth(), getMeasuredHeight(), false);
            ugfVar.H = -1.0f;
            ugfVar.I = -1.0f;
        } else {
            ugfVar = this;
        }
        super.dispatchDraw(canvas);
        if (!ugfVar.S) {
            boolean z = ugfVar.Q;
            boolean z2 = ugfVar.R;
            if (z != z2) {
                ugfVar.c(z2, true);
            }
        }
        int measuredWidth = ugfVar.getMeasuredWidth() >> 1;
        int measuredHeight = ugfVar.getMeasuredHeight() - ((int) ((nm.M(18.0f) * 1.0f) / ugfVar.getScaleY()));
        canvas.save();
        float f = measuredWidth;
        float f2 = measuredHeight;
        canvas.scale((1.0f / ugfVar.getScaleX()) * ugfVar.N * ugfVar.O, (1.0f / ugfVar.getScaleY()) * ugfVar.N * ugfVar.O, f, f2);
        canvas.drawCircle(f, f2, nm.M(14.0f), ugfVar.x);
        Drawable drawable = ugfVar.y;
        drawable.setBounds(mq1.z(2, measuredWidth, drawable), mq1.y(2, measuredHeight, drawable), mq1.w(2, measuredWidth, drawable), mq1.j(2, measuredHeight, drawable));
        drawable.draw(canvas);
        canvas.restore();
        if (ugfVar.S) {
            ugfVar.invalidate();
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
            float z2 = rh4.z((view.getMeasuredWidth() - this.J) - this.K, i, f, this.J);
            float z3 = rh4.z((view.getMeasuredHeight() - f3) - systemWindowInsetTop, i2, f2, systemWindowInsetTop);
            if (z) {
                animate().setListener(null).cancel();
                ViewPropertyAnimator alpha = animate().scaleX(1.0f).scaleY(1.0f).translationX(z2).translationY(z3).alpha(1.0f);
                if (this.P) {
                    j = 0;
                } else {
                    j = 150;
                }
                alpha.setStartDelay(j).setDuration(150L).setInterpolator(h63.f).start();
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
        tgf tgfVar = this.m0;
        if (tgfVar != null) {
            float f = this.N;
            ((wgf) tgfVar).b.h0.d(this.T, f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ugf.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setCornerRadius(float f) {
        this.U = f;
        invalidateOutline();
    }

    public void setDelegate(tgf tgfVar) {
        this.m0 = tgfVar;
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

    public void setRelativePosition(ugf ugfVar) {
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
        d(Math.min(1.0f, Math.max(0.0f, (ugfVar.getTranslationX() - this.J) / (((view.getMeasuredWidth() - this.J) - this.K) - ugfVar.getMeasuredWidth()))), Math.min(1.0f, Math.max(0.0f, (ugfVar.getTranslationY() - systemWindowInsetTop) / (((view.getMeasuredHeight() - systemWindowInsetBottom) - systemWindowInsetTop) - ugfVar.getMeasuredHeight()))));
    }

    public void setUiVisible(boolean z) {
        if (getParent() == null) {
            this.P = z;
        } else {
            this.P = z;
        }
    }
}
