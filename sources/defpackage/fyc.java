package defpackage;

import android.animation.ValueAnimator;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class fyc extends FrameLayout {
    public int E;
    public float F;
    public float G;
    public float H;
    public float I;
    public ValueAnimator J;
    public nva K;
    public float L;
    public float M;
    public float N;
    public float O;
    public nva P;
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
    public final ayc b0;
    public View c;
    public float c0;
    public dyc d;
    public Runnable d0;
    public cyc e;
    public float e0;
    public rv4 f;
    public double f0;
    public long g0;
    public o79 h;
    public float h0;
    public float i0;
    public float j0;
    public final ayc k0;
    public int l0;
    public final byc m0;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public fyc(int r4, android.content.Context r5, boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fyc.<init>(int, android.content.Context, boolean):void");
    }

    private void setIdleAnimationEnabled(boolean z) {
        dyc dycVar = this.d;
        if (dycVar != null) {
            dycVar.setIdleAnimationEnabled(z);
        }
        cyc cycVar = this.e;
        if (cycVar != null) {
            cycVar.setIdleAnimationEnabled(z);
        }
    }

    private void setRenderScale(float f) {
        dyc dycVar = this.d;
        if (dycVar != null) {
            dycVar.setRenderScale(f);
        }
        if (this.e != null) {
            this.f.h = f / 3.5f;
        }
    }

    private void setRendererPaused(boolean z) {
        dyc dycVar = this.d;
        if (dycVar != null) {
            dycVar.setPaused(z);
        }
        cyc cycVar = this.e;
        if (cycVar != null) {
            cycVar.setPaused(z);
        }
    }

    public final void a(float f) {
        if (f > 1.0f && this.f != null) {
            setRenderScale(3.5f);
        }
        if (this.K == null) {
            nva nvaVar = new nva(new qn4(this.c.getScaleX()));
            this.K = nvaVar;
            ova ovaVar = new ova(f);
            ovaVar.a(0.55f);
            ovaVar.b(280.0f);
            nvaVar.m = ovaVar;
            this.K.f(0.001f);
            this.K.b(new zxc(this, (byte) 0));
            this.K.a(new gx0(this, (byte) 14));
        }
        this.K.c(f);
    }

    public final void b() {
        rv4 rv4Var = this.f;
        if (rv4Var == null) {
            return;
        }
        float f = this.H;
        float f2 = this.h0;
        float f3 = this.j0;
        rv4Var.d = en4.z(1.0f, f3, f2, f);
        rv4Var.i = en4.z(1.0f, f3, this.i0, this.I);
    }

    public final void c(fyc fycVar) {
        rv4 rv4Var;
        if (fycVar != null && (rv4Var = fycVar.f) != null && this.f != null) {
            this.H = rv4Var.d;
            this.I = rv4Var.i;
            b();
        }
    }

    public final void d() {
        ?? imageView = new ImageView(getContext());
        this.h = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        o79 o79Var = this.h;
        short s = this.b;
        o79Var.f(2131624353, s, s, null);
        this.h.getAnimatedDrawable().G(0);
        this.c = this.h;
        setOnClickListener(new gya(this, (byte) 26));
        setClickable(!this.y);
    }

    public final void e(boolean z) {
        ValueAnimator valueAnimator;
        if (this.E != -1) {
            this.E = -1;
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            rv4 rv4Var = this.f;
            if (rv4Var != null) {
                if (z) {
                    this.h0 = (float) Math.IEEEremainder(rv4Var.d - this.H, 360.0d);
                    this.i0 = (float) Math.IEEEremainder(this.f.i - this.I, 360.0d);
                    this.j0 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.J = ofFloat;
                    ofFloat.setDuration(350L);
                    this.J.setInterpolator(k63.h);
                    this.J.addUpdateListener(new t2c(this, (byte) 17));
                    this.J.addListener(new eyc(this, (byte) 0));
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
            nva nvaVar = this.K;
            if (nvaVar != null) {
                nvaVar.d();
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
            dyc dycVar = this.d;
            if (dycVar != null) {
                dycVar.K = 3.5f;
                dycVar.a.h = dycVar.J / 3.5f;
                dycVar.f();
            }
            setIdleAnimationEnabled(false);
            rv4 rv4Var = this.f;
            this.H = rv4Var.d;
            this.I = rv4Var.i;
            if (this.r) {
                Choreographer choreographer = Choreographer.getInstance();
                ayc aycVar = this.k0;
                choreographer.removeFrameCallback(aycVar);
                this.g0 = 0L;
                Choreographer.getInstance().postFrameCallback(aycVar);
            }
        }
    }

    public float getConversionWobble() {
        return this.L;
    }

    public float getFlightPitch() {
        rv4 rv4Var = this.f;
        if (rv4Var == null) {
            return 0.0f;
        }
        return (float) Math.toRadians(rv4Var.i + rv4Var.j);
    }

    public float getFlightYaw() {
        rv4 rv4Var = this.f;
        if (rv4Var == null) {
            return 0.0f;
        }
        return (float) Math.toRadians(rv4Var.d + rv4Var.f);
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
            dyc dycVar = this.d;
            if (dycVar != null) {
                dycVar.setPaused(true);
                dycVar.onPause();
            }
            cyc cycVar = this.e;
            if (cycVar != null) {
                cycVar.o();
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
                    ayc aycVar = this.k0;
                    if (z) {
                        Choreographer.getInstance().removeFrameCallback(aycVar);
                        this.g0 = 0L;
                        Choreographer.getInstance().postFrameCallback(aycVar);
                    } else {
                        Choreographer.getInstance().removeFrameCallback(aycVar);
                        this.g0 = 0L;
                        this.e0 = 0.0f;
                    }
                } else if (z) {
                    rv4 rv4Var = this.f;
                    rv4Var.d = 0.0f;
                    rv4Var.i = 0.0f;
                    m(new axc(this, i, (byte) 1));
                }
                setRendererPaused(!z);
                return;
            }
            o79 o79Var = this.h;
            if (o79Var != null) {
                if (z) {
                    if (!this.w || this.x) {
                        o79Var.d();
                    }
                    this.w = true;
                    return;
                }
                this.x = o79Var.b();
                this.h.i();
            }
        }
    }

    public final void k() {
        rv4 rv4Var = this.f;
        if (rv4Var != null) {
            rv4Var.f = this.U + this.M;
            return;
        }
        o79 o79Var = this.h;
        if (o79Var != null) {
            o79Var.setRotationY(this.U + this.M);
        }
    }

    public final void l(Runnable runnable) {
        this.d0 = runnable;
        if (this.f != null) {
            m(new byc(this, (byte) 1));
        } else if (runnable != null) {
            post(new byc(this, (byte) 1));
        }
    }

    public final void m(Runnable runnable) {
        dyc dycVar = this.d;
        if (dycVar != null) {
            dycVar.w = runnable;
            if (dycVar.s && runnable != null) {
                dycVar.w = null;
                runnable.run();
            }
        }
        cyc cycVar = this.e;
        if (cycVar != null) {
            cycVar.b0 = runnable;
            if (cycVar.a0 && runnable != null) {
                cycVar.b0 = null;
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
        nva nvaVar = this.P;
        if (nvaVar != null) {
            nvaVar.d();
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
                        float f = 0.8f / pl.p;
                        rv4 rv4Var = this.f;
                        rv4Var.d = en4.z(motionEvent.getX(findPointerIndex), this.F, f, rv4Var.d);
                        rv4 rv4Var2 = this.f;
                        rv4Var2.i = en4.z(motionEvent.getY(findPointerIndex), this.G, f, rv4Var2.i);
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
        o79 o79Var = this.h;
        if (o79Var != null) {
            o79Var.getAnimatedDrawable().G(1);
        }
    }

    public void setConversionWobble(float f) {
        this.L = f;
        rv4 rv4Var = this.f;
        if (rv4Var != null) {
            rv4Var.g = f + this.N;
            return;
        }
        o79 o79Var = this.h;
        if (o79Var != null) {
            o79Var.setRotation(f + this.N);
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
        rv4 rv4Var = this.f;
        if (rv4Var != null) {
            rv4Var.j = f;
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
        rv4 rv4Var = this.f;
        if (rv4Var != null) {
            rv4Var.g = this.L + this.N;
            return;
        }
        o79 o79Var = this.h;
        if (o79Var != null) {
            o79Var.setRotation(this.L + this.N);
        }
    }

    public void setPaused(boolean z) {
        this.s = z;
        j();
    }

    public void setStarParticlesView(x0b x0bVar) {
        dyc dycVar = this.d;
        if (dycVar != null) {
            dycVar.setStarParticlesView(x0bVar);
        }
        cyc cycVar = this.e;
        if (cycVar != null) {
            cycVar.setStarParticlesView(x0bVar);
        }
    }
}
