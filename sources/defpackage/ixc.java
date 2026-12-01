package defpackage;

import android.animation.ValueAnimator;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class ixc extends FrameLayout {
    public int E;
    public float F;
    public float G;
    public float H;
    public float I;
    public ValueAnimator J;
    public tua K;
    public float L;
    public float M;
    public float N;
    public float O;
    public tua P;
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
    public final dxc b0;
    public View c;
    public float c0;
    public gxc d;
    public Runnable d0;
    public fxc e;
    public float e0;
    public xu4 f;
    public double f0;
    public long g0;
    public u69 h;
    public float h0;
    public float i0;
    public float j0;
    public final dxc k0;
    public int l0;
    public final exc m0;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public ixc(int r4, android.content.Context r5, boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ixc.<init>(int, android.content.Context, boolean):void");
    }

    private void setIdleAnimationEnabled(boolean z) {
        gxc gxcVar = this.d;
        if (gxcVar != null) {
            gxcVar.setIdleAnimationEnabled(z);
        }
        fxc fxcVar = this.e;
        if (fxcVar != null) {
            fxcVar.setIdleAnimationEnabled(z);
        }
    }

    private void setRenderScale(float f) {
        gxc gxcVar = this.d;
        if (gxcVar != null) {
            gxcVar.setRenderScale(f);
        }
        if (this.e != null) {
            this.f.h = f / 3.5f;
        }
    }

    private void setRendererPaused(boolean z) {
        gxc gxcVar = this.d;
        if (gxcVar != null) {
            gxcVar.setPaused(z);
        }
        fxc fxcVar = this.e;
        if (fxcVar != null) {
            fxcVar.setPaused(z);
        }
    }

    public final void a(float f) {
        if (f > 1.0f && this.f != null) {
            setRenderScale(3.5f);
        }
        if (this.K == null) {
            tua tuaVar = new tua(new wm4(this.c.getScaleX()));
            this.K = tuaVar;
            uua uuaVar = new uua(f);
            uuaVar.a(0.55f);
            uuaVar.b(280.0f);
            tuaVar.m = uuaVar;
            this.K.f(0.001f);
            this.K.b(new cxc(this, (byte) 0));
            this.K.a(new tw0(this, (byte) 14));
        }
        this.K.c(f);
    }

    public final void b() {
        xu4 xu4Var = this.f;
        if (xu4Var == null) {
            return;
        }
        float f = this.H;
        float f2 = this.h0;
        float f3 = this.j0;
        xu4Var.d = of4.A(1.0f, f3, f2, f);
        xu4Var.i = of4.A(1.0f, f3, this.i0, this.I);
    }

    public final void c(ixc ixcVar) {
        xu4 xu4Var;
        if (ixcVar != null && (xu4Var = ixcVar.f) != null && this.f != null) {
            this.H = xu4Var.d;
            this.I = xu4Var.i;
            b();
        }
    }

    public final void d() {
        ?? imageView = new ImageView(getContext());
        this.h = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        u69 u69Var = this.h;
        short s = this.b;
        u69Var.f(2131624353, s, s, null);
        this.h.getAnimatedDrawable().F(0);
        this.c = this.h;
        setOnClickListener(new mxa(this, (byte) 26));
        setClickable(!this.y);
    }

    public final void e(boolean z) {
        ValueAnimator valueAnimator;
        if (this.E != -1) {
            this.E = -1;
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            xu4 xu4Var = this.f;
            if (xu4Var != null) {
                if (z) {
                    this.h0 = (float) Math.IEEEremainder(xu4Var.d - this.H, 360.0d);
                    this.i0 = (float) Math.IEEEremainder(this.f.i - this.I, 360.0d);
                    this.j0 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.J = ofFloat;
                    ofFloat.setDuration(350L);
                    this.J.setInterpolator(q53.h);
                    this.J.addUpdateListener(new y1c(this, (byte) 17));
                    this.J.addListener(new hxc(this, (byte) 0));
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
            tua tuaVar = this.K;
            if (tuaVar != null) {
                tuaVar.d();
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
            gxc gxcVar = this.d;
            if (gxcVar != null) {
                gxcVar.K = 3.5f;
                gxcVar.a.h = gxcVar.J / 3.5f;
                gxcVar.f();
            }
            setIdleAnimationEnabled(false);
            xu4 xu4Var = this.f;
            this.H = xu4Var.d;
            this.I = xu4Var.i;
            if (this.r) {
                Choreographer choreographer = Choreographer.getInstance();
                dxc dxcVar = this.k0;
                choreographer.removeFrameCallback(dxcVar);
                this.g0 = 0L;
                Choreographer.getInstance().postFrameCallback(dxcVar);
            }
        }
    }

    public float getConversionWobble() {
        return this.L;
    }

    public float getFlightPitch() {
        xu4 xu4Var = this.f;
        if (xu4Var == null) {
            return 0.0f;
        }
        return (float) Math.toRadians(xu4Var.i + xu4Var.j);
    }

    public float getFlightYaw() {
        xu4 xu4Var = this.f;
        if (xu4Var == null) {
            return 0.0f;
        }
        return (float) Math.toRadians(xu4Var.d + xu4Var.f);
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
            gxc gxcVar = this.d;
            if (gxcVar != null) {
                gxcVar.setPaused(true);
                gxcVar.onPause();
            }
            fxc fxcVar = this.e;
            if (fxcVar != null) {
                fxcVar.o();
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
                this.h.getAnimatedDrawable().F(1);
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
                    dxc dxcVar = this.k0;
                    if (z) {
                        Choreographer.getInstance().removeFrameCallback(dxcVar);
                        this.g0 = 0L;
                        Choreographer.getInstance().postFrameCallback(dxcVar);
                    } else {
                        Choreographer.getInstance().removeFrameCallback(dxcVar);
                        this.g0 = 0L;
                        this.e0 = 0.0f;
                    }
                } else if (z) {
                    xu4 xu4Var = this.f;
                    xu4Var.d = 0.0f;
                    xu4Var.i = 0.0f;
                    m(new zh7(this, i, (byte) 29));
                }
                setRendererPaused(!z);
                return;
            }
            u69 u69Var = this.h;
            if (u69Var != null) {
                if (z) {
                    if (!this.w || this.x) {
                        u69Var.d();
                    }
                    this.w = true;
                    return;
                }
                this.x = u69Var.b();
                this.h.i();
            }
        }
    }

    public final void k() {
        xu4 xu4Var = this.f;
        if (xu4Var != null) {
            xu4Var.f = this.U + this.M;
            return;
        }
        u69 u69Var = this.h;
        if (u69Var != null) {
            u69Var.setRotationY(this.U + this.M);
        }
    }

    public final void l(Runnable runnable) {
        this.d0 = runnable;
        if (this.f != null) {
            m(new exc(this, (byte) 1));
        } else if (runnable != null) {
            post(new exc(this, (byte) 1));
        }
    }

    public final void m(Runnable runnable) {
        gxc gxcVar = this.d;
        if (gxcVar != null) {
            gxcVar.w = runnable;
            if (gxcVar.s && runnable != null) {
                gxcVar.w = null;
                runnable.run();
            }
        }
        fxc fxcVar = this.e;
        if (fxcVar != null) {
            fxcVar.b0 = runnable;
            if (fxcVar.a0 && runnable != null) {
                fxcVar.b0 = null;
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
        tua tuaVar = this.P;
        if (tuaVar != null) {
            tuaVar.d();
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
                        float f = 0.8f / gl.p;
                        xu4 xu4Var = this.f;
                        xu4Var.d = of4.A(motionEvent.getX(findPointerIndex), this.F, f, xu4Var.d);
                        xu4 xu4Var2 = this.f;
                        xu4Var2.i = of4.A(motionEvent.getY(findPointerIndex), this.G, f, xu4Var2.i);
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
        u69 u69Var = this.h;
        if (u69Var != null) {
            u69Var.getAnimatedDrawable().F(1);
        }
    }

    public void setConversionWobble(float f) {
        this.L = f;
        xu4 xu4Var = this.f;
        if (xu4Var != null) {
            xu4Var.g = f + this.N;
            return;
        }
        u69 u69Var = this.h;
        if (u69Var != null) {
            u69Var.setRotation(f + this.N);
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
        xu4 xu4Var = this.f;
        if (xu4Var != null) {
            xu4Var.j = f;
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
        xu4 xu4Var = this.f;
        if (xu4Var != null) {
            xu4Var.g = this.L + this.N;
            return;
        }
        u69 u69Var = this.h;
        if (u69Var != null) {
            u69Var.setRotation(this.L + this.N);
        }
    }

    public void setPaused(boolean z) {
        this.s = z;
        j();
    }

    public void setStarParticlesView(d0b d0bVar) {
        gxc gxcVar = this.d;
        if (gxcVar != null) {
            gxcVar.setStarParticlesView(d0bVar);
        }
        fxc fxcVar = this.e;
        if (fxcVar != null) {
            fxcVar.setStarParticlesView(d0bVar);
        }
    }
}
