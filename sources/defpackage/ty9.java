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
public final class ty9 extends FrameLayout {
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
    public final uy9 P;
    public final Paint a;
    public final Paint b;
    public BlurMaskFilter c;
    public final RectF d;
    public final Rect e;
    public final Point f;
    public final int h;
    public VelocityTracker n;
    public final OverScroller r;
    public final sy9 s;
    public final int w;
    public final int x;
    public float y;

    public ty9(uy9 uy9Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.P = uy9Var;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.d = new RectF();
        this.e = new Rect();
        this.f = new Point();
        this.s = new sy9(this, (byte) 1);
        this.K = new Paint(1);
        setWillNotDraw(false);
        paint.setColor(-14933463);
        this.h = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
        this.r = new OverScroller(launchActivity);
        this.w = ViewConfiguration.get(launchActivity).getScaledMinimumFlingVelocity();
        this.x = ViewConfiguration.get(launchActivity).getScaledMaximumFlingVelocity();
    }

    public final void a(float f, long j, by9 by9Var) {
        float max = Math.max(-f(), f);
        b();
        uy9 uy9Var = this.P;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(uy9Var.i0 + uy9Var.j0, max);
        uy9Var.k0 = ofFloat;
        ofFloat.setDuration(j);
        uy9Var.k0.setInterpolator(r63.h);
        uy9Var.k0.addUpdateListener(new e39(this, (byte) 17));
        uy9Var.k0.addListener(new mx(this, by9Var, (byte) 10));
        uy9Var.k0.start();
    }

    public final void b() {
        uy9 uy9Var = this.P;
        zxa zxaVar = uy9Var.l0;
        if (zxaVar != null) {
            uy9Var.l0 = null;
            zxaVar.d();
        }
        OverScroller overScroller = this.r;
        if (!overScroller.isFinished()) {
            overScroller.abortAnimation();
            removeCallbacks(this.s);
        }
        ValueAnimator valueAnimator = uy9Var.k0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            uy9Var.k0 = null;
        }
    }

    public final int c(MotionEvent motionEvent) {
        uy9 uy9Var = this.P;
        if (uy9Var.T && motionEvent.getPointerCount() >= 2) {
            return 3;
        }
        float rawY = motionEvent.getRawY() - this.E;
        if (Math.abs(rawY) > this.h && Math.abs(rawY) > Math.abs(motionEvent.getX() - this.y)) {
            if (uy9Var.T) {
                return 2;
            }
            return 1;
        }
        return 0;
    }

    public final void d(Canvas canvas) {
        uy9 uy9Var = this.P;
        float f = uy9Var.U;
        if (f < 1.0f) {
            float g = g();
            float min = Math.min(1.0f, g / Math.max(1, uy9Var.R.b)) * uy9Var.g0;
            RectF rectF = this.d;
            rectF.set(0.0f, g, getWidth(), getHeight() + uy9Var.g0);
            canvas.drawRoundRect(rectF, min, min, this.a);
            if ((uy9Var.z0 != 0 || uy9Var.A0 != 0) && Build.VERSION.SDK_INT >= 28) {
                float f2 = uy9Var.j0 * 0.5f;
                Rect rect = this.e;
                rectF.set(rect.left, rect.top + f2, rect.right, rect.bottom + f2);
                BlurMaskFilter blurMaskFilter = this.c;
                Paint paint = this.b;
                if (blurMaskFilter == null) {
                    BlurMaskFilter blurMaskFilter2 = new BlurMaskFilter(am.M(36.0f), BlurMaskFilter.Blur.NORMAL);
                    this.c = blurMaskFilter2;
                    paint.setMaskFilter(blurMaskFilter2);
                }
                paint.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF.bottom, uy9Var.z0 | (-16777216), uy9Var.A0 | (-16777216), Shader.TileMode.CLAMP));
                paint.setAlpha((int) ((1.0f - f) * (Color.alpha(uy9Var.z0) / 255.0f) * 176.0f));
                canvas.drawRoundRect(rectF, am.M(12.0f), am.M(12.0f), paint);
            }
        }
        if (f > 0.0f) {
            canvas.drawColor(vo2.o(-16777216, (int) (f * 255.0f)));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ry9 ry9Var;
        uy9 uy9Var = this.P;
        ty9 ty9Var = uy9Var.f;
        if (Build.VERSION.SDK_INT >= 31 && (ry9Var = uy9Var.s) != null && ty9Var != null) {
            ry9Var.a(ty9Var.getWidth(), ty9Var.getHeight());
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        float f;
        boolean z = false;
        this.F = 0;
        uy9 uy9Var = this.P;
        TextureView textureView = uy9Var.n;
        int height = textureView.getHeight();
        if (uy9Var.g() && height > 0 && uy9Var.c0 > uy9Var.b0) {
            float scaleX = textureView.getScaleX();
            float f2 = height;
            float f3 = f2 * scaleX;
            if (Math.abs(f3 - uy9Var.c0) < Math.abs(f3 - uy9Var.b0)) {
                z = true;
            }
            if (z) {
                f = uy9Var.c0;
            } else {
                f = uy9Var.b0;
            }
            float f4 = f / f2;
            float width = textureView.getWidth() / 2.0f;
            float f5 = f2 / 2.0f;
            float f6 = 1.0f - scaleX;
            textureView.setTranslationX(((textureView.getPivotX() - width) * f6) + textureView.getTranslationX());
            textureView.setTranslationY(((textureView.getPivotY() - f5) * f6) + textureView.getTranslationY());
            textureView.setPivotX(width);
            textureView.setPivotY(f5);
            ValueAnimator valueAnimator = uy9Var.Y;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                uy9Var.Y = null;
            }
            uy9Var.W = z;
            textureView.animate().scaleX(f4).scaleY(f4).translationX(0.0f).translationY(0.0f).setDuration(220L).setInterpolator(r63.f).withEndAction(new cb8((byte) 8, this, z)).start();
            uy9Var.j();
            return;
        }
        textureView.animate().scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).setDuration(220L).setInterpolator(r63.f).start();
        uy9Var.j();
    }

    public final float f() {
        return Math.max(1, this.P.e0);
    }

    public final int g() {
        uy9 uy9Var = this.P;
        return Math.max(0, Math.round(Math.min(0.0f, uy9Var.i0) + uy9Var.e0));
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
        uy9 uy9Var = this.P;
        float f2 = 0.0f;
        uy9Var.j0 = 0.0f;
        uy9Var.F.setTranslationY(0.0f);
        FrameLayout frameLayout = uy9Var.h;
        frameLayout.animate().cancel();
        frameLayout.setTranslationY(0.0f);
        TextureView textureView = uy9Var.n;
        textureView.animate().cancel();
        textureView.setScaleX(1.0f);
        textureView.setScaleY(1.0f);
        textureView.setTranslationX(0.0f);
        textureView.setTranslationY(0.0f);
        this.L = false;
        if (uy9Var.Y == null) {
            float f3 = uy9Var.X;
            boolean z = uy9Var.W;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (f3 != f) {
                if (z) {
                    f2 = 1.0f;
                }
                uy9Var.X = f2;
                requestLayout();
            }
        }
    }

    public final void j(float f) {
        float max = Math.max(-f(), f);
        uy9 uy9Var = this.P;
        float f2 = uy9Var.i0;
        if (f2 != max) {
            float max2 = Math.max(0.0f, Math.min(1.0f, (-f2) / f()));
            uy9Var.i0 = max;
            setTranslationY(Math.max(0.0f, max));
            uy9Var.u();
            if (max2 != Math.max(0.0f, Math.min(1.0f, (-uy9Var.i0) / f()))) {
                requestLayout();
                invalidate();
                uy9Var.t();
            }
        }
    }

    public final void k(float f) {
        float f2 = -f();
        float min = Math.min(0.0f, f - f2);
        j(Math.max(f2, f));
        uy9 uy9Var = this.P;
        if (uy9Var.j0 != min) {
            uy9Var.j0 = min;
            if (!uy9Var.T) {
                float f3 = min * 0.5f;
                uy9Var.F.setTranslationY(f3);
                uy9Var.h.setTranslationY(f3);
                invalidate();
            }
        }
    }

    public final void l(float f, float f2, float f3) {
        b();
        uy9 uy9Var = this.P;
        zxa zxaVar = new zxa(new eo4(uy9Var.i0 + uy9Var.j0));
        zxaVar.m = kq1.l(f, f3, 1.0f);
        zxaVar.a = f2;
        zxaVar.f(1.0f);
        zxaVar.b(new p20(this, (byte) 14));
        zxaVar.a(new s32(this, f, (byte) 1));
        uy9Var.l0 = zxaVar;
        zxaVar.h();
    }

    public final void m(int i, MotionEvent motionEvent) {
        uy9 uy9Var = this.P;
        FrameLayout frameLayout = uy9Var.h;
        TextureView textureView = uy9Var.n;
        this.F = i;
        if (i == 1) {
            b();
            this.E = motionEvent.getRawY() - (uy9Var.i0 + uy9Var.j0);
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
            am.r(uy9Var.q0);
        }
    }

    @Override
    public final void onDescendantInvalidated(View view, View view2) {
        ry9 ry9Var;
        super.onDescendantInvalidated(view, view2);
        uy9 uy9Var = this.P;
        if (view2 == uy9Var.n) {
            if (uy9Var.F0 >= 0) {
                float min = Math.min(1.0f, ((float) (SystemClock.uptimeMillis() - uy9Var.F0)) / 600.0f);
                float cos = ((float) (Math.cos((min + 1.0f) * 3.141592653589793d) / 2.0d)) + 0.5f;
                uy9Var.z0 = vo2.f(cos, uy9Var.B0, uy9Var.D0);
                uy9Var.A0 = vo2.f(cos, uy9Var.C0, uy9Var.E0);
                if (min >= 1.0f) {
                    uy9Var.F0 = -1L;
                }
                invalidate();
            }
            ty9 ty9Var = uy9Var.f;
            if (Build.VERSION.SDK_INT >= 31 && (ry9Var = uy9Var.s) != null && ty9Var != null) {
                ry9Var.a(ty9Var.getWidth(), ty9Var.getHeight());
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
        uy9 uy9Var = this.P;
        if (!uy9Var.J0 && !uy9Var.K.I && uy9Var.V == null) {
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
        uy9 uy9Var = this.P;
        LinearLayout linearLayout = uy9Var.G;
        qta qtaVar = uy9Var.F;
        TextureView textureView = uy9Var.n;
        UndoView undoView = uy9Var.J;
        xv5 xv5Var = uy9Var.R;
        FrameLayout frameLayout = uy9Var.h;
        Rect rect = this.e;
        frameLayout.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.L) {
            this.L = false;
            textureView.setScaleX(1.0f);
            textureView.setScaleY(1.0f);
        }
        View view = uy9Var.y;
        view.layout(0, 0, i5, view.getMeasuredHeight());
        View view2 = uy9Var.E;
        view2.layout(0, i6 - view2.getMeasuredHeight(), i5, i6);
        int i7 = xv5Var.a;
        qtaVar.layout(i7, this.I, qtaVar.getMeasuredWidth() + i7, qtaVar.getMeasuredHeight() + this.I);
        int M = (i6 - xv5Var.d) - am.M(8.0f);
        int measuredHeight = M - linearLayout.getMeasuredHeight();
        linearLayout.layout(i7, measuredHeight, linearLayout.getMeasuredWidth() + i7, M);
        int M2 = measuredHeight - am.M(8.0f);
        undoView.layout(am.M(8.0f) + i7, M2 - undoView.getMeasuredHeight(), undoView.getMeasuredWidth() + am.M(8.0f) + i7, M2);
        uy9Var.K.layout(0, 0, i5, i6);
        frameLayout.invalidateOutline();
        if (this.O) {
            this.O = false;
            if (uy9Var.T) {
                setAlpha(0.0f);
                animate().alpha(1.0f).setDuration(180L).withEndAction(new by9(uy9Var, (byte) 8)).start();
                return;
            }
            j(getHeight() - uy9Var.e0);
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
        uy9 uy9Var = this.P;
        FrameLayout frameLayout = uy9Var.h;
        zta ztaVar = uy9Var.K;
        qta qtaVar = uy9Var.F;
        Display defaultDisplay = uy9Var.a.getWindowManager().getDefaultDisplay();
        Point point = this.f;
        defaultDisplay.getRealSize(point);
        if (point.x > point.y) {
            z = true;
        } else {
            z = false;
        }
        if (uy9Var.S != z || !this.H) {
            boolean z2 = this.H;
            uy9Var.S = z;
            this.H = true;
            b();
            i();
            uy9Var.i0 = 0.0f;
            setTranslationY(0.0f);
            setAlpha(1.0f);
            ztaVar.a(false);
            if (z2 && !am.R1() && uy9Var.S == uy9Var.h() && !uy9Var.T) {
                uy9Var.m(true, false);
            }
            if (!uy9Var.g()) {
                uy9Var.a0 = false;
                am.r(uy9Var.Z);
                uy9Var.l(false, false);
            }
            uy9Var.k(true, false);
            uy9Var.r();
            uy9Var.t();
            invalidate();
        }
        xv5 xv5Var = uy9Var.R;
        int i3 = xv5Var.a;
        int i4 = xv5Var.d;
        int i5 = xv5Var.b;
        int i6 = (size - i3) - xv5Var.c;
        float f = uy9Var.U;
        qtaVar.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), 0);
        uy9Var.G.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(92.0f), 1073741824));
        uy9Var.J.measure(zr8.f(16.0f, i6, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
        ztaVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        uy9Var.y.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(64.0f) + qtaVar.getMeasuredHeight() + i5, 1073741824));
        uy9Var.E.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(164.0f) + i4, 1073741824));
        View backButton = qtaVar.getBackButton();
        if (backButton != null && backButton.getHeight() > 0) {
            int left = backButton.getLeft();
            int height = backButton.getHeight() / 2;
            int top = left - backButton.getTop();
            uy9Var.h0 = qtaVar.getMeasuredHeight() - backButton.getBottom();
            if (uy9Var.f0 != top || uy9Var.g0 != height + left) {
                uy9Var.f0 = top;
                uy9Var.g0 = height + left;
                invalidate();
            }
        } else if (uy9Var.g0 == 0) {
            uy9Var.g0 = am.M(29.0f);
            post(new sy9(this, (byte) 0));
        }
        float M2 = i6 - (am.M(7.0f) << 1);
        float f2 = uy9Var.t0;
        float f3 = 1.7777778f;
        if (f2 <= 0.0f) {
            f2 = 1.7777778f;
        }
        uy9Var.e0 = Math.max(i5, size2 - ((am.M(8.0f) + (am.M(92.0f) + (am.M(16.0f) + (((am.M(7.0f) + (qtaVar.getMeasuredHeight() + uy9Var.f0)) - uy9Var.h0) + Math.min(Math.round(M2 / f2), (int) (size2 * 0.45f)))))) + i4));
        uy9Var.d0 = Math.max(g() + uy9Var.f0, i5);
        this.I = Math.round(am.X1(f, max, i5));
        int M3 = am.M(7.0f) + xv5Var.a;
        int M4 = (am.M(7.0f) + (qtaVar.getMeasuredHeight() + uy9Var.d0)) - uy9Var.h0;
        int round = Math.round(am.X1(f, M3, 0));
        int round2 = Math.round(am.X1(f, M4, 0));
        int round3 = Math.round(am.X1(f, M3 + M, size));
        int round4 = Math.round(am.X1(f, M4 + min, size2));
        Rect rect = this.e;
        rect.set(round, round2, round3, round4);
        float f4 = uy9Var.t0;
        if (f4 > 0.0f) {
            f3 = f4;
        }
        float min2 = Math.min(rect.width() / f3, rect.height());
        float max2 = Math.max(rect.width() / f3, rect.height());
        uy9Var.b0 = min2;
        uy9Var.c0 = max2;
        float U1 = am.U1(min2, max2, uy9Var.X);
        int round5 = Math.round(U1);
        int round6 = Math.round(U1 * f3);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) uy9Var.n.getLayoutParams();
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
        uy9 uy9Var = this.P;
        FrameLayout frameLayout = uy9Var.h;
        TextureView textureView = uy9Var.n;
        if (!uy9Var.J0) {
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
                        if (uy9Var.g() && textureView.getHeight() > 0) {
                            f2 = uy9Var.b0 / textureView.getHeight();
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
                    int height = getHeight() - uy9Var.e0;
                    if (uy9Var.i0 < 0.0f) {
                        float f3 = f();
                        if (z && Math.abs(yVelocity) >= this.w) {
                            f = Math.max(-i, Math.min(this.x, yVelocity));
                        } else {
                            f = 0.0f;
                        }
                        if (uy9Var.j0 < 0.0f) {
                            l(-f3, 0.0f, 380.0f);
                        } else {
                            b();
                            int round = Math.round(uy9Var.i0);
                            int round2 = Math.round(f);
                            float f4 = -f3;
                            int round3 = Math.round(f4);
                            OverScroller overScroller = this.r;
                            overScroller.fling(0, round, 0, round2, 0, 0, round3, 0);
                            if (overScroller.getFinalY() > f4) {
                                if (uy9Var.e0 + overScroller.getFinalY() < a.getCurrentActionBarHeight() + uy9Var.R.b) {
                                    overScroller.abortAnimation();
                                    l(f4, f, 180.0f);
                                }
                            }
                            postOnAnimation(this.s);
                        }
                    } else if (z && (yVelocity > am.M(700.0f) || (uy9Var.i0 > height / 3.0f && yVelocity > (-am.M(300.0f))))) {
                        uy9Var.dismiss();
                    } else {
                        a(0.0f, 250L, null);
                    }
                } else if (i3 == 2) {
                    if (z && Math.abs(frameLayout.getTranslationY()) > am.M(120.0f)) {
                        uy9Var.m(false, true);
                        uy9Var.a.setRequestedOrientation(-1);
                    } else {
                        frameLayout.animate().translationY(0.0f).setDuration(200L).setInterpolator(r63.f).start();
                    }
                } else if (i3 == 3) {
                    e();
                } else if (z && this.G && h(motionEvent.getY())) {
                    uy9Var.dismiss();
                } else if (z && uy9Var.T) {
                    uy9Var.k(!uy9Var.n0, true);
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
        uy9 uy9Var = this.P;
        if (uy9Var.n != null) {
            uy9Var.v();
        }
    }
}
