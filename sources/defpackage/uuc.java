package defpackage;

import android.animation.ValueAnimator;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class uuc extends FrameLayout {
    public int E;
    public float F;
    public float G;
    public float H;
    public float I;
    public ValueAnimator J;
    public hsa K;
    public float L;
    public float M;
    public float N;
    public float O;
    public hsa P;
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
    public final quc b0;
    public View c;
    public float c0;
    public tuc d;
    public Runnable d0;
    public suc e;
    public float e0;
    public vt4 f;
    public double f0;
    public long g0;
    public m49 h;
    public float h0;
    public float i0;
    public float j0;
    public final quc k0;
    public int l0;
    public final ruc m0;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public uuc(int r4, android.content.Context r5, boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uuc.<init>(int, android.content.Context, boolean):void");
    }

    private void setIdleAnimationEnabled(boolean z) {
        tuc tucVar = this.d;
        if (tucVar != null) {
            tucVar.setIdleAnimationEnabled(z);
        }
        suc sucVar = this.e;
        if (sucVar != null) {
            sucVar.setIdleAnimationEnabled(z);
        }
    }

    private void setRenderScale(float f) {
        tuc tucVar = this.d;
        if (tucVar != null) {
            tucVar.setRenderScale(f);
        }
        if (this.e != null) {
            this.f.h = f / 3.5f;
        }
    }

    private void setRendererPaused(boolean z) {
        tuc tucVar = this.d;
        if (tucVar != null) {
            tucVar.setPaused(z);
        }
        suc sucVar = this.e;
        if (sucVar != null) {
            sucVar.setPaused(z);
        }
    }

    public final void a(float f) {
        if (f > 1.0f && this.f != null) {
            setRenderScale(3.5f);
        }
        if (this.K == null) {
            hsa hsaVar = new hsa(new tl4(this.c.getScaleX()));
            this.K = hsaVar;
            isa isaVar = new isa(f);
            isaVar.a(0.55f);
            isaVar.b(280.0f);
            hsaVar.m = isaVar;
            this.K.f(0.001f);
            this.K.b(new ouc(this, (byte) 0));
            this.K.a(new iw0(this, (byte) 13));
        }
        this.K.c(f);
    }

    public final void b() {
        vt4 vt4Var = this.f;
        if (vt4Var == null) {
            return;
        }
        float f = this.H;
        float f2 = this.h0;
        float f3 = this.j0;
        vt4Var.d = me4.A(1.0f, f3, f2, f);
        vt4Var.i = me4.A(1.0f, f3, this.i0, this.I);
    }

    public final void c(uuc uucVar) {
        vt4 vt4Var;
        if (uucVar != null && (vt4Var = uucVar.f) != null && this.f != null) {
            this.H = vt4Var.d;
            this.I = vt4Var.i;
            b();
        }
    }

    public final void d() {
        ?? imageView = new ImageView(getContext());
        this.h = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        m49 m49Var = this.h;
        short s = this.b;
        m49Var.f(2131624353, s, s, null);
        this.h.getAnimatedDrawable().F(0);
        this.c = this.h;
        setOnClickListener(new ava(this, (byte) 26));
        setClickable(!this.y);
    }

    public final void e(boolean z) {
        ValueAnimator valueAnimator;
        if (this.E != -1) {
            this.E = -1;
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            vt4 vt4Var = this.f;
            if (vt4Var != null) {
                if (z) {
                    this.h0 = (float) Math.IEEEremainder(vt4Var.d - this.H, 360.0d);
                    this.i0 = (float) Math.IEEEremainder(this.f.i - this.I, 360.0d);
                    this.j0 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.J = ofFloat;
                    ofFloat.setDuration(350L);
                    this.J.setInterpolator(t43.h);
                    this.J.addUpdateListener(new h2c(this, (byte) 13));
                    this.J.addListener(new epb(this, (byte) 28));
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
            hsa hsaVar = this.K;
            if (hsaVar != null) {
                hsaVar.d();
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
            tuc tucVar = this.d;
            if (tucVar != null) {
                tucVar.K = 3.5f;
                tucVar.a.h = tucVar.J / 3.5f;
                tucVar.f();
            }
            setIdleAnimationEnabled(false);
            vt4 vt4Var = this.f;
            this.H = vt4Var.d;
            this.I = vt4Var.i;
            if (this.r) {
                Choreographer choreographer = Choreographer.getInstance();
                quc qucVar = this.k0;
                choreographer.removeFrameCallback(qucVar);
                this.g0 = 0L;
                Choreographer.getInstance().postFrameCallback(qucVar);
            }
        }
    }

    public float getConversionWobble() {
        return this.L;
    }

    public float getFlightPitch() {
        vt4 vt4Var = this.f;
        if (vt4Var == null) {
            return 0.0f;
        }
        return (float) Math.toRadians(vt4Var.i + vt4Var.j);
    }

    public float getFlightYaw() {
        vt4 vt4Var = this.f;
        if (vt4Var == null) {
            return 0.0f;
        }
        return (float) Math.toRadians(vt4Var.d + vt4Var.f);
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
            tuc tucVar = this.d;
            if (tucVar != null) {
                tucVar.setPaused(true);
                tucVar.onPause();
            }
            suc sucVar = this.e;
            if (sucVar != null) {
                sucVar.o();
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
                    quc qucVar = this.k0;
                    if (z) {
                        Choreographer.getInstance().removeFrameCallback(qucVar);
                        this.g0 = 0L;
                        Choreographer.getInstance().postFrameCallback(qucVar);
                    } else {
                        Choreographer.getInstance().removeFrameCallback(qucVar);
                        this.g0 = 0L;
                        this.e0 = 0.0f;
                    }
                } else if (z) {
                    vt4 vt4Var = this.f;
                    vt4Var.d = 0.0f;
                    vt4Var.i = 0.0f;
                    m(new puc(this, i, (byte) 0));
                }
                setRendererPaused(!z);
                return;
            }
            m49 m49Var = this.h;
            if (m49Var != null) {
                if (z) {
                    if (!this.w || this.x) {
                        m49Var.d();
                    }
                    this.w = true;
                    return;
                }
                this.x = m49Var.b();
                this.h.i();
            }
        }
    }

    public final void k() {
        vt4 vt4Var = this.f;
        if (vt4Var != null) {
            vt4Var.f = this.U + this.M;
            return;
        }
        m49 m49Var = this.h;
        if (m49Var != null) {
            m49Var.setRotationY(this.U + this.M);
        }
    }

    public final void l(Runnable runnable) {
        this.d0 = runnable;
        if (this.f != null) {
            m(new ruc(this, (byte) 1));
        } else if (runnable != null) {
            post(new ruc(this, (byte) 1));
        }
    }

    public final void m(Runnable runnable) {
        tuc tucVar = this.d;
        if (tucVar != null) {
            tucVar.w = runnable;
            if (tucVar.s && runnable != null) {
                tucVar.w = null;
                runnable.run();
            }
        }
        suc sucVar = this.e;
        if (sucVar != null) {
            sucVar.b0 = runnable;
            if (sucVar.a0 && runnable != null) {
                sucVar.b0 = null;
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
        hsa hsaVar = this.P;
        if (hsaVar != null) {
            hsaVar.d();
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
                        vt4 vt4Var = this.f;
                        vt4Var.d = me4.A(motionEvent.getX(findPointerIndex), this.F, f, vt4Var.d);
                        vt4 vt4Var2 = this.f;
                        vt4Var2.i = me4.A(motionEvent.getY(findPointerIndex), this.G, f, vt4Var2.i);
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
        m49 m49Var = this.h;
        if (m49Var != null) {
            m49Var.getAnimatedDrawable().F(1);
        }
    }

    public void setConversionWobble(float f) {
        this.L = f;
        vt4 vt4Var = this.f;
        if (vt4Var != null) {
            vt4Var.g = f + this.N;
            return;
        }
        m49 m49Var = this.h;
        if (m49Var != null) {
            m49Var.setRotation(f + this.N);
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
        vt4 vt4Var = this.f;
        if (vt4Var != null) {
            vt4Var.j = f;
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
        vt4 vt4Var = this.f;
        if (vt4Var != null) {
            vt4Var.g = this.L + this.N;
            return;
        }
        m49 m49Var = this.h;
        if (m49Var != null) {
            m49Var.setRotation(this.L + this.N);
        }
    }

    public void setPaused(boolean z) {
        this.s = z;
        j();
    }

    public void setStarParticlesView(sxa sxaVar) {
        tuc tucVar = this.d;
        if (tucVar != null) {
            tucVar.setStarParticlesView(sxaVar);
        }
        suc sucVar = this.e;
        if (sucVar != null) {
            sucVar.setStarParticlesView(sxaVar);
        }
    }
}
