package defpackage;

import android.animation.ValueAnimator;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class c0d extends FrameLayout {
    public int E;
    public float F;
    public float G;
    public float H;
    public float I;
    public ValueAnimator J;
    public jxa K;
    public float L;
    public float M;
    public float N;
    public float O;
    public jxa P;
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
    public final yzc b0;
    public View c;
    public float c0;
    public b0d d;
    public Runnable d0;
    public a0d e;
    public float e0;
    public ew4 f;
    public double f0;
    public long g0;
    public g99 h;
    public float h0;
    public float i0;
    public float j0;
    public final yzc k0;
    public int l0;
    public final zzc m0;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public c0d(int r4, android.content.Context r5, boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c0d.<init>(int, android.content.Context, boolean):void");
    }

    private void setIdleAnimationEnabled(boolean z) {
        b0d b0dVar = this.d;
        if (b0dVar != null) {
            b0dVar.setIdleAnimationEnabled(z);
        }
        a0d a0dVar = this.e;
        if (a0dVar != null) {
            a0dVar.setIdleAnimationEnabled(z);
        }
    }

    private void setRenderScale(float f) {
        b0d b0dVar = this.d;
        if (b0dVar != null) {
            b0dVar.setRenderScale(f);
        }
        if (this.e != null) {
            this.f.h = f / 3.5f;
        }
    }

    private void setRendererPaused(boolean z) {
        b0d b0dVar = this.d;
        if (b0dVar != null) {
            b0dVar.setPaused(z);
        }
        a0d a0dVar = this.e;
        if (a0dVar != null) {
            a0dVar.setPaused(z);
        }
    }

    public final void a(float f) {
        if (f > 1.0f && this.f != null) {
            setRenderScale(3.5f);
        }
        if (this.K == null) {
            jxa jxaVar = new jxa(new ao4(this.c.getScaleX()));
            this.K = jxaVar;
            kxa kxaVar = new kxa(f);
            kxaVar.a(0.55f);
            kxaVar.b(280.0f);
            jxaVar.m = kxaVar;
            this.K.f(0.001f);
            this.K.b(new xzc(this, (byte) 0));
            this.K.a(new lx0(this, (byte) 14));
        }
        this.K.c(f);
    }

    public final void b() {
        ew4 ew4Var = this.f;
        if (ew4Var == null) {
            return;
        }
        float f = this.H;
        float f2 = this.h0;
        float f3 = this.j0;
        ew4Var.d = xg4.A(1.0f, f3, f2, f);
        ew4Var.i = xg4.A(1.0f, f3, this.i0, this.I);
    }

    public final void c(c0d c0dVar) {
        ew4 ew4Var;
        if (c0dVar != null && (ew4Var = c0dVar.f) != null && this.f != null) {
            this.H = ew4Var.d;
            this.I = ew4Var.i;
            b();
        }
    }

    public final void d() {
        ?? imageView = new ImageView(getContext());
        this.h = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        g99 g99Var = this.h;
        short s = this.b;
        g99Var.f(2131624354, s, s, null);
        this.h.getAnimatedDrawable().G(0);
        this.c = this.h;
        setOnClickListener(new mya(this, (byte) 27));
        setClickable(!this.y);
    }

    public final void e(boolean z) {
        ValueAnimator valueAnimator;
        if (this.E != -1) {
            this.E = -1;
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            ew4 ew4Var = this.f;
            if (ew4Var != null) {
                if (z) {
                    this.h0 = (float) Math.IEEEremainder(ew4Var.d - this.H, 360.0d);
                    this.i0 = (float) Math.IEEEremainder(this.f.i - this.I, 360.0d);
                    this.j0 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.J = ofFloat;
                    ofFloat.setDuration(350L);
                    this.J.setInterpolator(n63.h);
                    this.J.addUpdateListener(new dxb(this, (byte) 21));
                    this.J.addListener(new xwc(this, (byte) 4));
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
            jxa jxaVar = this.K;
            if (jxaVar != null) {
                jxaVar.d();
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
            b0d b0dVar = this.d;
            if (b0dVar != null) {
                b0dVar.K = 3.5f;
                b0dVar.a.h = b0dVar.J / 3.5f;
                b0dVar.f();
            }
            setIdleAnimationEnabled(false);
            ew4 ew4Var = this.f;
            this.H = ew4Var.d;
            this.I = ew4Var.i;
            if (this.r) {
                Choreographer choreographer = Choreographer.getInstance();
                yzc yzcVar = this.k0;
                choreographer.removeFrameCallback(yzcVar);
                this.g0 = 0L;
                Choreographer.getInstance().postFrameCallback(yzcVar);
            }
        }
    }

    public float getConversionWobble() {
        return this.L;
    }

    public float getFlightPitch() {
        ew4 ew4Var = this.f;
        if (ew4Var == null) {
            return 0.0f;
        }
        return (float) Math.toRadians(ew4Var.i + ew4Var.j);
    }

    public float getFlightYaw() {
        ew4 ew4Var = this.f;
        if (ew4Var == null) {
            return 0.0f;
        }
        return (float) Math.toRadians(ew4Var.d + ew4Var.f);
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
            b0d b0dVar = this.d;
            if (b0dVar != null) {
                b0dVar.setPaused(true);
                b0dVar.onPause();
            }
            a0d a0dVar = this.e;
            if (a0dVar != null) {
                a0dVar.o();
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
                    yzc yzcVar = this.k0;
                    if (z) {
                        Choreographer.getInstance().removeFrameCallback(yzcVar);
                        this.g0 = 0L;
                        Choreographer.getInstance().postFrameCallback(yzcVar);
                    } else {
                        Choreographer.getInstance().removeFrameCallback(yzcVar);
                        this.g0 = 0L;
                        this.e0 = 0.0f;
                    }
                } else if (z) {
                    ew4 ew4Var = this.f;
                    ew4Var.d = 0.0f;
                    ew4Var.i = 0.0f;
                    m(new lqc(this, i, (byte) 4));
                }
                setRendererPaused(!z);
                return;
            }
            g99 g99Var = this.h;
            if (g99Var != null) {
                if (z) {
                    if (!this.w || this.x) {
                        g99Var.d();
                    }
                    this.w = true;
                    return;
                }
                this.x = g99Var.b();
                this.h.i();
            }
        }
    }

    public final void k() {
        ew4 ew4Var = this.f;
        if (ew4Var != null) {
            ew4Var.f = this.U + this.M;
            return;
        }
        g99 g99Var = this.h;
        if (g99Var != null) {
            g99Var.setRotationY(this.U + this.M);
        }
    }

    public final void l(Runnable runnable) {
        this.d0 = runnable;
        if (this.f != null) {
            m(new zzc(this, (byte) 1));
        } else if (runnable != null) {
            post(new zzc(this, (byte) 1));
        }
    }

    public final void m(Runnable runnable) {
        b0d b0dVar = this.d;
        if (b0dVar != null) {
            b0dVar.w = runnable;
            if (b0dVar.s && runnable != null) {
                b0dVar.w = null;
                runnable.run();
            }
        }
        a0d a0dVar = this.e;
        if (a0dVar != null) {
            a0dVar.b0 = runnable;
            if (a0dVar.a0 && runnable != null) {
                a0dVar.b0 = null;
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
        jxa jxaVar = this.P;
        if (jxaVar != null) {
            jxaVar.d();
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
                        float f = 0.8f / ul.p;
                        ew4 ew4Var = this.f;
                        ew4Var.d = xg4.A(motionEvent.getX(findPointerIndex), this.F, f, ew4Var.d);
                        ew4 ew4Var2 = this.f;
                        ew4Var2.i = xg4.A(motionEvent.getY(findPointerIndex), this.G, f, ew4Var2.i);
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
        g99 g99Var = this.h;
        if (g99Var != null) {
            g99Var.getAnimatedDrawable().G(1);
        }
    }

    public void setConversionWobble(float f) {
        this.L = f;
        ew4 ew4Var = this.f;
        if (ew4Var != null) {
            ew4Var.g = f + this.N;
            return;
        }
        g99 g99Var = this.h;
        if (g99Var != null) {
            g99Var.setRotation(f + this.N);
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
        ew4 ew4Var = this.f;
        if (ew4Var != null) {
            ew4Var.j = f;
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
        ew4 ew4Var = this.f;
        if (ew4Var != null) {
            ew4Var.g = this.L + this.N;
            return;
        }
        g99 g99Var = this.h;
        if (g99Var != null) {
            g99Var.setRotation(this.L + this.N);
        }
    }

    public void setPaused(boolean z) {
        this.s = z;
        j();
    }

    public void setStarParticlesView(t2b t2bVar) {
        b0d b0dVar = this.d;
        if (b0dVar != null) {
            b0dVar.setStarParticlesView(t2bVar);
        }
        a0d a0dVar = this.e;
        if (a0dVar != null) {
            a0dVar.setStarParticlesView(t2bVar);
        }
    }
}
