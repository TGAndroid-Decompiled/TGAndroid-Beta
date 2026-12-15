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
public final class e0a extends FrameLayout {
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
    public final f0a P;
    public final Paint a;
    public final Paint b;
    public BlurMaskFilter c;
    public final RectF d;
    public final Rect e;
    public final Point f;
    public final int h;
    public VelocityTracker n;
    public final OverScroller r;
    public final d0a s;
    public final int w;
    public final int x;
    public float y;

    public e0a(f0a f0aVar, LaunchActivity launchActivity) {
        super(launchActivity);
        this.P = f0aVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.d = new RectF();
        this.e = new Rect();
        this.f = new Point();
        this.s = new d0a(this, (byte) 1);
        this.K = new Paint(1);
        setWillNotDraw(false);
        paint.setColor(-14933463);
        this.h = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
        this.r = new OverScroller(launchActivity);
        this.w = ViewConfiguration.get(launchActivity).getScaledMinimumFlingVelocity();
        this.x = ViewConfiguration.get(launchActivity).getScaledMaximumFlingVelocity();
    }

    public final void a(float f, long j, mz9 mz9Var) {
        float max = Math.max(-f(), f);
        b();
        f0a f0aVar = this.P;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f0aVar.i0 + f0aVar.j0, max);
        f0aVar.k0 = ofFloat;
        ofFloat.setDuration(j);
        f0aVar.k0.setInterpolator(f73.h);
        f0aVar.k0.addUpdateListener(new h29(this, (byte) 18));
        f0aVar.k0.addListener(new nx(this, mz9Var, (byte) 10));
        f0aVar.k0.start();
    }

    public final void b() {
        f0a f0aVar = this.P;
        pza pzaVar = f0aVar.l0;
        if (pzaVar != null) {
            f0aVar.l0 = null;
            pzaVar.d();
        }
        OverScroller overScroller = this.r;
        if (!overScroller.isFinished()) {
            overScroller.abortAnimation();
            removeCallbacks(this.s);
        }
        ValueAnimator valueAnimator = f0aVar.k0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            f0aVar.k0 = null;
        }
    }

    public final int c(MotionEvent motionEvent) {
        f0a f0aVar = this.P;
        if (f0aVar.T && motionEvent.getPointerCount() >= 2) {
            return 3;
        }
        float rawY = motionEvent.getRawY() - this.E;
        if (Math.abs(rawY) > this.h && Math.abs(rawY) > Math.abs(motionEvent.getX() - this.y)) {
            if (f0aVar.T) {
                return 2;
            }
            return 1;
        }
        return 0;
    }

    public final void d(Canvas canvas) {
        f0a f0aVar = this.P;
        float f = f0aVar.U;
        if (f < 1.0f) {
            float g = g();
            float min = Math.min(1.0f, g / Math.max(1, f0aVar.R.b)) * f0aVar.g0;
            RectF rectF = this.d;
            rectF.set(0.0f, g, getWidth(), getHeight() + f0aVar.g0);
            canvas.drawRoundRect(rectF, min, min, this.a);
            if ((f0aVar.z0 != 0 || f0aVar.A0 != 0) && Build.VERSION.SDK_INT >= 28) {
                float f2 = f0aVar.j0 * 0.5f;
                Rect rect = this.e;
                rectF.set(rect.left, rect.top + f2, rect.right, rect.bottom + f2);
                BlurMaskFilter blurMaskFilter = this.c;
                Paint paint = this.b;
                if (blurMaskFilter == null) {
                    BlurMaskFilter blurMaskFilter2 = new BlurMaskFilter(bm.M(36.0f), BlurMaskFilter.Blur.NORMAL);
                    this.c = blurMaskFilter2;
                    paint.setMaskFilter(blurMaskFilter2);
                }
                paint.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF.bottom, f0aVar.z0 | (-16777216), f0aVar.A0 | (-16777216), Shader.TileMode.CLAMP));
                paint.setAlpha((int) ((1.0f - f) * (Color.alpha(f0aVar.z0) / 255.0f) * 176.0f));
                canvas.drawRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), paint);
            }
        }
        if (f > 0.0f) {
            canvas.drawColor(hp2.o(-16777216, (int) (f * 255.0f)));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        c0a c0aVar;
        f0a f0aVar = this.P;
        e0a e0aVar = f0aVar.f;
        if (Build.VERSION.SDK_INT >= 31 && (c0aVar = f0aVar.s) != null && e0aVar != null) {
            c0aVar.a(e0aVar.getWidth(), e0aVar.getHeight());
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        float f;
        boolean z = false;
        this.F = 0;
        f0a f0aVar = this.P;
        TextureView textureView = f0aVar.n;
        int height = textureView.getHeight();
        if (f0aVar.g() && height > 0 && f0aVar.c0 > f0aVar.b0) {
            float scaleX = textureView.getScaleX();
            float f2 = height;
            float f3 = f2 * scaleX;
            if (Math.abs(f3 - f0aVar.c0) < Math.abs(f3 - f0aVar.b0)) {
                z = true;
            }
            if (z) {
                f = f0aVar.c0;
            } else {
                f = f0aVar.b0;
            }
            float f4 = f / f2;
            float width = textureView.getWidth() / 2.0f;
            float f5 = f2 / 2.0f;
            float f6 = 1.0f - scaleX;
            textureView.setTranslationX(((textureView.getPivotX() - width) * f6) + textureView.getTranslationX());
            textureView.setTranslationY(((textureView.getPivotY() - f5) * f6) + textureView.getTranslationY());
            textureView.setPivotX(width);
            textureView.setPivotY(f5);
            ValueAnimator valueAnimator = f0aVar.Y;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                f0aVar.Y = null;
            }
            f0aVar.W = z;
            textureView.animate().scaleX(f4).scaleY(f4).translationX(0.0f).translationY(0.0f).setDuration(220L).setInterpolator(f73.f).withEndAction(new kc8((byte) 8, this, z)).start();
            f0aVar.j();
            return;
        }
        textureView.animate().scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).setDuration(220L).setInterpolator(f73.f).start();
        f0aVar.j();
    }

    public final float f() {
        return Math.max(1, this.P.e0);
    }

    public final int g() {
        f0a f0aVar = this.P;
        return Math.max(0, Math.round(Math.min(0.0f, f0aVar.i0) + f0aVar.e0));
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
        f0a f0aVar = this.P;
        float f2 = 0.0f;
        f0aVar.j0 = 0.0f;
        f0aVar.F.setTranslationY(0.0f);
        FrameLayout frameLayout = f0aVar.h;
        frameLayout.animate().cancel();
        frameLayout.setTranslationY(0.0f);
        TextureView textureView = f0aVar.n;
        textureView.animate().cancel();
        textureView.setScaleX(1.0f);
        textureView.setScaleY(1.0f);
        textureView.setTranslationX(0.0f);
        textureView.setTranslationY(0.0f);
        this.L = false;
        if (f0aVar.Y == null) {
            float f3 = f0aVar.X;
            boolean z = f0aVar.W;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (f3 != f) {
                if (z) {
                    f2 = 1.0f;
                }
                f0aVar.X = f2;
                requestLayout();
            }
        }
    }

    public final void j(float f) {
        float max = Math.max(-f(), f);
        f0a f0aVar = this.P;
        float f2 = f0aVar.i0;
        if (f2 != max) {
            float max2 = Math.max(0.0f, Math.min(1.0f, (-f2) / f()));
            f0aVar.i0 = max;
            setTranslationY(Math.max(0.0f, max));
            f0aVar.u();
            if (max2 != Math.max(0.0f, Math.min(1.0f, (-f0aVar.i0) / f()))) {
                requestLayout();
                invalidate();
                f0aVar.t();
            }
        }
    }

    public final void k(float f) {
        float f2 = -f();
        float min = Math.min(0.0f, f - f2);
        j(Math.max(f2, f));
        f0a f0aVar = this.P;
        if (f0aVar.j0 != min) {
            f0aVar.j0 = min;
            if (!f0aVar.T) {
                float f3 = min * 0.5f;
                f0aVar.F.setTranslationY(f3);
                f0aVar.h.setTranslationY(f3);
                invalidate();
            }
        }
    }

    public final void l(float f, float f2, float f3) {
        b();
        f0a f0aVar = this.P;
        pza pzaVar = new pza(new vo4(f0aVar.i0 + f0aVar.j0));
        pzaVar.m = ds1.n(f, f3, 1.0f);
        pzaVar.a = f2;
        pzaVar.f(1.0f);
        pzaVar.b(new p20(this, (byte) 14));
        pzaVar.a(new s32(this, f, (byte) 1));
        f0aVar.l0 = pzaVar;
        pzaVar.h();
    }

    public final void m(int i, MotionEvent motionEvent) {
        f0a f0aVar = this.P;
        FrameLayout frameLayout = f0aVar.h;
        TextureView textureView = f0aVar.n;
        this.F = i;
        if (i == 1) {
            b();
            this.E = motionEvent.getRawY() - (f0aVar.i0 + f0aVar.j0);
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
            bm.r(f0aVar.q0);
        }
    }

    @Override
    public final void onDescendantInvalidated(View view, View view2) {
        c0a c0aVar;
        super.onDescendantInvalidated(view, view2);
        f0a f0aVar = this.P;
        if (view2 == f0aVar.n) {
            if (f0aVar.F0 >= 0) {
                float min = Math.min(1.0f, ((float) (SystemClock.uptimeMillis() - f0aVar.F0)) / 600.0f);
                float cos = ((float) (Math.cos((min + 1.0f) * 3.141592653589793d) / 2.0d)) + 0.5f;
                f0aVar.z0 = hp2.f(cos, f0aVar.B0, f0aVar.D0);
                f0aVar.A0 = hp2.f(cos, f0aVar.C0, f0aVar.E0);
                if (min >= 1.0f) {
                    f0aVar.F0 = -1L;
                }
                invalidate();
            }
            e0a e0aVar = f0aVar.f;
            if (Build.VERSION.SDK_INT >= 31 && (c0aVar = f0aVar.s) != null && e0aVar != null) {
                c0aVar.a(e0aVar.getWidth(), e0aVar.getHeight());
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
        f0a f0aVar = this.P;
        if (!f0aVar.J0 && !f0aVar.K.I && f0aVar.V == null) {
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
        f0a f0aVar = this.P;
        LinearLayout linearLayout = f0aVar.G;
        eva evaVar = f0aVar.F;
        TextureView textureView = f0aVar.n;
        UndoView undoView = f0aVar.J;
        xw5 xw5Var = f0aVar.R;
        FrameLayout frameLayout = f0aVar.h;
        Rect rect = this.e;
        frameLayout.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.L) {
            this.L = false;
            textureView.setScaleX(1.0f);
            textureView.setScaleY(1.0f);
        }
        View view = f0aVar.y;
        view.layout(0, 0, i5, view.getMeasuredHeight());
        View view2 = f0aVar.E;
        view2.layout(0, i6 - view2.getMeasuredHeight(), i5, i6);
        int i7 = xw5Var.a;
        evaVar.layout(i7, this.I, evaVar.getMeasuredWidth() + i7, evaVar.getMeasuredHeight() + this.I);
        int M = (i6 - xw5Var.d) - bm.M(8.0f);
        int measuredHeight = M - linearLayout.getMeasuredHeight();
        linearLayout.layout(i7, measuredHeight, linearLayout.getMeasuredWidth() + i7, M);
        int M2 = measuredHeight - bm.M(8.0f);
        undoView.layout(bm.M(8.0f) + i7, M2 - undoView.getMeasuredHeight(), undoView.getMeasuredWidth() + bm.M(8.0f) + i7, M2);
        f0aVar.K.layout(0, 0, i5, i6);
        frameLayout.invalidateOutline();
        if (this.O) {
            this.O = false;
            if (f0aVar.T) {
                setAlpha(0.0f);
                animate().alpha(1.0f).setDuration(180L).withEndAction(new mz9(f0aVar, (byte) 8)).start();
                return;
            }
            j(getHeight() - f0aVar.e0);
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
        f0a f0aVar = this.P;
        FrameLayout frameLayout = f0aVar.h;
        nva nvaVar = f0aVar.K;
        eva evaVar = f0aVar.F;
        Display defaultDisplay = f0aVar.a.getWindowManager().getDefaultDisplay();
        Point point = this.f;
        defaultDisplay.getRealSize(point);
        if (point.x > point.y) {
            z = true;
        } else {
            z = false;
        }
        if (f0aVar.S != z || !this.H) {
            boolean z2 = this.H;
            f0aVar.S = z;
            this.H = true;
            b();
            i();
            f0aVar.i0 = 0.0f;
            setTranslationY(0.0f);
            setAlpha(1.0f);
            nvaVar.a(false);
            if (z2 && !bm.R1() && f0aVar.S == f0aVar.h() && !f0aVar.T) {
                f0aVar.m(true, false);
            }
            if (!f0aVar.g()) {
                f0aVar.a0 = false;
                bm.r(f0aVar.Z);
                f0aVar.l(false, false);
            }
            f0aVar.k(true, false);
            f0aVar.r();
            f0aVar.t();
            invalidate();
        }
        xw5 xw5Var = f0aVar.R;
        int i3 = xw5Var.a;
        int i4 = xw5Var.d;
        int i5 = xw5Var.b;
        int i6 = (size - i3) - xw5Var.c;
        float f = f0aVar.U;
        evaVar.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), 0);
        f0aVar.G.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(92.0f), 1073741824));
        f0aVar.J.measure(ft8.f(16.0f, i6, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
        nvaVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        f0aVar.y.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(64.0f) + evaVar.getMeasuredHeight() + i5, 1073741824));
        f0aVar.E.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(164.0f) + i4, 1073741824));
        View backButton = evaVar.getBackButton();
        if (backButton != null && backButton.getHeight() > 0) {
            int left = backButton.getLeft();
            int height = backButton.getHeight() / 2;
            int top = left - backButton.getTop();
            f0aVar.h0 = evaVar.getMeasuredHeight() - backButton.getBottom();
            if (f0aVar.f0 != top || f0aVar.g0 != height + left) {
                f0aVar.f0 = top;
                f0aVar.g0 = height + left;
                invalidate();
            }
        } else if (f0aVar.g0 == 0) {
            f0aVar.g0 = bm.M(29.0f);
            post(new d0a(this, (byte) 0));
        }
        float M2 = i6 - (bm.M(7.0f) << 1);
        float f2 = f0aVar.t0;
        float f3 = 1.7777778f;
        if (f2 <= 0.0f) {
            f2 = 1.7777778f;
        }
        f0aVar.e0 = Math.max(i5, size2 - ((bm.M(8.0f) + (bm.M(92.0f) + (bm.M(16.0f) + (((bm.M(7.0f) + (evaVar.getMeasuredHeight() + f0aVar.f0)) - f0aVar.h0) + Math.min(Math.round(M2 / f2), (int) (size2 * 0.45f)))))) + i4));
        f0aVar.d0 = Math.max(g() + f0aVar.f0, i5);
        this.I = Math.round(bm.X1(f, max, i5));
        int M3 = bm.M(7.0f) + xw5Var.a;
        int M4 = (bm.M(7.0f) + (evaVar.getMeasuredHeight() + f0aVar.d0)) - f0aVar.h0;
        int round = Math.round(bm.X1(f, M3, 0));
        int round2 = Math.round(bm.X1(f, M4, 0));
        int round3 = Math.round(bm.X1(f, M3 + M, size));
        int round4 = Math.round(bm.X1(f, M4 + min, size2));
        Rect rect = this.e;
        rect.set(round, round2, round3, round4);
        float f4 = f0aVar.t0;
        if (f4 > 0.0f) {
            f3 = f4;
        }
        float min2 = Math.min(rect.width() / f3, rect.height());
        float max2 = Math.max(rect.width() / f3, rect.height());
        f0aVar.b0 = min2;
        f0aVar.c0 = max2;
        float U1 = bm.U1(min2, max2, f0aVar.X);
        int round5 = Math.round(U1);
        int round6 = Math.round(U1 * f3);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) f0aVar.n.getLayoutParams();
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
        f0a f0aVar = this.P;
        FrameLayout frameLayout = f0aVar.h;
        TextureView textureView = f0aVar.n;
        if (!f0aVar.J0) {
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
                        if (f0aVar.g() && textureView.getHeight() > 0) {
                            f2 = f0aVar.b0 / textureView.getHeight();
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
                    int height = getHeight() - f0aVar.e0;
                    if (f0aVar.i0 < 0.0f) {
                        float f3 = f();
                        if (z && Math.abs(yVelocity) >= this.w) {
                            f = Math.max(-i, Math.min(this.x, yVelocity));
                        } else {
                            f = 0.0f;
                        }
                        if (f0aVar.j0 < 0.0f) {
                            l(-f3, 0.0f, 380.0f);
                        } else {
                            b();
                            int round = Math.round(f0aVar.i0);
                            int round2 = Math.round(f);
                            float f4 = -f3;
                            int round3 = Math.round(f4);
                            OverScroller overScroller = this.r;
                            overScroller.fling(0, round, 0, round2, 0, 0, round3, 0);
                            if (overScroller.getFinalY() > f4) {
                                if (f0aVar.e0 + overScroller.getFinalY() < a.getCurrentActionBarHeight() + f0aVar.R.b) {
                                    overScroller.abortAnimation();
                                    l(f4, f, 180.0f);
                                }
                            }
                            postOnAnimation(this.s);
                        }
                    } else if (z && (yVelocity > bm.M(700.0f) || (f0aVar.i0 > height / 3.0f && yVelocity > (-bm.M(300.0f))))) {
                        f0aVar.dismiss();
                    } else {
                        a(0.0f, 250L, null);
                    }
                } else if (i3 == 2) {
                    if (z && Math.abs(frameLayout.getTranslationY()) > bm.M(120.0f)) {
                        f0aVar.m(false, true);
                        f0aVar.a.setRequestedOrientation(-1);
                    } else {
                        frameLayout.animate().translationY(0.0f).setDuration(200L).setInterpolator(f73.f).start();
                    }
                } else if (i3 == 3) {
                    e();
                } else if (z && this.G && h(motionEvent.getY())) {
                    f0aVar.dismiss();
                } else if (z && f0aVar.T) {
                    f0aVar.k(!f0aVar.n0, true);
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
        f0a f0aVar = this.P;
        if (f0aVar.n != null) {
            f0aVar.v();
        }
    }
}
