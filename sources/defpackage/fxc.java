package defpackage;

import android.animation.ValueAnimator;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class fxc extends FrameLayout {
    public int E;
    public float F;
    public float G;
    public float H;
    public float I;
    public ValueAnimator J;
    public qua K;
    public float L;
    public float M;
    public float N;
    public float O;
    public qua P;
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
    public final axc b0;
    public View c;
    public float c0;
    public dxc d;
    public Runnable d0;
    public cxc e;
    public float e0;
    public wu4 f;
    public double f0;
    public long g0;
    public r69 h;
    public float h0;
    public float i0;
    public float j0;
    public final axc k0;
    public int l0;
    public final bxc m0;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public fxc(int r4, android.content.Context r5, boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fxc.<init>(int, android.content.Context, boolean):void");
    }

    private void setIdleAnimationEnabled(boolean z) {
        dxc dxcVar = this.d;
        if (dxcVar != null) {
            dxcVar.setIdleAnimationEnabled(z);
        }
        cxc cxcVar = this.e;
        if (cxcVar != null) {
            cxcVar.setIdleAnimationEnabled(z);
        }
    }

    private void setRenderScale(float f) {
        dxc dxcVar = this.d;
        if (dxcVar != null) {
            dxcVar.setRenderScale(f);
        }
        if (this.e != null) {
            this.f.h = f / 3.5f;
        }
    }

    private void setRendererPaused(boolean z) {
        dxc dxcVar = this.d;
        if (dxcVar != null) {
            dxcVar.setPaused(z);
        }
        cxc cxcVar = this.e;
        if (cxcVar != null) {
            cxcVar.setPaused(z);
        }
    }

    public final void a(float f) {
        if (f > 1.0f && this.f != null) {
            setRenderScale(3.5f);
        }
        if (this.K == null) {
            qua quaVar = new qua(new vm4(this.c.getScaleX()));
            this.K = quaVar;
            rua ruaVar = new rua(f);
            ruaVar.a(0.55f);
            ruaVar.b(280.0f);
            quaVar.m = ruaVar;
            this.K.f(0.001f);
            this.K.b(new zwc(this, (byte) 0));
            this.K.a(new tw0(this, (byte) 14));
        }
        this.K.c(f);
    }

    public final void b() {
        wu4 wu4Var = this.f;
        if (wu4Var == null) {
            return;
        }
        float f = this.H;
        float f2 = this.h0;
        float f3 = this.j0;
        wu4Var.d = nf4.A(1.0f, f3, f2, f);
        wu4Var.i = nf4.A(1.0f, f3, this.i0, this.I);
    }

    public final void c(fxc fxcVar) {
        wu4 wu4Var;
        if (fxcVar != null && (wu4Var = fxcVar.f) != null && this.f != null) {
            this.H = wu4Var.d;
            this.I = wu4Var.i;
            b();
        }
    }

    public final void d() {
        ?? imageView = new ImageView(getContext());
        this.h = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        r69 r69Var = this.h;
        short s = this.b;
        r69Var.f(2131624353, s, s, null);
        this.h.getAnimatedDrawable().F(0);
        this.c = this.h;
        setOnClickListener(new jxa(this, (byte) 26));
        setClickable(!this.y);
    }

    public final void e(boolean z) {
        ValueAnimator valueAnimator;
        if (this.E != -1) {
            this.E = -1;
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            wu4 wu4Var = this.f;
            if (wu4Var != null) {
                if (z) {
                    this.h0 = (float) Math.IEEEremainder(wu4Var.d - this.H, 360.0d);
                    this.i0 = (float) Math.IEEEremainder(this.f.i - this.I, 360.0d);
                    this.j0 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.J = ofFloat;
                    ofFloat.setDuration(350L);
                    this.J.setInterpolator(q53.h);
                    this.J.addUpdateListener(new v1c(this, (byte) 17));
                    this.J.addListener(new exc(this, (byte) 0));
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
            qua quaVar = this.K;
            if (quaVar != null) {
                quaVar.d();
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
            dxc dxcVar = this.d;
            if (dxcVar != null) {
                dxcVar.K = 3.5f;
                dxcVar.a.h = dxcVar.J / 3.5f;
                dxcVar.f();
            }
            setIdleAnimationEnabled(false);
            wu4 wu4Var = this.f;
            this.H = wu4Var.d;
            this.I = wu4Var.i;
            if (this.r) {
                Choreographer choreographer = Choreographer.getInstance();
                axc axcVar = this.k0;
                choreographer.removeFrameCallback(axcVar);
                this.g0 = 0L;
                Choreographer.getInstance().postFrameCallback(axcVar);
            }
        }
    }

    public float getConversionWobble() {
        return this.L;
    }

    public float getFlightPitch() {
        wu4 wu4Var = this.f;
        if (wu4Var == null) {
            return 0.0f;
        }
        return (float) Math.toRadians(wu4Var.i + wu4Var.j);
    }

    public float getFlightYaw() {
        wu4 wu4Var = this.f;
        if (wu4Var == null) {
            return 0.0f;
        }
        return (float) Math.toRadians(wu4Var.d + wu4Var.f);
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
            dxc dxcVar = this.d;
            if (dxcVar != null) {
                dxcVar.setPaused(true);
                dxcVar.onPause();
            }
            cxc cxcVar = this.e;
            if (cxcVar != null) {
                cxcVar.o();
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
                    axc axcVar = this.k0;
                    if (z) {
                        Choreographer.getInstance().removeFrameCallback(axcVar);
                        this.g0 = 0L;
                        Choreographer.getInstance().postFrameCallback(axcVar);
                    } else {
                        Choreographer.getInstance().removeFrameCallback(axcVar);
                        this.g0 = 0L;
                        this.e0 = 0.0f;
                    }
                } else if (z) {
                    wu4 wu4Var = this.f;
                    wu4Var.d = 0.0f;
                    wu4Var.i = 0.0f;
                    m(new yh7(this, i, (byte) 29));
                }
                setRendererPaused(!z);
                return;
            }
            r69 r69Var = this.h;
            if (r69Var != null) {
                if (z) {
                    if (!this.w || this.x) {
                        r69Var.d();
                    }
                    this.w = true;
                    return;
                }
                this.x = r69Var.b();
                this.h.i();
            }
        }
    }

    public final void k() {
        wu4 wu4Var = this.f;
        if (wu4Var != null) {
            wu4Var.f = this.U + this.M;
            return;
        }
        r69 r69Var = this.h;
        if (r69Var != null) {
            r69Var.setRotationY(this.U + this.M);
        }
    }

    public final void l(Runnable runnable) {
        this.d0 = runnable;
        if (this.f != null) {
            m(new bxc(this, (byte) 1));
        } else if (runnable != null) {
            post(new bxc(this, (byte) 1));
        }
    }

    public final void m(Runnable runnable) {
        dxc dxcVar = this.d;
        if (dxcVar != null) {
            dxcVar.w = runnable;
            if (dxcVar.s && runnable != null) {
                dxcVar.w = null;
                runnable.run();
            }
        }
        cxc cxcVar = this.e;
        if (cxcVar != null) {
            cxcVar.b0 = runnable;
            if (cxcVar.a0 && runnable != null) {
                cxcVar.b0 = null;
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
        qua quaVar = this.P;
        if (quaVar != null) {
            quaVar.d();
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
                        wu4 wu4Var = this.f;
                        wu4Var.d = nf4.A(motionEvent.getX(findPointerIndex), this.F, f, wu4Var.d);
                        wu4 wu4Var2 = this.f;
                        wu4Var2.i = nf4.A(motionEvent.getY(findPointerIndex), this.G, f, wu4Var2.i);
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
        r69 r69Var = this.h;
        if (r69Var != null) {
            r69Var.getAnimatedDrawable().F(1);
        }
    }

    public void setConversionWobble(float f) {
        this.L = f;
        wu4 wu4Var = this.f;
        if (wu4Var != null) {
            wu4Var.g = f + this.N;
            return;
        }
        r69 r69Var = this.h;
        if (r69Var != null) {
            r69Var.setRotation(f + this.N);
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
        wu4 wu4Var = this.f;
        if (wu4Var != null) {
            wu4Var.j = f;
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
        wu4 wu4Var = this.f;
        if (wu4Var != null) {
            wu4Var.g = this.L + this.N;
            return;
        }
        r69 r69Var = this.h;
        if (r69Var != null) {
            r69Var.setRotation(this.L + this.N);
        }
    }

    public void setPaused(boolean z) {
        this.s = z;
        j();
    }

    public void setStarParticlesView(a0b a0bVar) {
        dxc dxcVar = this.d;
        if (dxcVar != null) {
            dxcVar.setStarParticlesView(a0bVar);
        }
        cxc cxcVar = this.e;
        if (cxcVar != null) {
            cxcVar.setStarParticlesView(a0bVar);
        }
    }
}
