package defpackage;

import android.animation.ValueAnimator;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class btf extends FrameLayout {
    public int H;
    public float I;
    public float J;
    public float K;
    public float L;
    public ValueAnimator M;
    public sza N;
    public float O;
    public float P;
    public float Q;
    public float R;
    public sza S;
    public float T;
    public float U;
    public long V;
    public boolean W;
    public final int a;
    public float a0;
    public final short b;
    public float b0;
    public View c;
    public long c0;
    public atf d;
    public boolean d0;
    public zsf e;
    public final xsf e0;
    public by4 f;
    public float f0;
    public Runnable g0;
    public lc9 h;
    public float h0;
    public double i0;
    public long j0;
    public float k0;
    public float l0;
    public float m0;
    public boolean n;
    public final xsf n0;
    public int o0;
    public final ysf p0;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public btf(int r4, android.content.Context r5, boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.btf.<init>(int, android.content.Context, boolean):void");
    }

    private void setIdleAnimationEnabled(boolean z) {
        atf atfVar = this.d;
        if (atfVar != null) {
            atfVar.setIdleAnimationEnabled(z);
        }
        zsf zsfVar = this.e;
        if (zsfVar != null) {
            zsfVar.setIdleAnimationEnabled(z);
        }
    }

    private void setRenderScale(float f) {
        atf atfVar = this.d;
        if (atfVar != null) {
            atfVar.setRenderScale(f);
        }
        if (this.e != null) {
            this.f.h = f / 3.5f;
        }
    }

    private void setRendererPaused(boolean z) {
        atf atfVar = this.d;
        if (atfVar != null) {
            atfVar.setPaused(z);
        }
        zsf zsfVar = this.e;
        if (zsfVar != null) {
            zsfVar.setPaused(z);
        }
    }

    public final void a(float f) {
        if (f > 1.0f && this.f != null) {
            setRenderScale(3.5f);
        }
        if (this.N == null) {
            sza szaVar = new sza(new pp4(this.c.getScaleX()));
            this.N = szaVar;
            tza tzaVar = new tza(f);
            tzaVar.a(0.55f);
            tzaVar.b(280.0f);
            szaVar.m = tzaVar;
            this.N.f(0.001f);
            this.N.b(new wsf(this, (byte) 0));
            this.N.a(new yx0(this, (byte) 14));
        }
        this.N.c(f);
    }

    public final void b() {
        by4 by4Var = this.f;
        if (by4Var == null) {
            return;
        }
        float f = this.K;
        float f2 = this.k0;
        float f3 = this.m0;
        by4Var.d = sh4.z(1.0f, f3, f2, f);
        by4Var.i = sh4.z(1.0f, f3, this.l0, this.L);
    }

    public final void c(btf btfVar) {
        by4 by4Var;
        if (btfVar != null && (by4Var = btfVar.f) != null && this.f != null) {
            this.K = by4Var.d;
            this.L = by4Var.i;
            b();
        }
    }

    public final void d() {
        ?? imageView = new ImageView(getContext());
        this.h = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        lc9 lc9Var = this.h;
        short s = this.b;
        lc9Var.f(2131624371, s, s, null);
        this.h.getAnimatedDrawable().G(0);
        this.c = this.h;
        setOnClickListener(new tve(this, (byte) 7));
        setClickable(!this.y);
    }

    public final void e(boolean z) {
        ValueAnimator valueAnimator;
        if (this.H != -1) {
            this.H = -1;
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            by4 by4Var = this.f;
            if (by4Var != null) {
                if (z) {
                    this.k0 = (float) Math.IEEEremainder(by4Var.d - this.K, 360.0d);
                    this.l0 = (float) Math.IEEEremainder(this.f.i - this.L, 360.0d);
                    this.m0 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.M = ofFloat;
                    ofFloat.setDuration(350L);
                    this.M.setInterpolator(i63.h);
                    this.M.addUpdateListener(new jib(this, (byte) 29));
                    this.M.addListener(new fkf(this, (byte) 12));
                    this.M.start();
                } else {
                    this.m0 = 1.0f;
                    this.l0 = 0.0f;
                    this.k0 = 0.0f;
                    b();
                }
            }
        }
        if (!z && (valueAnimator = this.M) != null) {
            valueAnimator.removeAllListeners();
            this.M.cancel();
            this.M = null;
            this.m0 = 1.0f;
            this.l0 = 0.0f;
            this.k0 = 0.0f;
            b();
        }
        if (this.c != null) {
            if (z) {
                a(1.0f);
                return;
            }
            sza szaVar = this.N;
            if (szaVar != null) {
                szaVar.d();
                this.N = null;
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
        removeCallbacks(this.p0);
        setClickable(false);
        if (this.f != null) {
            atf atfVar = this.d;
            if (atfVar != null) {
                atfVar.N = 3.5f;
                atfVar.a.h = atfVar.M / 3.5f;
                atfVar.f();
            }
            setIdleAnimationEnabled(false);
            by4 by4Var = this.f;
            this.K = by4Var.d;
            this.L = by4Var.i;
            if (this.r) {
                Choreographer choreographer = Choreographer.getInstance();
                xsf xsfVar = this.n0;
                choreographer.removeFrameCallback(xsfVar);
                this.j0 = 0L;
                Choreographer.getInstance().postFrameCallback(xsfVar);
            }
        }
    }

    public float getConversionWobble() {
        return this.O;
    }

    public float getFlightPitch() {
        by4 by4Var = this.f;
        if (by4Var == null) {
            return 0.0f;
        }
        return (float) Math.toRadians(by4Var.i + by4Var.j);
    }

    public float getFlightYaw() {
        by4 by4Var = this.f;
        if (by4Var == null) {
            return 0.0f;
        }
        return (float) Math.toRadians(by4Var.d + by4Var.f);
    }

    public final void h() {
        if (this.f != null) {
            e(false);
            this.o0++;
            removeCallbacks(this.p0);
            Choreographer.getInstance().removeFrameCallback(this.n0);
            this.j0 = 0L;
            this.h0 = 0.0f;
            m(null);
            setIdleAnimationEnabled(false);
            setRendererPaused(true);
            atf atfVar = this.d;
            if (atfVar != null) {
                atfVar.setPaused(true);
                atfVar.onPause();
            }
            zsf zsfVar = this.e;
            if (zsfVar != null) {
                zsfVar.o();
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
            if (this.f0 != 0.0f) {
                this.h.getAnimatedDrawable().G(1);
            }
            j();
            Runnable runnable = this.g0;
            this.g0 = null;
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
            int i = this.o0 + 1;
            this.o0 = i;
            if (this.f != null) {
                removeCallbacks(this.p0);
                setIdleAnimationEnabled(false);
                if (this.y) {
                    xsf xsfVar = this.n0;
                    if (z) {
                        Choreographer.getInstance().removeFrameCallback(xsfVar);
                        this.j0 = 0L;
                        Choreographer.getInstance().postFrameCallback(xsfVar);
                    } else {
                        Choreographer.getInstance().removeFrameCallback(xsfVar);
                        this.j0 = 0L;
                        this.h0 = 0.0f;
                    }
                } else if (z) {
                    by4 by4Var = this.f;
                    by4Var.d = 0.0f;
                    by4Var.i = 0.0f;
                    m(new o1f(this, i, (byte) 8));
                }
                setRendererPaused(!z);
                return;
            }
            lc9 lc9Var = this.h;
            if (lc9Var != null) {
                if (z) {
                    if (!this.w || this.x) {
                        lc9Var.d();
                    }
                    this.w = true;
                    return;
                }
                this.x = lc9Var.b();
                this.h.i();
            }
        }
    }

    public final void k() {
        by4 by4Var = this.f;
        if (by4Var != null) {
            by4Var.f = this.a0 + this.P;
            return;
        }
        lc9 lc9Var = this.h;
        if (lc9Var != null) {
            lc9Var.setRotationY(this.a0 + this.P);
        }
    }

    public final void l(Runnable runnable) {
        this.g0 = runnable;
        if (this.f != null) {
            m(new ysf(this, (byte) 1));
        } else if (runnable != null) {
            post(new ysf(this, (byte) 1));
        }
    }

    public final void m(Runnable runnable) {
        atf atfVar = this.d;
        if (atfVar != null) {
            atfVar.w = runnable;
            if (atfVar.s && runnable != null) {
                atfVar.w = null;
                runnable.run();
            }
        }
        zsf zsfVar = this.e;
        if (zsfVar != null) {
            zsfVar.e0 = runnable;
            if (zsfVar.d0 && runnable != null) {
                zsfVar.e0 = null;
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
        Choreographer.getInstance().removeFrameCallback(this.e0);
        sza szaVar = this.S;
        if (szaVar != null) {
            szaVar.d();
            this.S = null;
            setTranslationX(0.0f);
        }
        this.T = 0.0f;
        this.U = 0.0f;
        this.V = 0L;
        this.d0 = false;
        this.W = false;
        this.c0 = 0L;
        this.b0 = 0.0f;
        this.a0 = 0.0f;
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
                                if (this.H == -1) {
                                    return false;
                                }
                            } else if (motionEvent.getPointerId(motionEvent.getActionIndex()) == this.H) {
                                if (motionEvent.getActionIndex() == 0) {
                                    i = 1;
                                }
                                this.H = motionEvent.getPointerId(i);
                                this.I = motionEvent.getX(i);
                                this.J = motionEvent.getY(i);
                            }
                            return true;
                        }
                    } else {
                        int findPointerIndex = motionEvent.findPointerIndex(this.H);
                        if (findPointerIndex < 0) {
                            e(true);
                            return true;
                        }
                        float f = 0.8f / nm.p;
                        by4 by4Var = this.f;
                        by4Var.d = sh4.z(motionEvent.getX(findPointerIndex), this.I, f, by4Var.d);
                        by4 by4Var2 = this.f;
                        by4Var2.i = sh4.z(motionEvent.getY(findPointerIndex), this.J, f, by4Var2.i);
                        this.I = motionEvent.getX(findPointerIndex);
                        this.J = motionEvent.getY(findPointerIndex);
                        return true;
                    }
                }
                e(true);
                return true;
            }
            ValueAnimator valueAnimator = this.M;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.M.cancel();
                this.M = null;
            }
            this.h0 = 0.0f;
            this.H = motionEvent.getPointerId(0);
            this.I = motionEvent.getX();
            this.J = motionEvent.getY();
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
        this.f0 = f;
        g();
        setEnabled(false);
        lc9 lc9Var = this.h;
        if (lc9Var != null) {
            lc9Var.getAnimatedDrawable().G(1);
        }
    }

    public void setConversionWobble(float f) {
        this.O = f;
        by4 by4Var = this.f;
        if (by4Var != null) {
            by4Var.g = f + this.Q;
            return;
        }
        lc9 lc9Var = this.h;
        if (lc9Var != null) {
            lc9Var.setRotation(f + this.Q);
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
        by4 by4Var = this.f;
        if (by4Var != null) {
            by4Var.j = f;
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
        this.P = f3 * (-720.0f);
        this.Q = ((float) Math.sin(f * 3.141592653589793d)) * 35.0f;
        k();
        by4 by4Var = this.f;
        if (by4Var != null) {
            by4Var.g = this.O + this.Q;
            return;
        }
        lc9 lc9Var = this.h;
        if (lc9Var != null) {
            lc9Var.setRotation(this.O + this.Q);
        }
    }

    public void setPaused(boolean z) {
        this.s = z;
        j();
    }

    public void setStarParticlesView(c5b c5bVar) {
        atf atfVar = this.d;
        if (atfVar != null) {
            atfVar.setStarParticlesView(c5bVar);
        }
        zsf zsfVar = this.e;
        if (zsfVar != null) {
            zsfVar.setStarParticlesView(c5bVar);
        }
    }
}
