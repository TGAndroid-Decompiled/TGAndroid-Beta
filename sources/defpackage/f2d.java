package defpackage;

import android.animation.ValueAnimator;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class f2d extends FrameLayout {
    public int E;
    public float F;
    public float G;
    public float H;
    public float I;
    public ValueAnimator J;
    public jza K;
    public float L;
    public float M;
    public float N;
    public float O;
    public jza P;
    public float Q;
    public float R;
    public long S;
    public boolean T;
    public float U;
    public float V;
    public long W;
    public final int a;
    public boolean a0;
    public final short b;
    public final a2d b0;
    public View c;
    public float c0;
    public e2d d;
    public Runnable d0;
    public d2d e;
    public float e0;
    public uw4 f;
    public double f0;
    public long g0;
    public db9 h;
    public float h0;
    public float i0;
    public float j0;
    public final a2d k0;
    public int l0;
    public final b2d m0;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public f2d(int r4, android.content.Context r5, boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f2d.<init>(int, android.content.Context, boolean):void");
    }

    private void setIdleAnimationEnabled(boolean z) {
        e2d e2dVar = this.d;
        if (e2dVar != null) {
            e2dVar.setIdleAnimationEnabled(z);
        }
        d2d d2dVar = this.e;
        if (d2dVar != null) {
            d2dVar.setIdleAnimationEnabled(z);
        }
    }

    private void setRenderScale(float f) {
        e2d e2dVar = this.d;
        if (e2dVar != null) {
            e2dVar.setRenderScale(f);
        }
        if (this.e != null) {
            this.f.h = f / 3.5f;
        }
    }

    private void setRendererPaused(boolean z) {
        e2d e2dVar = this.d;
        if (e2dVar != null) {
            e2dVar.setPaused(z);
        }
        d2d d2dVar = this.e;
        if (d2dVar != null) {
            d2dVar.setPaused(z);
        }
    }

    public final void a(float f) {
        if (f > 1.0f && this.f != null) {
            setRenderScale(3.5f);
        }
        if (this.K == null) {
            jza jzaVar = new jza(new so4(this.c.getScaleX()));
            this.K = jzaVar;
            kza kzaVar = new kza(f);
            kzaVar.a(0.55f);
            kzaVar.b(280.0f);
            jzaVar.m = kzaVar;
            this.K.f(0.001f);
            this.K.b(new z1d(this, (byte) 0));
            this.K.a(new qx0(this, (byte) 14));
        }
        this.K.c(f);
    }

    public final void b() {
        uw4 uw4Var = this.f;
        if (uw4Var == null) {
            return;
        }
        float f = this.H;
        float f2 = this.h0;
        float f3 = this.j0;
        uw4Var.d = go4.z(1.0f, f3, f2, f);
        uw4Var.i = go4.z(1.0f, f3, this.i0, this.I);
    }

    public final void c(f2d f2dVar) {
        uw4 uw4Var;
        if (f2dVar != null && (uw4Var = f2dVar.f) != null && this.f != null) {
            this.H = uw4Var.d;
            this.I = uw4Var.i;
            b();
        }
    }

    public final void d() {
        ?? imageView = new ImageView(getContext());
        this.h = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        db9 db9Var = this.h;
        short s = this.b;
        db9Var.f(2131624354, s, s, null);
        this.h.getAnimatedDrawable().G(0);
        this.c = this.h;
        setOnClickListener(new c2d(this, (byte) 0));
        setClickable(!this.y);
    }

    public final void e(boolean z) {
        ValueAnimator valueAnimator;
        if (this.E != -1) {
            this.E = -1;
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            uw4 uw4Var = this.f;
            if (uw4Var != null) {
                if (z) {
                    this.h0 = (float) Math.IEEEremainder(uw4Var.d - this.H, 360.0d);
                    this.i0 = (float) Math.IEEEremainder(this.f.i - this.I, 360.0d);
                    this.j0 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.J = ofFloat;
                    ofFloat.setDuration(350L);
                    this.J.setInterpolator(f73.h);
                    this.J.addUpdateListener(new mjb(this, (byte) 26));
                    this.J.addListener(new rwc(this, (byte) 7));
                    this.J.start();
                } else {
                    this.j0 = 1.0f;
                    this.i0 = 0.0f;
                    this.h0 = 0.0f;
                    b();
                }
            }
        }
        if (!z && (valueAnimator = this.J) != null) {
            valueAnimator.removeAllListeners();
            this.J.cancel();
            this.J = null;
            this.j0 = 1.0f;
            this.i0 = 0.0f;
            this.h0 = 0.0f;
            b();
        }
        if (this.c != null) {
            if (z) {
                a(1.0f);
                return;
            }
            jza jzaVar = this.K;
            if (jzaVar != null) {
                jzaVar.d();
                this.K = null;
            }
            this.c.setScaleX(1.0f);
            this.c.setScaleY(1.0f);
            if (this.f != null) {
                setRenderScale(1.0f);
            }
        }
    }

    public final void f(boolean z, float f) {
        if (!z && f <= 1.001f && this.f != null) {
            setRenderScale(1.0f);
        }
    }

    public final void g() {
        this.y = true;
        setClipChildren(false);
        setClipToPadding(false);
        removeCallbacks(this.m0);
        setClickable(false);
        if (this.f != null) {
            e2d e2dVar = this.d;
            if (e2dVar != null) {
                e2dVar.K = 3.5f;
                e2dVar.a.h = e2dVar.J / 3.5f;
                e2dVar.f();
            }
            setIdleAnimationEnabled(false);
            uw4 uw4Var = this.f;
            this.H = uw4Var.d;
            this.I = uw4Var.i;
            if (this.r) {
                Choreographer choreographer = Choreographer.getInstance();
                a2d a2dVar = this.k0;
                choreographer.removeFrameCallback(a2dVar);
                this.g0 = 0L;
                Choreographer.getInstance().postFrameCallback(a2dVar);
            }
        }
    }

    public float getConversionWobble() {
        return this.L;
    }

    public float getFlightPitch() {
        uw4 uw4Var = this.f;
        if (uw4Var == null) {
            return 0.0f;
        }
        return (float) Math.toRadians(uw4Var.i + uw4Var.j);
    }

    public float getFlightYaw() {
        uw4 uw4Var = this.f;
        if (uw4Var == null) {
            return 0.0f;
        }
        return (float) Math.toRadians(uw4Var.d + uw4Var.f);
    }

    public final void h() {
        if (this.f != null) {
            e(false);
            this.l0++;
            removeCallbacks(this.m0);
            Choreographer.getInstance().removeFrameCallback(this.k0);
            this.g0 = 0L;
            this.e0 = 0.0f;
            m(null);
            setIdleAnimationEnabled(false);
            setRendererPaused(true);
            e2d e2dVar = this.d;
            if (e2dVar != null) {
                e2dVar.setPaused(true);
                e2dVar.onPause();
            }
            d2d d2dVar = this.e;
            if (d2dVar != null) {
                d2dVar.o();
            }
            removeView(this.c);
            this.d = null;
            this.e = null;
            this.f = null;
            d();
            View view = this.c;
            int i = this.a;
            addView(view, new FrameLayout.LayoutParams(i, i, 17));
            this.r = false;
            if (this.c0 != 0.0f) {
                this.h.getAnimatedDrawable().G(1);
            }
            j();
            Runnable runnable = this.d0;
            this.d0 = null;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final void i() {
        if (this.f != null && this.r && !this.y) {
            setIdleAnimationEnabled(true);
        }
    }

    public final void j() {
        boolean z;
        if (!this.s && this.n && isShown() && getWindowVisibility() == 0 && hasWindowFocus()) {
            z = true;
        } else {
            z = false;
        }
        if (this.r != z) {
            this.r = z;
            if (!z) {
                e(false);
            }
            int i = this.l0 + 1;
            this.l0 = i;
            if (this.f != null) {
                removeCallbacks(this.m0);
                setIdleAnimationEnabled(false);
                if (this.y) {
                    a2d a2dVar = this.k0;
                    if (z) {
                        Choreographer.getInstance().removeFrameCallback(a2dVar);
                        this.g0 = 0L;
                        Choreographer.getInstance().postFrameCallback(a2dVar);
                    } else {
                        Choreographer.getInstance().removeFrameCallback(a2dVar);
                        this.g0 = 0L;
                        this.e0 = 0.0f;
                    }
                } else if (z) {
                    uw4 uw4Var = this.f;
                    uw4Var.d = 0.0f;
                    uw4Var.i = 0.0f;
                    m(new hmc(this, i, (byte) 5));
                }
                setRendererPaused(!z);
                return;
            }
            db9 db9Var = this.h;
            if (db9Var != null) {
                if (z) {
                    if (!this.w || this.x) {
                        db9Var.d();
                    }
                    this.w = true;
                    return;
                }
                this.x = db9Var.b();
                this.h.i();
            }
        }
    }

    public final void k() {
        uw4 uw4Var = this.f;
        if (uw4Var != null) {
            uw4Var.f = this.U + this.M;
            return;
        }
        db9 db9Var = this.h;
        if (db9Var != null) {
            db9Var.setRotationY(this.U + this.M);
        }
    }

    public final void l(Runnable runnable) {
        this.d0 = runnable;
        if (this.f != null) {
            m(new b2d(this, (byte) 1));
        } else if (runnable != null) {
            post(new b2d(this, (byte) 1));
        }
    }

    public final void m(Runnable runnable) {
        e2d e2dVar = this.d;
        if (e2dVar != null) {
            e2dVar.w = runnable;
            if (e2dVar.s && runnable != null) {
                e2dVar.w = null;
                runnable.run();
            }
        }
        d2d d2dVar = this.e;
        if (d2dVar != null) {
            d2dVar.b0 = runnable;
            if (d2dVar.a0 && runnable != null) {
                d2dVar.b0 = null;
                runnable.run();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.n = true;
        j();
    }

    @Override
    public final void onDetachedFromWindow() {
        this.n = false;
        Choreographer.getInstance().removeFrameCallback(this.b0);
        jza jzaVar = this.P;
        if (jzaVar != null) {
            jzaVar.d();
            this.P = null;
            setTranslationX(0.0f);
        }
        this.Q = 0.0f;
        this.R = 0.0f;
        this.S = 0L;
        this.a0 = false;
        this.T = false;
        this.W = 0L;
        this.V = 0.0f;
        this.U = 0.0f;
        k();
        j();
        super.onDetachedFromWindow();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if ((isEnabled() && this.y && this.f != null && this.r) || super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int paddingLeft = getPaddingLeft();
        int i3 = this.a;
        int resolveSize = View.resolveSize(getPaddingRight() + paddingLeft + i3, i);
        int resolveSize2 = View.resolveSize(getPaddingBottom() + getPaddingTop() + i3, i2);
        setMeasuredDimension(resolveSize, resolveSize2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, Math.min((resolveSize - getPaddingLeft()) - getPaddingRight(), (resolveSize2 - getPaddingTop()) - getPaddingBottom())), 1073741824);
        this.c.measure(makeMeasureSpec, makeMeasureSpec);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled() && this.y && this.f != null && this.r) {
            int actionMasked = motionEvent.getActionMasked();
            int i = 0;
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked != 3) {
                            if (actionMasked != 6) {
                                if (this.E == -1) {
                                    return false;
                                }
                            } else if (motionEvent.getPointerId(motionEvent.getActionIndex()) == this.E) {
                                if (motionEvent.getActionIndex() == 0) {
                                    i = 1;
                                }
                                this.E = motionEvent.getPointerId(i);
                                this.F = motionEvent.getX(i);
                                this.G = motionEvent.getY(i);
                            }
                            return true;
                        }
                    } else {
                        int findPointerIndex = motionEvent.findPointerIndex(this.E);
                        if (findPointerIndex < 0) {
                            e(true);
                            return true;
                        }
                        float f = 0.8f / bm.p;
                        uw4 uw4Var = this.f;
                        uw4Var.d = go4.z(motionEvent.getX(findPointerIndex), this.F, f, uw4Var.d);
                        uw4 uw4Var2 = this.f;
                        uw4Var2.i = go4.z(motionEvent.getY(findPointerIndex), this.G, f, uw4Var2.i);
                        this.F = motionEvent.getX(findPointerIndex);
                        this.G = motionEvent.getY(findPointerIndex);
                        return true;
                    }
                }
                e(true);
                return true;
            }
            ValueAnimator valueAnimator = this.J;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.J.cancel();
                this.J = null;
            }
            this.e0 = 0.0f;
            this.E = motionEvent.getPointerId(0);
            this.F = motionEvent.getX();
            this.G = motionEvent.getY();
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            a(3.0f);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        j();
    }

    @Override
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        j();
    }

    @Override
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        j();
    }

    public void setContinuousRotation(float f) {
        this.c0 = f;
        g();
        setEnabled(false);
        db9 db9Var = this.h;
        if (db9Var != null) {
            db9Var.getAnimatedDrawable().G(1);
        }
    }

    public void setConversionWobble(float f) {
        this.L = f;
        uw4 uw4Var = this.f;
        if (uw4Var != null) {
            uw4Var.g = f + this.N;
            return;
        }
        db9 db9Var = this.h;
        if (db9Var != null) {
            db9Var.setRotation(f + this.N);
        }
    }

    @Override
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (!z) {
            e(false);
        }
    }

    public void setHeaderTilt(float f) {
        uw4 uw4Var = this.f;
        if (uw4Var != null) {
            uw4Var.j = f;
        }
    }

    public void setIntroProgress(float f) {
        float f2 = 1.0f;
        float f3 = 1.0f - f;
        float f4 = (2.0f * f3) + 1.0f;
        this.c.setScaleX(f4);
        this.c.setScaleY(f4);
        if (this.f != null) {
            if (f4 > 1.0f) {
                f2 = 3.5f;
            }
            setRenderScale(f2);
        }
        this.M = f3 * (-720.0f);
        this.N = ((float) Math.sin(f * 3.141592653589793d)) * 35.0f;
        k();
        uw4 uw4Var = this.f;
        if (uw4Var != null) {
            uw4Var.g = this.L + this.N;
            return;
        }
        db9 db9Var = this.h;
        if (db9Var != null) {
            db9Var.setRotation(this.L + this.N);
        }
    }

    public void setPaused(boolean z) {
        this.s = z;
        j();
    }

    public void setStarParticlesView(w4b w4bVar) {
        e2d e2dVar = this.d;
        if (e2dVar != null) {
            e2dVar.setStarParticlesView(w4bVar);
        }
        d2d d2dVar = this.e;
        if (d2dVar != null) {
            d2dVar.setStarParticlesView(w4bVar);
        }
    }
}
