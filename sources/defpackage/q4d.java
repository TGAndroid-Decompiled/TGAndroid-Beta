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
public final class q4d extends FrameLayout {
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
    public final wf0 i0;
    public ValueAnimator j0;
    public final grb k0;
    public View.OnClickListener l0;
    public p4d m0;
    public WindowInsets n;
    public long n0;
    public final float r;
    final Path s;
    public final RectF w;
    public final Paint x;
    public final Drawable y;

    public q4d(Activity activity) {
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
        this.i0 = new wf0(this, (byte) 16);
        this.k0 = new grb(this, (byte) 21);
        this.r = ViewConfiguration.get(activity).getScaledTouchSlop();
        setOutlineProvider(new bn0(this, (byte) 9));
        setClipToOutline(true);
        paint.setColor(lq2.o(-16777216, 102));
        this.y = activity.getDrawable(2131230925);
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
        q4d q4dVar;
        q4d q4dVar2;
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
                        q4dVar2 = this;
                        q4dVar2.e(f2, this.I, (int) (getMeasuredWidth() * 0.23f), (int) (getMeasuredHeight() * 0.23f), false);
                    } else {
                        q4dVar2 = this;
                    }
                    q4dVar2.Q = false;
                    q4dVar2.S = true;
                    float translationX = q4dVar2.getTranslationX();
                    float translationY = q4dVar2.getTranslationY();
                    q4dVar2.setTranslationX(0.0f);
                    q4dVar2.setTranslationY(0.0f);
                    q4dVar2.invalidate();
                    ValueAnimator valueAnimator = q4dVar2.h0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(q4dVar2.N, 1.0f);
                    q4dVar2.h0 = ofFloat;
                    ofFloat.addUpdateListener(q4dVar2.i0);
                    q4dVar2.h0.setDuration(300L);
                    q4dVar2.h0.start();
                    q4dVar2.animate().setListener(null).cancel();
                    ViewPropertyAnimator duration = q4dVar2.animate().scaleX(0.23f).scaleY(0.23f).translationX(translationX - ((q4dVar2.getMeasuredWidth() - (q4dVar2.getMeasuredWidth() * 0.23f)) / 2.0f)).translationY(translationY - ((q4dVar2.getMeasuredHeight() - (q4dVar2.getMeasuredHeight() * 0.23f)) / 2.0f)).alpha(1.0f).setStartDelay(0L).setDuration(300L);
                    i83 i83Var = i83.f;
                    duration.setInterpolator(i83Var).setListener(new cf4(q4dVar2, translationX, translationY, (byte) 1)).setInterpolator(i83Var).start();
                    return;
                }
                q4dVar = this;
            } else {
                q4dVar = this;
                if (z3) {
                    q4dVar.R = z;
                    float translationX2 = q4dVar.getTranslationX();
                    float translationY2 = q4dVar.getTranslationY();
                    q4dVar.f();
                    q4dVar.Q = false;
                    q4dVar.S = true;
                    q4dVar.requestLayout();
                    q4dVar.animate().setListener(null).cancel();
                    q4dVar.getViewTreeObserver().addOnPreDrawListener(new o4d(q4dVar, translationX2, translationY2));
                    return;
                }
                f = 0.0f;
            }
            q4dVar.N = f;
            q4dVar.Q = z;
            q4dVar.R = z;
            q4dVar.requestLayout();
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
        q4d q4dVar;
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
            q4dVar = this;
            q4dVar.e(this.H, this.I, getMeasuredWidth(), getMeasuredHeight(), false);
            q4dVar.H = -1.0f;
            q4dVar.I = -1.0f;
        } else {
            q4dVar = this;
        }
        super.dispatchDraw(canvas);
        if (!q4dVar.S) {
            boolean z = q4dVar.Q;
            boolean z2 = q4dVar.R;
            if (z != z2) {
                q4dVar.c(z2, true);
            }
        }
        int measuredWidth = q4dVar.getMeasuredWidth() >> 1;
        int measuredHeight = q4dVar.getMeasuredHeight() - ((int) ((cm.M(18.0f) * 1.0f) / q4dVar.getScaleY()));
        canvas.save();
        float f = measuredWidth;
        float f2 = measuredHeight;
        canvas.scale((1.0f / q4dVar.getScaleX()) * q4dVar.N * q4dVar.O, (1.0f / q4dVar.getScaleY()) * q4dVar.N * q4dVar.O, f, f2);
        canvas.drawCircle(f, f2, cm.M(14.0f), q4dVar.x);
        Drawable drawable = q4dVar.y;
        drawable.setBounds(fr1.z(2, measuredWidth, drawable), fr1.y(2, measuredHeight, drawable), fr1.w(2, measuredWidth, drawable), fr1.j(2, measuredHeight, drawable));
        drawable.draw(canvas);
        canvas.restore();
        if (q4dVar.S) {
            q4dVar.invalidate();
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
            float z2 = nk4.z((view.getMeasuredWidth() - this.J) - this.K, i, f, this.J);
            float z3 = nk4.z((view.getMeasuredHeight() - f3) - systemWindowInsetTop, i2, f2, systemWindowInsetTop);
            if (z) {
                animate().setListener(null).cancel();
                ViewPropertyAnimator alpha = animate().scaleX(1.0f).scaleY(1.0f).translationX(z2).translationY(z3).alpha(1.0f);
                if (this.P) {
                    j = 0;
                } else {
                    j = 150;
                }
                alpha.setStartDelay(j).setDuration(150L).setInterpolator(i83.f).start();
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
        this.J = cm.M(16.0f);
        this.K = cm.M(16.0f);
        if (this.P) {
            M = cm.M(60.0f);
        } else {
            M = cm.M(16.0f);
        }
        this.L = M;
        if (this.P) {
            f = 100.0f;
        }
        this.M = cm.M(f) + this.a0;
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
        p4d p4dVar = this.m0;
        if (p4dVar != null) {
            float f = this.N;
            ((s4d) p4dVar).b.h0.d(this.T, f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        if (getMeasuredHeight() != this.f && getMeasuredWidth() != this.h) {
            this.s.reset();
            RectF rectF = this.w;
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            this.s.addRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), Path.Direction.CW);
            this.s.toggleInverseFillType();
        }
        this.f = getMeasuredHeight();
        this.h = getMeasuredWidth();
        f();
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q4d.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setCornerRadius(float f) {
        this.U = f;
        invalidateOutline();
    }

    public void setDelegate(p4d p4dVar) {
        this.m0 = p4dVar;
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

    public void setRelativePosition(q4d q4dVar) {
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
        d(Math.min(1.0f, Math.max(0.0f, (q4dVar.getTranslationX() - this.J) / (((view.getMeasuredWidth() - this.J) - this.K) - q4dVar.getMeasuredWidth()))), Math.min(1.0f, Math.max(0.0f, (q4dVar.getTranslationY() - systemWindowInsetTop) / (((view.getMeasuredHeight() - systemWindowInsetBottom) - systemWindowInsetTop) - q4dVar.getMeasuredHeight()))));
    }

    public void setUiVisible(boolean z) {
        if (getParent() == null) {
            this.P = z;
        } else {
            this.P = z;
        }
    }
}
