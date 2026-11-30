package defpackage;

import android.animation.ValueAnimator;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.os.SystemClock;
import android.view.Display;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
public final class uu9 extends FrameLayout {
    public float E;
    public int F;
    public boolean G;
    public boolean H;
    public int I;
    public float J;
    public final Paint K;
    public boolean L;
    public float M;
    public float N;
    public boolean O;
    public final vu9 P;
    public final Paint a;
    public final Paint b;
    public BlurMaskFilter c;
    public final RectF d;
    public final Rect e;
    public final Point f;
    public final int h;
    public VelocityTracker n;
    public final OverScroller r;
    public final tu9 s;
    public final int w;
    public final int x;
    public float y;

    public uu9(vu9 vu9Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.P = vu9Var;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.d = new RectF();
        this.e = new Rect();
        this.f = new Point();
        this.s = new tu9(this, (byte) 1);
        this.K = new Paint(1);
        setWillNotDraw(false);
        paint.setColor(-14933463);
        this.h = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
        this.r = new OverScroller(launchActivity);
        this.w = ViewConfiguration.get(launchActivity).getScaledMinimumFlingVelocity();
        this.x = ViewConfiguration.get(launchActivity).getScaledMaximumFlingVelocity();
    }

    public final void a(float f, long j, cu9 cu9Var) {
        float max = Math.max(-f(), f);
        b();
        vu9 vu9Var = this.P;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(vu9Var.i0 + vu9Var.j0, max);
        vu9Var.k0 = ofFloat;
        ofFloat.setDuration(j);
        vu9Var.k0.setInterpolator(v43.h);
        vu9Var.k0.addUpdateListener(new q79(this, (byte) 7));
        vu9Var.k0.addListener(new qw(this, cu9Var, (byte) 10));
        vu9Var.k0.start();
    }

    public final void b() {
        vu9 vu9Var = this.P;
        pta ptaVar = vu9Var.l0;
        if (ptaVar != null) {
            vu9Var.l0 = null;
            ptaVar.d();
        }
        OverScroller overScroller = this.r;
        if (!overScroller.isFinished()) {
            overScroller.abortAnimation();
            removeCallbacks(this.s);
        }
        ValueAnimator valueAnimator = vu9Var.k0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            vu9Var.k0 = null;
        }
    }

    public final int c(MotionEvent motionEvent) {
        vu9 vu9Var = this.P;
        if (vu9Var.T && motionEvent.getPointerCount() >= 2) {
            return 3;
        }
        float rawY = motionEvent.getRawY() - this.E;
        if (Math.abs(rawY) > this.h && Math.abs(rawY) > Math.abs(motionEvent.getX() - this.y)) {
            if (vu9Var.T) {
                return 2;
            }
            return 1;
        }
        return 0;
    }

    public final void d(Canvas canvas) {
        vu9 vu9Var = this.P;
        float f = vu9Var.U;
        if (f < 1.0f) {
            float g = g();
            float min = Math.min(1.0f, g / Math.max(1, vu9Var.R.b)) * vu9Var.g0;
            RectF rectF = this.d;
            rectF.set(0.0f, g, getWidth(), getHeight() + vu9Var.g0);
            canvas.drawRoundRect(rectF, min, min, this.a);
            if ((vu9Var.z0 != 0 || vu9Var.A0 != 0) && Build.VERSION.SDK_INT >= 28) {
                float f2 = vu9Var.j0 * 0.5f;
                Rect rect = this.e;
                rectF.set(rect.left, rect.top + f2, rect.right, rect.bottom + f2);
                BlurMaskFilter blurMaskFilter = this.c;
                Paint paint = this.b;
                if (blurMaskFilter == null) {
                    BlurMaskFilter blurMaskFilter2 = new BlurMaskFilter(hl.M(36.0f), BlurMaskFilter.Blur.NORMAL);
                    this.c = blurMaskFilter2;
                    paint.setMaskFilter(blurMaskFilter2);
                }
                paint.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF.bottom, vu9Var.z0 | (-16777216), vu9Var.A0 | (-16777216), Shader.TileMode.CLAMP));
                paint.setAlpha((int) ((1.0f - f) * (Color.alpha(vu9Var.z0) / 255.0f) * 176.0f));
                canvas.drawRoundRect(rectF, hl.M(12.0f), hl.M(12.0f), paint);
            }
        }
        if (f > 0.0f) {
            canvas.drawColor(fn2.o(-16777216, (int) (f * 255.0f)));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        su9 su9Var;
        vu9 vu9Var = this.P;
        uu9 uu9Var = vu9Var.f;
        if (Build.VERSION.SDK_INT >= 31 && (su9Var = vu9Var.s) != null && uu9Var != null) {
            su9Var.a(uu9Var.getWidth(), uu9Var.getHeight());
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        float f;
        boolean z = false;
        this.F = 0;
        vu9 vu9Var = this.P;
        TextureView textureView = vu9Var.n;
        int height = textureView.getHeight();
        if (vu9Var.g() && height > 0 && vu9Var.c0 > vu9Var.b0) {
            float scaleX = textureView.getScaleX();
            float f2 = height;
            float f3 = f2 * scaleX;
            if (Math.abs(f3 - vu9Var.c0) < Math.abs(f3 - vu9Var.b0)) {
                z = true;
            }
            if (z) {
                f = vu9Var.c0;
            } else {
                f = vu9Var.b0;
            }
            float f4 = f / f2;
            float width = textureView.getWidth() / 2.0f;
            float f5 = f2 / 2.0f;
            float f6 = 1.0f - scaleX;
            textureView.setTranslationX(((textureView.getPivotX() - width) * f6) + textureView.getTranslationX());
            textureView.setTranslationY(((textureView.getPivotY() - f5) * f6) + textureView.getTranslationY());
            textureView.setPivotX(width);
            textureView.setPivotY(f5);
            ValueAnimator valueAnimator = vu9Var.Y;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                vu9Var.Y = null;
            }
            vu9Var.W = z;
            textureView.animate().scaleX(f4).scaleY(f4).translationX(0.0f).translationY(0.0f).setDuration(220L).setInterpolator(v43.f).withEndAction(new x68((byte) 8, this, z)).start();
            vu9Var.j();
            return;
        }
        textureView.animate().scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).setDuration(220L).setInterpolator(v43.f).start();
        vu9Var.j();
    }

    public final float f() {
        return Math.max(1, this.P.e0);
    }

    public final int g() {
        vu9 vu9Var = this.P;
        return Math.max(0, Math.round(Math.min(0.0f, vu9Var.i0) + vu9Var.e0));
    }

    public final boolean h(float f) {
        if (!this.P.T && f < g()) {
            return true;
        }
        return false;
    }

    public final void i() {
        float f;
        this.F = 0;
        vu9 vu9Var = this.P;
        float f2 = 0.0f;
        vu9Var.j0 = 0.0f;
        vu9Var.F.setTranslationY(0.0f);
        FrameLayout frameLayout = vu9Var.h;
        frameLayout.animate().cancel();
        frameLayout.setTranslationY(0.0f);
        TextureView textureView = vu9Var.n;
        textureView.animate().cancel();
        textureView.setScaleX(1.0f);
        textureView.setScaleY(1.0f);
        textureView.setTranslationX(0.0f);
        textureView.setTranslationY(0.0f);
        this.L = false;
        if (vu9Var.Y == null) {
            float f3 = vu9Var.X;
            boolean z = vu9Var.W;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (f3 != f) {
                if (z) {
                    f2 = 1.0f;
                }
                vu9Var.X = f2;
                requestLayout();
            }
        }
    }

    public final void j(float f) {
        float max = Math.max(-f(), f);
        vu9 vu9Var = this.P;
        float f2 = vu9Var.i0;
        if (f2 != max) {
            float max2 = Math.max(0.0f, Math.min(1.0f, (-f2) / f()));
            vu9Var.i0 = max;
            setTranslationY(Math.max(0.0f, max));
            vu9Var.u();
            if (max2 != Math.max(0.0f, Math.min(1.0f, (-vu9Var.i0) / f()))) {
                requestLayout();
                invalidate();
                vu9Var.t();
            }
        }
    }

    public final void k(float f) {
        float f2 = -f();
        float min = Math.min(0.0f, f - f2);
        j(Math.max(f2, f));
        vu9 vu9Var = this.P;
        if (vu9Var.j0 != min) {
            vu9Var.j0 = min;
            if (!vu9Var.T) {
                float f3 = min * 0.5f;
                vu9Var.F.setTranslationY(f3);
                vu9Var.h.setTranslationY(f3);
                invalidate();
            }
        }
    }

    public final void l(float f, float f2, float f3) {
        b();
        vu9 vu9Var = this.P;
        pta ptaVar = new pta(new yl4(vu9Var.i0 + vu9Var.j0));
        ptaVar.m = dp1.j(f, f3, 1.0f);
        ptaVar.a = f2;
        ptaVar.f(1.0f);
        ptaVar.b(new h10(this, (byte) 15));
        ptaVar.a(new k22(this, f, (byte) 1));
        vu9Var.l0 = ptaVar;
        ptaVar.h();
    }

    public final void m(int i, MotionEvent motionEvent) {
        vu9 vu9Var = this.P;
        FrameLayout frameLayout = vu9Var.h;
        TextureView textureView = vu9Var.n;
        this.F = i;
        if (i == 1) {
            b();
            this.E = motionEvent.getRawY() - (vu9Var.i0 + vu9Var.j0);
            VelocityTracker velocityTracker = this.n;
            if (velocityTracker == null) {
                velocityTracker = VelocityTracker.obtain();
                this.n = velocityTracker;
            }
            velocityTracker.clear();
        } else if (i == 2) {
            this.E = motionEvent.getRawY();
        } else if (i == 3) {
            this.J = Math.max(1.0f, (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0)));
            this.M = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
            this.N = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
            textureView.animate().cancel();
            textureView.setPivotX((this.M - frameLayout.getLeft()) - textureView.getLeft());
            textureView.setPivotY((this.N - frameLayout.getTop()) - textureView.getTop());
            frameLayout.setTranslationY(0.0f);
            hl.r(vu9Var.q0);
        }
    }

    @Override
    public final void onDescendantInvalidated(View view, View view2) {
        su9 su9Var;
        super.onDescendantInvalidated(view, view2);
        vu9 vu9Var = this.P;
        if (view2 == vu9Var.n) {
            if (vu9Var.F0 >= 0) {
                float min = Math.min(1.0f, ((float) (SystemClock.uptimeMillis() - vu9Var.F0)) / 600.0f);
                float cos = ((float) (Math.cos((min + 1.0f) * 3.141592653589793d) / 2.0d)) + 0.5f;
                vu9Var.z0 = fn2.f(cos, vu9Var.B0, vu9Var.D0);
                vu9Var.A0 = fn2.f(cos, vu9Var.C0, vu9Var.E0);
                if (min >= 1.0f) {
                    vu9Var.F0 = -1L;
                }
                invalidate();
            }
            uu9 uu9Var = vu9Var.f;
            if (Build.VERSION.SDK_INT >= 31 && (su9Var = vu9Var.s) != null && uu9Var != null) {
                su9Var.a(uu9Var.getWidth(), uu9Var.getHeight());
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        d(canvas);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int c;
        vu9 vu9Var = this.P;
        if (!vu9Var.J0 && !vu9Var.K.I && vu9Var.V == null) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if ((actionMasked == 2 || actionMasked == 5) && this.F == 0 && (c = c(motionEvent)) != 0) {
                    m(c, motionEvent);
                    return true;
                }
            } else {
                this.y = motionEvent.getX();
                this.E = motionEvent.getRawY();
                this.F = 0;
                this.G = h(motionEvent.getY());
                if (!this.r.isFinished()) {
                    b();
                    m(1, motionEvent);
                    return true;
                } else if (this.G) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        vu9 vu9Var = this.P;
        LinearLayout linearLayout = vu9Var.G;
        cpa cpaVar = vu9Var.F;
        TextureView textureView = vu9Var.n;
        UndoView undoView = vu9Var.J;
        os5 os5Var = vu9Var.R;
        FrameLayout frameLayout = vu9Var.h;
        Rect rect = this.e;
        frameLayout.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.L) {
            this.L = false;
            textureView.setScaleX(1.0f);
            textureView.setScaleY(1.0f);
        }
        View view = vu9Var.y;
        view.layout(0, 0, i5, view.getMeasuredHeight());
        View view2 = vu9Var.E;
        view2.layout(0, i6 - view2.getMeasuredHeight(), i5, i6);
        int i7 = os5Var.a;
        cpaVar.layout(i7, this.I, cpaVar.getMeasuredWidth() + i7, cpaVar.getMeasuredHeight() + this.I);
        int M = (i6 - os5Var.d) - hl.M(8.0f);
        int measuredHeight = M - linearLayout.getMeasuredHeight();
        linearLayout.layout(i7, measuredHeight, linearLayout.getMeasuredWidth() + i7, M);
        int M2 = measuredHeight - hl.M(8.0f);
        undoView.layout(hl.M(8.0f) + i7, M2 - undoView.getMeasuredHeight(), undoView.getMeasuredWidth() + hl.M(8.0f) + i7, M2);
        vu9Var.K.layout(0, 0, i5, i6);
        frameLayout.invalidateOutline();
        if (this.O) {
            this.O = false;
            if (vu9Var.T) {
                setAlpha(0.0f);
                animate().alpha(1.0f).setDuration(180L).withEndAction(new cu9(vu9Var, (byte) 8)).start();
                return;
            }
            j(getHeight() - vu9Var.e0);
            a(0.0f, 350L, null);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        int M;
        int min;
        int max;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        vu9 vu9Var = this.P;
        FrameLayout frameLayout = vu9Var.h;
        mpa mpaVar = vu9Var.K;
        cpa cpaVar = vu9Var.F;
        Display defaultDisplay = vu9Var.a.getWindowManager().getDefaultDisplay();
        Point point = this.f;
        defaultDisplay.getRealSize(point);
        if (point.x > point.y) {
            z = true;
        } else {
            z = false;
        }
        if (vu9Var.S != z || !this.H) {
            boolean z2 = this.H;
            vu9Var.S = z;
            this.H = true;
            b();
            i();
            vu9Var.i0 = 0.0f;
            setTranslationY(0.0f);
            setAlpha(1.0f);
            mpaVar.a(false);
            if (z2 && !hl.P1() && vu9Var.S == vu9Var.h() && !vu9Var.T) {
                vu9Var.m(true, false);
            }
            if (!vu9Var.g()) {
                vu9Var.a0 = false;
                hl.r(vu9Var.Z);
                vu9Var.l(false, false);
            }
            vu9Var.k(true, false);
            vu9Var.r();
            vu9Var.t();
            invalidate();
        }
        os5 os5Var = vu9Var.R;
        int i3 = os5Var.a;
        int i4 = os5Var.d;
        int i5 = os5Var.b;
        int i6 = (size - i3) - os5Var.c;
        float f = vu9Var.U;
        cpaVar.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), 0);
        vu9Var.G.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(92.0f), 1073741824));
        vu9Var.J.measure(tn8.f(16.0f, i6, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
        mpaVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        vu9Var.y.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(64.0f) + cpaVar.getMeasuredHeight() + i5, 1073741824));
        vu9Var.E.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(164.0f) + i4, 1073741824));
        View backButton = cpaVar.getBackButton();
        if (backButton != null && backButton.getHeight() > 0) {
            int left = backButton.getLeft();
            int height = backButton.getHeight() / 2;
            int top = left - backButton.getTop();
            vu9Var.h0 = cpaVar.getMeasuredHeight() - backButton.getBottom();
            if (vu9Var.f0 != top || vu9Var.g0 != height + left) {
                vu9Var.f0 = top;
                vu9Var.g0 = height + left;
                invalidate();
            }
        } else if (vu9Var.g0 == 0) {
            vu9Var.g0 = hl.M(29.0f);
            post(new tu9(this, (byte) 0));
        }
        float M2 = i6 - (hl.M(7.0f) << 1);
        float f2 = vu9Var.t0;
        float f3 = 1.7777778f;
        if (f2 <= 0.0f) {
            f2 = 1.7777778f;
        }
        vu9Var.e0 = Math.max(i5, size2 - ((hl.M(8.0f) + (hl.M(92.0f) + (hl.M(16.0f) + (((hl.M(7.0f) + (cpaVar.getMeasuredHeight() + vu9Var.f0)) - vu9Var.h0) + Math.min(Math.round(M2 / f2), (int) (size2 * 0.45f)))))) + i4));
        vu9Var.d0 = Math.max(g() + vu9Var.f0, i5);
        this.I = Math.round(hl.V1(f, max, i5));
        int M3 = hl.M(7.0f) + os5Var.a;
        int M4 = (hl.M(7.0f) + (cpaVar.getMeasuredHeight() + vu9Var.d0)) - vu9Var.h0;
        int round = Math.round(hl.V1(f, M3, 0));
        int round2 = Math.round(hl.V1(f, M4, 0));
        int round3 = Math.round(hl.V1(f, M3 + M, size));
        int round4 = Math.round(hl.V1(f, M4 + min, size2));
        Rect rect = this.e;
        rect.set(round, round2, round3, round4);
        float f4 = vu9Var.t0;
        if (f4 > 0.0f) {
            f3 = f4;
        }
        float min2 = Math.min(rect.width() / f3, rect.height());
        float max2 = Math.max(rect.width() / f3, rect.height());
        vu9Var.b0 = min2;
        vu9Var.c0 = max2;
        float S1 = hl.S1(min2, max2, vu9Var.X);
        int round5 = Math.round(S1);
        int round6 = Math.round(S1 * f3);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) vu9Var.n.getLayoutParams();
        if (layoutParams.width != round6 || layoutParams.height != round5) {
            layoutParams.width = round6;
            layoutParams.height = round5;
            frameLayout.forceLayout();
        }
        frameLayout.measure(View.MeasureSpec.makeMeasureSpec(rect.width(), 1073741824), View.MeasureSpec.makeMeasureSpec(rect.height(), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        float f;
        int i;
        float f2;
        int c;
        vu9 vu9Var = this.P;
        FrameLayout frameLayout = vu9Var.h;
        TextureView textureView = vu9Var.n;
        if (!vu9Var.J0) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked != 3) {
                            if (actionMasked != 5) {
                                if (actionMasked == 6 && this.F == 3) {
                                    e();
                                    return true;
                                }
                            }
                        }
                    }
                    if (this.F == 0 && !this.G && (c = c(motionEvent)) != 0) {
                        m(c, motionEvent);
                    }
                    int i2 = this.F;
                    if (i2 == 1) {
                        MotionEvent obtain = MotionEvent.obtain(motionEvent);
                        obtain.setLocation(motionEvent.getRawX(), motionEvent.getRawY());
                        this.n.addMovement(obtain);
                        obtain.recycle();
                        k(motionEvent.getRawY() - this.E);
                        return true;
                    } else if (i2 == 2) {
                        frameLayout.setTranslationY(motionEvent.getRawY() - this.E);
                        return true;
                    } else if (i2 == 3 && motionEvent.getPointerCount() >= 2) {
                        if (vu9Var.g() && textureView.getHeight() > 0) {
                            f2 = vu9Var.b0 / textureView.getHeight();
                        } else {
                            f2 = 1.0f;
                        }
                        float max = Math.max(0.5f * f2, Math.min(f2 * 4.0f, ((float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0))) / this.J));
                        textureView.setScaleX(max);
                        textureView.setScaleY(max);
                        textureView.setTranslationX(((motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f) - this.M);
                        textureView.setTranslationY(((motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f) - this.N);
                    }
                }
                if (motionEvent.getActionMasked() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                int i3 = this.F;
                if (i3 == 1) {
                    this.n.computeCurrentVelocity(1000);
                    float yVelocity = this.n.getYVelocity();
                    int height = getHeight() - vu9Var.e0;
                    if (vu9Var.i0 < 0.0f) {
                        float f3 = f();
                        if (z && Math.abs(yVelocity) >= this.w) {
                            f = Math.max(-i, Math.min(this.x, yVelocity));
                        } else {
                            f = 0.0f;
                        }
                        if (vu9Var.j0 < 0.0f) {
                            l(-f3, 0.0f, 380.0f);
                        } else {
                            b();
                            int round = Math.round(vu9Var.i0);
                            int round2 = Math.round(f);
                            float f4 = -f3;
                            int round3 = Math.round(f4);
                            OverScroller overScroller = this.r;
                            overScroller.fling(0, round, 0, round2, 0, 0, round3, 0);
                            if (overScroller.getFinalY() > f4) {
                                if (vu9Var.e0 + overScroller.getFinalY() < a.getCurrentActionBarHeight() + vu9Var.R.b) {
                                    overScroller.abortAnimation();
                                    l(f4, f, 180.0f);
                                }
                            }
                            postOnAnimation(this.s);
                        }
                    } else if (z && (yVelocity > hl.M(700.0f) || (vu9Var.i0 > height / 3.0f && yVelocity > (-hl.M(300.0f))))) {
                        vu9Var.dismiss();
                    } else {
                        a(0.0f, 250L, null);
                    }
                } else if (i3 == 2) {
                    if (z && Math.abs(frameLayout.getTranslationY()) > hl.M(120.0f)) {
                        vu9Var.m(false, true);
                        vu9Var.a.setRequestedOrientation(-1);
                    } else {
                        frameLayout.animate().translationY(0.0f).setDuration(200L).setInterpolator(v43.f).start();
                    }
                } else if (i3 == 3) {
                    e();
                } else if (z && this.G && h(motionEvent.getY())) {
                    vu9Var.dismiss();
                } else if (z && vu9Var.T) {
                    vu9Var.k(!vu9Var.n0, true);
                }
                this.F = 0;
                return true;
            }
            this.y = motionEvent.getX();
            this.E = motionEvent.getRawY();
            this.F = 0;
            this.G = h(motionEvent.getY());
            return true;
        }
        return true;
    }

    @Override
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        vu9 vu9Var = this.P;
        if (vu9Var.n != null) {
            vu9Var.v();
        }
    }
}
