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
public final class dv9 extends FrameLayout {
    public float H;
    public int I;
    public boolean J;
    public boolean K;
    public int L;
    public float M;
    public final Paint N;
    public boolean O;
    public float P;
    public float Q;
    public boolean R;
    public final ev9 S;
    public final Paint a;
    public final Paint b;
    public BlurMaskFilter c;
    public final RectF d;
    public final Rect e;
    public final Point f;
    public final int h;
    public VelocityTracker n;
    public final OverScroller r;
    public final cv9 s;
    public final int w;
    public final int x;
    public float y;

    public dv9(ev9 ev9Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.S = ev9Var;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.d = new RectF();
        this.e = new Rect();
        this.f = new Point();
        this.s = new cv9(this, (byte) 1);
        this.N = new Paint(1);
        setWillNotDraw(false);
        paint.setColor(-14933463);
        this.h = ViewConfiguration.get(launchActivity).getScaledTouchSlop();
        this.r = new OverScroller(launchActivity);
        this.w = ViewConfiguration.get(launchActivity).getScaledMinimumFlingVelocity();
        this.x = ViewConfiguration.get(launchActivity).getScaledMaximumFlingVelocity();
    }

    public final void a(float f, long j, pu9 pu9Var) {
        float max = Math.max(-f(), f);
        b();
        ev9 ev9Var = this.S;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(ev9Var.l0 + ev9Var.m0, max);
        ev9Var.n0 = ofFloat;
        ofFloat.setDuration(j);
        ev9Var.n0.setInterpolator(t43.h);
        ev9Var.n0.addUpdateListener(new gv8(this, (byte) 21));
        ev9Var.n0.addListener(new ux(this, pu9Var, (byte) 10));
        ev9Var.n0.start();
    }

    public final void b() {
        ev9 ev9Var = this.S;
        ata ataVar = ev9Var.o0;
        if (ataVar != null) {
            ev9Var.o0 = null;
            ataVar.d();
        }
        OverScroller overScroller = this.r;
        if (!overScroller.isFinished()) {
            overScroller.abortAnimation();
            removeCallbacks(this.s);
        }
        ValueAnimator valueAnimator = ev9Var.n0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            ev9Var.n0 = null;
        }
    }

    public final int c(MotionEvent motionEvent) {
        ev9 ev9Var = this.S;
        if (ev9Var.W && motionEvent.getPointerCount() >= 2) {
            return 3;
        }
        float rawY = motionEvent.getRawY() - this.H;
        if (Math.abs(rawY) > this.h && Math.abs(rawY) > Math.abs(motionEvent.getX() - this.y)) {
            if (ev9Var.W) {
                return 2;
            }
            return 1;
        }
        return 0;
    }

    public final void d(Canvas canvas) {
        ev9 ev9Var = this.S;
        float f = ev9Var.X;
        if (f < 1.0f) {
            float g = g();
            float min = Math.min(1.0f, g / Math.max(1, ev9Var.U.b)) * ev9Var.j0;
            RectF rectF = this.d;
            rectF.set(0.0f, g, getWidth(), getHeight() + ev9Var.j0);
            canvas.drawRoundRect(rectF, min, min, this.a);
            if ((ev9Var.C0 != 0 || ev9Var.D0 != 0) && Build.VERSION.SDK_INT >= 28) {
                float f2 = ev9Var.m0 * 0.5f;
                Rect rect = this.e;
                rectF.set(rect.left, rect.top + f2, rect.right, rect.bottom + f2);
                BlurMaskFilter blurMaskFilter = this.c;
                Paint paint = this.b;
                if (blurMaskFilter == null) {
                    BlurMaskFilter blurMaskFilter2 = new BlurMaskFilter(pm.M(36.0f), BlurMaskFilter.Blur.NORMAL);
                    this.c = blurMaskFilter2;
                    paint.setMaskFilter(blurMaskFilter2);
                }
                paint.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF.bottom, ev9Var.C0 | (-16777216), ev9Var.D0 | (-16777216), Shader.TileMode.CLAMP));
                paint.setAlpha((int) ((1.0f - f) * (Color.alpha(ev9Var.C0) / 255.0f) * 176.0f));
                canvas.drawRoundRect(rectF, pm.M(12.0f), pm.M(12.0f), paint);
            }
        }
        if (f > 0.0f) {
            canvas.drawColor(en2.p(-16777216, (int) (f * 255.0f)));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        bv9 bv9Var;
        ev9 ev9Var = this.S;
        dv9 dv9Var = ev9Var.f;
        if (Build.VERSION.SDK_INT >= 31 && (bv9Var = ev9Var.s) != null && dv9Var != null) {
            bv9Var.a(dv9Var.getWidth(), dv9Var.getHeight());
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        float f;
        boolean z = false;
        this.I = 0;
        ev9 ev9Var = this.S;
        TextureView textureView = ev9Var.n;
        int height = textureView.getHeight();
        if (ev9Var.g() && height > 0 && ev9Var.f0 > ev9Var.e0) {
            float scaleX = textureView.getScaleX();
            float f2 = height;
            float f3 = f2 * scaleX;
            if (Math.abs(f3 - ev9Var.f0) < Math.abs(f3 - ev9Var.e0)) {
                z = true;
            }
            if (z) {
                f = ev9Var.f0;
            } else {
                f = ev9Var.e0;
            }
            float f4 = f / f2;
            float width = textureView.getWidth() / 2.0f;
            float f5 = f2 / 2.0f;
            float f6 = 1.0f - scaleX;
            textureView.setTranslationX(((textureView.getPivotX() - width) * f6) + textureView.getTranslationX());
            textureView.setTranslationY(((textureView.getPivotY() - f5) * f6) + textureView.getTranslationY());
            textureView.setPivotX(width);
            textureView.setPivotY(f5);
            ValueAnimator valueAnimator = ev9Var.b0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                ev9Var.b0 = null;
            }
            ev9Var.Z = z;
            textureView.animate().scaleX(f4).scaleY(f4).translationX(0.0f).translationY(0.0f).setDuration(220L).setInterpolator(t43.f).withEndAction(new xw7(this, z, (byte) 9)).start();
            ev9Var.j();
            return;
        }
        textureView.animate().scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).setDuration(220L).setInterpolator(t43.f).start();
        ev9Var.j();
    }

    public final float f() {
        return Math.max(1, this.S.h0);
    }

    public final int g() {
        ev9 ev9Var = this.S;
        return Math.max(0, Math.round(Math.min(0.0f, ev9Var.l0) + ev9Var.h0));
    }

    public final boolean h(float f) {
        if (!this.S.W && f < g()) {
            return true;
        }
        return false;
    }

    public final void i() {
        float f;
        this.I = 0;
        ev9 ev9Var = this.S;
        float f2 = 0.0f;
        ev9Var.m0 = 0.0f;
        ev9Var.I.setTranslationY(0.0f);
        FrameLayout frameLayout = ev9Var.h;
        frameLayout.animate().cancel();
        frameLayout.setTranslationY(0.0f);
        TextureView textureView = ev9Var.n;
        textureView.animate().cancel();
        textureView.setScaleX(1.0f);
        textureView.setScaleY(1.0f);
        textureView.setTranslationX(0.0f);
        textureView.setTranslationY(0.0f);
        this.O = false;
        if (ev9Var.b0 == null) {
            float f3 = ev9Var.a0;
            boolean z = ev9Var.Z;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (f3 != f) {
                if (z) {
                    f2 = 1.0f;
                }
                ev9Var.a0 = f2;
                requestLayout();
            }
        }
    }

    public final void j(float f) {
        float max = Math.max(-f(), f);
        ev9 ev9Var = this.S;
        float f2 = ev9Var.l0;
        if (f2 != max) {
            float max2 = Math.max(0.0f, Math.min(1.0f, (-f2) / f()));
            ev9Var.l0 = max;
            setTranslationY(Math.max(0.0f, max));
            ev9Var.u();
            if (max2 != Math.max(0.0f, Math.min(1.0f, (-ev9Var.l0) / f()))) {
                requestLayout();
                invalidate();
                ev9Var.t();
            }
        }
    }

    public final void k(float f) {
        float f2 = -f();
        float min = Math.min(0.0f, f - f2);
        j(Math.max(f2, f));
        ev9 ev9Var = this.S;
        if (ev9Var.m0 != min) {
            ev9Var.m0 = min;
            if (!ev9Var.W) {
                float f3 = min * 0.5f;
                ev9Var.I.setTranslationY(f3);
                ev9Var.h.setTranslationY(f3);
                invalidate();
            }
        }
    }

    public final void l(float f, float f2, float f3) {
        b();
        ev9 ev9Var = this.S;
        ata ataVar = new ata(new dn4(ev9Var.l0 + ev9Var.m0));
        ataVar.m = vp1.k(f, f3, 1.0f);
        ataVar.a = f2;
        ataVar.f(1.0f);
        ataVar.b(new e30(this, (byte) 14));
        ataVar.a(new i22(this, f, (byte) 1));
        ev9Var.o0 = ataVar;
        ataVar.h();
    }

    public final void m(int i, MotionEvent motionEvent) {
        ev9 ev9Var = this.S;
        FrameLayout frameLayout = ev9Var.h;
        TextureView textureView = ev9Var.n;
        this.I = i;
        if (i == 1) {
            b();
            this.H = motionEvent.getRawY() - (ev9Var.l0 + ev9Var.m0);
            VelocityTracker velocityTracker = this.n;
            if (velocityTracker == null) {
                velocityTracker = VelocityTracker.obtain();
                this.n = velocityTracker;
            }
            velocityTracker.clear();
        } else if (i == 2) {
            this.H = motionEvent.getRawY();
        } else if (i == 3) {
            this.M = Math.max(1.0f, (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0)));
            this.P = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
            this.Q = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
            textureView.animate().cancel();
            textureView.setPivotX((this.P - frameLayout.getLeft()) - textureView.getLeft());
            textureView.setPivotY((this.Q - frameLayout.getTop()) - textureView.getTop());
            frameLayout.setTranslationY(0.0f);
            pm.r(ev9Var.t0);
        }
    }

    @Override
    public final void onDescendantInvalidated(View view, View view2) {
        bv9 bv9Var;
        super.onDescendantInvalidated(view, view2);
        ev9 ev9Var = this.S;
        if (view2 == ev9Var.n) {
            if (ev9Var.I0 >= 0) {
                float min = Math.min(1.0f, ((float) (SystemClock.uptimeMillis() - ev9Var.I0)) / 600.0f);
                float cos = ((float) (Math.cos((min + 1.0f) * 3.141592653589793d) / 2.0d)) + 0.5f;
                ev9Var.C0 = en2.f(cos, ev9Var.E0, ev9Var.G0);
                ev9Var.D0 = en2.f(cos, ev9Var.F0, ev9Var.H0);
                if (min >= 1.0f) {
                    ev9Var.I0 = -1L;
                }
                invalidate();
            }
            dv9 dv9Var = ev9Var.f;
            if (Build.VERSION.SDK_INT >= 31 && (bv9Var = ev9Var.s) != null && dv9Var != null) {
                bv9Var.a(dv9Var.getWidth(), dv9Var.getHeight());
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
        ev9 ev9Var = this.S;
        if (!ev9Var.M0 && !ev9Var.N.L && ev9Var.Y == null) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if ((actionMasked == 2 || actionMasked == 5) && this.I == 0 && (c = c(motionEvent)) != 0) {
                    m(c, motionEvent);
                    return true;
                }
            } else {
                this.y = motionEvent.getX();
                this.H = motionEvent.getRawY();
                this.I = 0;
                this.J = h(motionEvent.getY());
                if (!this.r.isFinished()) {
                    b();
                    m(1, motionEvent);
                    return true;
                } else if (this.J) {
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
        ev9 ev9Var = this.S;
        LinearLayout linearLayout = ev9Var.J;
        poa poaVar = ev9Var.I;
        TextureView textureView = ev9Var.n;
        UndoView undoView = ev9Var.M;
        ut5 ut5Var = ev9Var.U;
        FrameLayout frameLayout = ev9Var.h;
        Rect rect = this.e;
        frameLayout.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.O) {
            this.O = false;
            textureView.setScaleX(1.0f);
            textureView.setScaleY(1.0f);
        }
        View view = ev9Var.y;
        view.layout(0, 0, i5, view.getMeasuredHeight());
        View view2 = ev9Var.H;
        view2.layout(0, i6 - view2.getMeasuredHeight(), i5, i6);
        int i7 = ut5Var.a;
        poaVar.layout(i7, this.L, poaVar.getMeasuredWidth() + i7, poaVar.getMeasuredHeight() + this.L);
        int M = (i6 - ut5Var.d) - pm.M(8.0f);
        int measuredHeight = M - linearLayout.getMeasuredHeight();
        linearLayout.layout(i7, measuredHeight, linearLayout.getMeasuredWidth() + i7, M);
        int M2 = measuredHeight - pm.M(8.0f);
        undoView.layout(pm.M(8.0f) + i7, M2 - undoView.getMeasuredHeight(), undoView.getMeasuredWidth() + pm.M(8.0f) + i7, M2);
        ev9Var.N.layout(0, 0, i5, i6);
        frameLayout.invalidateOutline();
        if (this.R) {
            this.R = false;
            if (ev9Var.W) {
                setAlpha(0.0f);
                animate().alpha(1.0f).setDuration(180L).withEndAction(new pu9(ev9Var, (byte) 8)).start();
                return;
            }
            j(getHeight() - ev9Var.h0);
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
        ev9 ev9Var = this.S;
        FrameLayout frameLayout = ev9Var.h;
        yoa yoaVar = ev9Var.N;
        poa poaVar = ev9Var.I;
        Display defaultDisplay = ev9Var.a.getWindowManager().getDefaultDisplay();
        Point point = this.f;
        defaultDisplay.getRealSize(point);
        if (point.x > point.y) {
            z = true;
        } else {
            z = false;
        }
        if (ev9Var.V != z || !this.K) {
            boolean z2 = this.K;
            ev9Var.V = z;
            this.K = true;
            b();
            i();
            ev9Var.l0 = 0.0f;
            setTranslationY(0.0f);
            setAlpha(1.0f);
            yoaVar.a(false);
            if (z2 && !pm.S1() && ev9Var.V == ev9Var.h() && !ev9Var.W) {
                ev9Var.m(true, false);
            }
            if (!ev9Var.g()) {
                ev9Var.d0 = false;
                pm.r(ev9Var.c0);
                ev9Var.l(false, false);
            }
            ev9Var.k(true, false);
            ev9Var.r();
            ev9Var.t();
            invalidate();
        }
        ut5 ut5Var = ev9Var.U;
        int i3 = ut5Var.a;
        int i4 = ut5Var.d;
        int i5 = ut5Var.b;
        int i6 = (size - i3) - ut5Var.c;
        float f = ev9Var.X;
        poaVar.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), 0);
        ev9Var.J.measure(View.MeasureSpec.makeMeasureSpec(i6, 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(92.0f), 1073741824));
        ev9Var.M.measure(qp8.g(16.0f, i6, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
        yoaVar.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        ev9Var.y.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(64.0f) + poaVar.getMeasuredHeight() + i5, 1073741824));
        ev9Var.H.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(164.0f) + i4, 1073741824));
        View backButton = poaVar.getBackButton();
        if (backButton != null && backButton.getHeight() > 0) {
            int left = backButton.getLeft();
            int height = backButton.getHeight() / 2;
            int top = left - backButton.getTop();
            ev9Var.k0 = poaVar.getMeasuredHeight() - backButton.getBottom();
            if (ev9Var.i0 != top || ev9Var.j0 != height + left) {
                ev9Var.i0 = top;
                ev9Var.j0 = height + left;
                invalidate();
            }
        } else if (ev9Var.j0 == 0) {
            ev9Var.j0 = pm.M(29.0f);
            post(new cv9(this, (byte) 0));
        }
        float M2 = i6 - (pm.M(7.0f) << 1);
        float f2 = ev9Var.w0;
        float f3 = 1.7777778f;
        if (f2 <= 0.0f) {
            f2 = 1.7777778f;
        }
        ev9Var.h0 = Math.max(i5, size2 - ((pm.M(8.0f) + (pm.M(92.0f) + (pm.M(16.0f) + (((pm.M(7.0f) + (poaVar.getMeasuredHeight() + ev9Var.i0)) - ev9Var.k0) + Math.min(Math.round(M2 / f2), (int) (size2 * 0.45f)))))) + i4));
        ev9Var.g0 = Math.max(g() + ev9Var.i0, i5);
        this.L = Math.round(pm.Y1(f, max, i5));
        int M3 = pm.M(7.0f) + ut5Var.a;
        int M4 = (pm.M(7.0f) + (poaVar.getMeasuredHeight() + ev9Var.g0)) - ev9Var.k0;
        int round = Math.round(pm.Y1(f, M3, 0));
        int round2 = Math.round(pm.Y1(f, M4, 0));
        int round3 = Math.round(pm.Y1(f, M3 + M, size));
        int round4 = Math.round(pm.Y1(f, M4 + min, size2));
        Rect rect = this.e;
        rect.set(round, round2, round3, round4);
        float f4 = ev9Var.w0;
        if (f4 > 0.0f) {
            f3 = f4;
        }
        float min2 = Math.min(rect.width() / f3, rect.height());
        float max2 = Math.max(rect.width() / f3, rect.height());
        ev9Var.e0 = min2;
        ev9Var.f0 = max2;
        float V1 = pm.V1(min2, max2, ev9Var.a0);
        int round5 = Math.round(V1);
        int round6 = Math.round(V1 * f3);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ev9Var.n.getLayoutParams();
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
        ev9 ev9Var = this.S;
        FrameLayout frameLayout = ev9Var.h;
        TextureView textureView = ev9Var.n;
        if (!ev9Var.M0) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked != 3) {
                            if (actionMasked != 5) {
                                if (actionMasked == 6 && this.I == 3) {
                                    e();
                                    return true;
                                }
                            }
                        }
                    }
                    if (this.I == 0 && !this.J && (c = c(motionEvent)) != 0) {
                        m(c, motionEvent);
                    }
                    int i2 = this.I;
                    if (i2 == 1) {
                        MotionEvent obtain = MotionEvent.obtain(motionEvent);
                        obtain.setLocation(motionEvent.getRawX(), motionEvent.getRawY());
                        this.n.addMovement(obtain);
                        obtain.recycle();
                        k(motionEvent.getRawY() - this.H);
                        return true;
                    } else if (i2 == 2) {
                        frameLayout.setTranslationY(motionEvent.getRawY() - this.H);
                        return true;
                    } else if (i2 == 3 && motionEvent.getPointerCount() >= 2) {
                        if (ev9Var.g() && textureView.getHeight() > 0) {
                            f2 = ev9Var.e0 / textureView.getHeight();
                        } else {
                            f2 = 1.0f;
                        }
                        float max = Math.max(0.5f * f2, Math.min(f2 * 4.0f, ((float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0))) / this.M));
                        textureView.setScaleX(max);
                        textureView.setScaleY(max);
                        textureView.setTranslationX(((motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f) - this.P);
                        textureView.setTranslationY(((motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f) - this.Q);
                    }
                }
                if (motionEvent.getActionMasked() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                int i3 = this.I;
                if (i3 == 1) {
                    this.n.computeCurrentVelocity(1000);
                    float yVelocity = this.n.getYVelocity();
                    int height = getHeight() - ev9Var.h0;
                    if (ev9Var.l0 < 0.0f) {
                        float f3 = f();
                        if (z && Math.abs(yVelocity) >= this.w) {
                            f = Math.max(-i, Math.min(this.x, yVelocity));
                        } else {
                            f = 0.0f;
                        }
                        if (ev9Var.m0 < 0.0f) {
                            l(-f3, 0.0f, 380.0f);
                        } else {
                            b();
                            int round = Math.round(ev9Var.l0);
                            int round2 = Math.round(f);
                            float f4 = -f3;
                            int round3 = Math.round(f4);
                            OverScroller overScroller = this.r;
                            overScroller.fling(0, round, 0, round2, 0, 0, round3, 0);
                            if (overScroller.getFinalY() > f4) {
                                if (ev9Var.h0 + overScroller.getFinalY() < a.getCurrentActionBarHeight() + ev9Var.U.b) {
                                    overScroller.abortAnimation();
                                    l(f4, f, 180.0f);
                                }
                            }
                            postOnAnimation(this.s);
                        }
                    } else if (z && (yVelocity > pm.M(700.0f) || (ev9Var.l0 > height / 3.0f && yVelocity > (-pm.M(300.0f))))) {
                        ev9Var.dismiss();
                    } else {
                        a(0.0f, 250L, null);
                    }
                } else if (i3 == 2) {
                    if (z && Math.abs(frameLayout.getTranslationY()) > pm.M(120.0f)) {
                        ev9Var.m(false, true);
                        ev9Var.a.setRequestedOrientation(-1);
                    } else {
                        frameLayout.animate().translationY(0.0f).setDuration(200L).setInterpolator(t43.f).start();
                    }
                } else if (i3 == 3) {
                    e();
                } else if (z && this.J && h(motionEvent.getY())) {
                    ev9Var.dismiss();
                } else if (z && ev9Var.W) {
                    ev9Var.k(!ev9Var.q0, true);
                }
                this.I = 0;
                return true;
            }
            this.y = motionEvent.getX();
            this.H = motionEvent.getRawY();
            this.I = 0;
            this.J = h(motionEvent.getY());
            return true;
        }
        return true;
    }

    @Override
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        ev9 ev9Var = this.S;
        if (ev9Var.n != null) {
            ev9Var.v();
        }
    }
}
