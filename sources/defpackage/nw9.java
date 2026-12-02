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
public final class nw9 extends FrameLayout {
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
    public final ow9 P;
    public final Paint a;
    public final Paint b;
    public BlurMaskFilter c;
    public final RectF d;
    public final Rect e;
    public final Point f;
    public final int h;
    public VelocityTracker n;
    public final OverScroller r;
    public final mw9 s;
    public final int w;
    public final int x;
    public float y;

    public nw9(ow9 ow9Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.P = ow9Var;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.d = new RectF();
        this.e = new Rect();
        this.f = new Point();
        this.s = new mw9(this, (byte) 1);
        this.K = new Paint(1);
        setWillNotDraw(false);
        paint.setColor(-14933463);
        this.h = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
        this.r = new OverScroller(launchActivity);
        this.w = ViewConfiguration.get(launchActivity).getScaledMinimumFlingVelocity();
        this.x = ViewConfiguration.get(launchActivity).getScaledMaximumFlingVelocity();
    }

    public final void a(float f, long j, vv9 vv9Var) {
        float max = Math.max(-f(), f);
        b();
        ow9 ow9Var = this.P;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(ow9Var.i0 + ow9Var.j0, max);
        ow9Var.k0 = ofFloat;
        ofFloat.setDuration(j);
        ow9Var.k0.setInterpolator(j63.h);
        ow9Var.k0.addUpdateListener(new p89(this, (byte) 11));
        ow9Var.k0.addListener(new cx(this, vv9Var, (byte) 10));
        ow9Var.k0.start();
    }

    public final void b() {
        ow9 ow9Var = this.P;
        nva nvaVar = ow9Var.l0;
        if (nvaVar != null) {
            ow9Var.l0 = null;
            nvaVar.d();
        }
        OverScroller overScroller = this.r;
        if (!overScroller.isFinished()) {
            overScroller.abortAnimation();
            removeCallbacks(this.s);
        }
        ValueAnimator valueAnimator = ow9Var.k0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            ow9Var.k0 = null;
        }
    }

    public final int c(MotionEvent motionEvent) {
        ow9 ow9Var = this.P;
        if (ow9Var.T && motionEvent.getPointerCount() >= 2) {
            return 3;
        }
        float rawY = motionEvent.getRawY() - this.E;
        if (Math.abs(rawY) > this.h && Math.abs(rawY) > Math.abs(motionEvent.getX() - this.y)) {
            if (ow9Var.T) {
                return 2;
            }
            return 1;
        }
        return 0;
    }

    public final void d(Canvas canvas) {
        ow9 ow9Var = this.P;
        float f = ow9Var.U;
        if (f < 1.0f) {
            float g = g();
            float min = Math.min(1.0f, g / Math.max(1, ow9Var.R.b)) * ow9Var.g0;
            RectF rectF = this.d;
            rectF.set(0.0f, g, getWidth(), getHeight() + ow9Var.g0);
            canvas.drawRoundRect(rectF, min, min, this.a);
            if ((ow9Var.z0 != 0 || ow9Var.A0 != 0) && Build.VERSION.SDK_INT >= 28) {
                float f2 = ow9Var.j0 * 0.5f;
                Rect rect = this.e;
                rectF.set(rect.left, rect.top + f2, rect.right, rect.bottom + f2);
                BlurMaskFilter blurMaskFilter = this.c;
                Paint paint = this.b;
                if (blurMaskFilter == null) {
                    BlurMaskFilter blurMaskFilter2 = new BlurMaskFilter(ol.M(36.0f), BlurMaskFilter.Blur.NORMAL);
                    this.c = blurMaskFilter2;
                    paint.setMaskFilter(blurMaskFilter2);
                }
                paint.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF.bottom, ow9Var.z0 | (-16777216), ow9Var.A0 | (-16777216), Shader.TileMode.CLAMP));
                paint.setAlpha((int) ((1.0f - f) * (Color.alpha(ow9Var.z0) / 255.0f) * 176.0f));
                canvas.drawRoundRect(rectF, ol.M(12.0f), ol.M(12.0f), paint);
            }
        }
        if (f > 0.0f) {
            canvas.drawColor(lo2.o(-16777216, (int) (f * 255.0f)));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        lw9 lw9Var;
        ow9 ow9Var = this.P;
        nw9 nw9Var = ow9Var.f;
        if (Build.VERSION.SDK_INT >= 31 && (lw9Var = ow9Var.s) != null && nw9Var != null) {
            lw9Var.a(nw9Var.getWidth(), nw9Var.getHeight());
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        float f;
        boolean z = false;
        this.F = 0;
        ow9 ow9Var = this.P;
        TextureView textureView = ow9Var.n;
        int height = textureView.getHeight();
        if (ow9Var.g() && height > 0 && ow9Var.c0 > ow9Var.b0) {
            float scaleX = textureView.getScaleX();
            float f2 = height;
            float f3 = f2 * scaleX;
            if (Math.abs(f3 - ow9Var.c0) < Math.abs(f3 - ow9Var.b0)) {
                z = true;
            }
            if (z) {
                f = ow9Var.c0;
            } else {
                f = ow9Var.b0;
            }
            float f4 = f / f2;
            float width = textureView.getWidth() / 2.0f;
            float f5 = f2 / 2.0f;
            float f6 = 1.0f - scaleX;
            textureView.setTranslationX(((textureView.getPivotX() - width) * f6) + textureView.getTranslationX());
            textureView.setTranslationY(((textureView.getPivotY() - f5) * f6) + textureView.getTranslationY());
            textureView.setPivotX(width);
            textureView.setPivotY(f5);
            ValueAnimator valueAnimator = ow9Var.Y;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                ow9Var.Y = null;
            }
            ow9Var.W = z;
            textureView.animate().scaleX(f4).scaleY(f4).translationX(0.0f).translationY(0.0f).setDuration(220L).setInterpolator(j63.f).withEndAction(new r88((byte) 8, this, z)).start();
            ow9Var.j();
            return;
        }
        textureView.animate().scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).setDuration(220L).setInterpolator(j63.f).start();
        ow9Var.j();
    }

    public final float f() {
        return Math.max(1, this.P.e0);
    }

    public final int g() {
        ow9 ow9Var = this.P;
        return Math.max(0, Math.round(Math.min(0.0f, ow9Var.i0) + ow9Var.e0));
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
        ow9 ow9Var = this.P;
        float f2 = 0.0f;
        ow9Var.j0 = 0.0f;
        ow9Var.F.setTranslationY(0.0f);
        FrameLayout frameLayout = ow9Var.h;
        frameLayout.animate().cancel();
        frameLayout.setTranslationY(0.0f);
        TextureView textureView = ow9Var.n;
        textureView.animate().cancel();
        textureView.setScaleX(1.0f);
        textureView.setScaleY(1.0f);
        textureView.setTranslationX(0.0f);
        textureView.setTranslationY(0.0f);
        this.L = false;
        if (ow9Var.Y == null) {
            float f3 = ow9Var.X;
            boolean z = ow9Var.W;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (f3 != f) {
                if (z) {
                    f2 = 1.0f;
                }
                ow9Var.X = f2;
                requestLayout();
            }
        }
    }

    public final void j(float f) {
        float max = Math.max(-f(), f);
        ow9 ow9Var = this.P;
        float f2 = ow9Var.i0;
        if (f2 != max) {
            float max2 = Math.max(0.0f, Math.min(1.0f, (-f2) / f()));
            ow9Var.i0 = max;
            setTranslationY(Math.max(0.0f, max));
            ow9Var.u();
            if (max2 != Math.max(0.0f, Math.min(1.0f, (-ow9Var.i0) / f()))) {
                requestLayout();
                invalidate();
                ow9Var.t();
            }
        }
    }

    public final void k(float f) {
        float f2 = -f();
        float min = Math.min(0.0f, f - f2);
        j(Math.max(f2, f));
        ow9 ow9Var = this.P;
        if (ow9Var.j0 != min) {
            ow9Var.j0 = min;
            if (!ow9Var.T) {
                float f3 = min * 0.5f;
                ow9Var.F.setTranslationY(f3);
                ow9Var.h.setTranslationY(f3);
                invalidate();
            }
        }
    }

    public final void l(float f, float f2, float f3) {
        b();
        ow9 ow9Var = this.P;
        nva nvaVar = new nva(new pn4(ow9Var.i0 + ow9Var.j0));
        nvaVar.m = cq1.j(f, f3, 1.0f);
        nvaVar.a = f2;
        nvaVar.f(1.0f);
        nvaVar.b(new f20(this, (byte) 14));
        nvaVar.a(new n32(this, f, (byte) 1));
        ow9Var.l0 = nvaVar;
        nvaVar.h();
    }

    public final void m(int i, MotionEvent motionEvent) {
        ow9 ow9Var = this.P;
        FrameLayout frameLayout = ow9Var.h;
        TextureView textureView = ow9Var.n;
        this.F = i;
        if (i == 1) {
            b();
            this.E = motionEvent.getRawY() - (ow9Var.i0 + ow9Var.j0);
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
            ol.r(ow9Var.q0);
        }
    }

    @Override
    public final void onDescendantInvalidated(View view, View view2) {
        lw9 lw9Var;
        super.onDescendantInvalidated(view, view2);
        ow9 ow9Var = this.P;
        if (view2 == ow9Var.n) {
            if (ow9Var.F0 >= 0) {
                float min = Math.min(1.0f, ((float) (SystemClock.uptimeMillis() - ow9Var.F0)) / 600.0f);
                float cos = ((float) (Math.cos((min + 1.0f) * 3.141592653589793d) / 2.0d)) + 0.5f;
                ow9Var.z0 = lo2.f(cos, ow9Var.B0, ow9Var.D0);
                ow9Var.A0 = lo2.f(cos, ow9Var.C0, ow9Var.E0);
                if (min >= 1.0f) {
                    ow9Var.F0 = -1L;
                }
                invalidate();
            }
            nw9 nw9Var = ow9Var.f;
            if (Build.VERSION.SDK_INT >= 31 && (lw9Var = ow9Var.s) != null && nw9Var != null) {
                lw9Var.a(nw9Var.getWidth(), nw9Var.getHeight());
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
        ow9 ow9Var = this.P;
        if (!ow9Var.J0 && !ow9Var.K.I && ow9Var.V == null) {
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
        ow9 ow9Var = this.P;
        LinearLayout linearLayout = ow9Var.G;
        bra braVar = ow9Var.F;
        TextureView textureView = ow9Var.n;
        UndoView undoView = ow9Var.J;
        fu5 fu5Var = ow9Var.R;
        FrameLayout frameLayout = ow9Var.h;
        Rect rect = this.e;
        frameLayout.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.L) {
            this.L = false;
            textureView.setScaleX(1.0f);
            textureView.setScaleY(1.0f);
        }
        View view = ow9Var.y;
        view.layout(0, 0, i5, view.getMeasuredHeight());
        View view2 = ow9Var.E;
        view2.layout(0, i6 - view2.getMeasuredHeight(), i5, i6);
        int i7 = fu5Var.a;
        braVar.layout(i7, this.I, braVar.getMeasuredWidth() + i7, braVar.getMeasuredHeight() + this.I);
        int M = (i6 - fu5Var.d) - ol.M(8.0f);
        int measuredHeight = M - linearLayout.getMeasuredHeight();
        linearLayout.layout(i7, measuredHeight, linearLayout.getMeasuredWidth() + i7, M);
        int M2 = measuredHeight - ol.M(8.0f);
        undoView.layout(ol.M(8.0f) + i7, M2 - undoView.getMeasuredHeight(), undoView.getMeasuredWidth() + ol.M(8.0f) + i7, M2);
        ow9Var.K.layout(0, 0, i5, i6);
        frameLayout.invalidateOutline();
        if (this.O) {
            this.O = false;
            if (ow9Var.T) {
                setAlpha(0.0f);
                animate().alpha(1.0f).setDuration(180L).withEndAction(new vv9(ow9Var, (byte) 8)).start();
                return;
            }
            j(getHeight() - ow9Var.e0);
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
        ow9 ow9Var = this.P;
        FrameLayout frameLayout = ow9Var.h;
        kra kraVar = ow9Var.K;
        bra braVar = ow9Var.F;
        Display defaultDisplay = ow9Var.a.getWindowManager().getDefaultDisplay();
        Point point = this.f;
        defaultDisplay.getRealSize(point);
        if (point.x > point.y) {
            z = true;
        } else {
            z = false;
        }
        if (ow9Var.S != z || !this.H) {
            boolean z2 = this.H;
            ow9Var.S = z;
            this.H = true;
            b();
            i();
            ow9Var.i0 = 0.0f;
            setTranslationY(0.0f);
            setAlpha(1.0f);
            kraVar.a(false);
            if (z2 && !ol.P1() && ow9Var.S == ow9Var.h() && !ow9Var.T) {
                ow9Var.m(true, false);
            }
            if (!ow9Var.g()) {
                ow9Var.a0 = false;
                ol.r(ow9Var.Z);
                ow9Var.l(false, false);
            }
            ow9Var.k(true, false);
            ow9Var.r();
            ow9Var.t();
            invalidate();
        }
        fu5 fu5Var = ow9Var.R;
        int i3 = fu5Var.a;
        int i4 = fu5Var.d;
        int i5 = fu5Var.b;
        int i6 = (size - i3) - fu5Var.c;
        float f = ow9Var.U;
        braVar.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), 0);
        ow9Var.G.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(92.0f), 1073741824));
        ow9Var.J.measure(op8.f(16.0f, i6, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
        kraVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        ow9Var.y.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(64.0f) + braVar.getMeasuredHeight() + i5, 1073741824));
        ow9Var.E.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(164.0f) + i4, 1073741824));
        View backButton = braVar.getBackButton();
        if (backButton != null && backButton.getHeight() > 0) {
            int left = backButton.getLeft();
            int height = backButton.getHeight() / 2;
            int top = left - backButton.getTop();
            ow9Var.h0 = braVar.getMeasuredHeight() - backButton.getBottom();
            if (ow9Var.f0 != top || ow9Var.g0 != height + left) {
                ow9Var.f0 = top;
                ow9Var.g0 = height + left;
                invalidate();
            }
        } else if (ow9Var.g0 == 0) {
            ow9Var.g0 = ol.M(29.0f);
            post(new mw9(this, (byte) 0));
        }
        float M2 = i6 - (ol.M(7.0f) << 1);
        float f2 = ow9Var.t0;
        float f3 = 1.7777778f;
        if (f2 <= 0.0f) {
            f2 = 1.7777778f;
        }
        ow9Var.e0 = Math.max(i5, size2 - ((ol.M(8.0f) + (ol.M(92.0f) + (ol.M(16.0f) + (((ol.M(7.0f) + (braVar.getMeasuredHeight() + ow9Var.f0)) - ow9Var.h0) + Math.min(Math.round(M2 / f2), (int) (size2 * 0.45f)))))) + i4));
        ow9Var.d0 = Math.max(g() + ow9Var.f0, i5);
        this.I = Math.round(ol.V1(f, max, i5));
        int M3 = ol.M(7.0f) + fu5Var.a;
        int M4 = (ol.M(7.0f) + (braVar.getMeasuredHeight() + ow9Var.d0)) - ow9Var.h0;
        int round = Math.round(ol.V1(f, M3, 0));
        int round2 = Math.round(ol.V1(f, M4, 0));
        int round3 = Math.round(ol.V1(f, M3 + M, size));
        int round4 = Math.round(ol.V1(f, M4 + min, size2));
        Rect rect = this.e;
        rect.set(round, round2, round3, round4);
        float f4 = ow9Var.t0;
        if (f4 > 0.0f) {
            f3 = f4;
        }
        float min2 = Math.min(rect.width() / f3, rect.height());
        float max2 = Math.max(rect.width() / f3, rect.height());
        ow9Var.b0 = min2;
        ow9Var.c0 = max2;
        float S1 = ol.S1(min2, max2, ow9Var.X);
        int round5 = Math.round(S1);
        int round6 = Math.round(S1 * f3);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ow9Var.n.getLayoutParams();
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
        ow9 ow9Var = this.P;
        FrameLayout frameLayout = ow9Var.h;
        TextureView textureView = ow9Var.n;
        if (!ow9Var.J0) {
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
                        if (ow9Var.g() && textureView.getHeight() > 0) {
                            f2 = ow9Var.b0 / textureView.getHeight();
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
                    int height = getHeight() - ow9Var.e0;
                    if (ow9Var.i0 < 0.0f) {
                        float f3 = f();
                        if (z && Math.abs(yVelocity) >= this.w) {
                            f = Math.max(-i, Math.min(this.x, yVelocity));
                        } else {
                            f = 0.0f;
                        }
                        if (ow9Var.j0 < 0.0f) {
                            l(-f3, 0.0f, 380.0f);
                        } else {
                            b();
                            int round = Math.round(ow9Var.i0);
                            int round2 = Math.round(f);
                            float f4 = -f3;
                            int round3 = Math.round(f4);
                            OverScroller overScroller = this.r;
                            overScroller.fling(0, round, 0, round2, 0, 0, round3, 0);
                            if (overScroller.getFinalY() > f4) {
                                if (ow9Var.e0 + overScroller.getFinalY() < a.getCurrentActionBarHeight() + ow9Var.R.b) {
                                    overScroller.abortAnimation();
                                    l(f4, f, 180.0f);
                                }
                            }
                            postOnAnimation(this.s);
                        }
                    } else if (z && (yVelocity > ol.M(700.0f) || (ow9Var.i0 > height / 3.0f && yVelocity > (-ol.M(300.0f))))) {
                        ow9Var.dismiss();
                    } else {
                        a(0.0f, 250L, null);
                    }
                } else if (i3 == 2) {
                    if (z && Math.abs(frameLayout.getTranslationY()) > ol.M(120.0f)) {
                        ow9Var.m(false, true);
                        ow9Var.a.setRequestedOrientation(-1);
                    } else {
                        frameLayout.animate().translationY(0.0f).setDuration(200L).setInterpolator(j63.f).start();
                    }
                } else if (i3 == 3) {
                    e();
                } else if (z && this.G && h(motionEvent.getY())) {
                    ow9Var.dismiss();
                } else if (z && ow9Var.T) {
                    ow9Var.k(!ow9Var.n0, true);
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
        ow9 ow9Var = this.P;
        if (ow9Var.n != null) {
            ow9Var.v();
        }
    }
}
