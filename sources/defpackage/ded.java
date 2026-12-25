package defpackage;

import android.animation.ValueAnimator;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class ded extends FrameLayout {
    public int H;
    public float I;
    public float J;
    public float K;
    public float L;
    public ValueAnimator M;
    public h8b N;
    public float O;
    public float P;
    public float Q;
    public float R;
    public h8b S;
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
    public ced d;
    public boolean d0;
    public bed e;
    public final zdd e0;
    public e25 f;
    public float f0;
    public Runnable g0;
    public yi9 h;
    public float h0;
    public double i0;
    public long j0;
    public float k0;
    public float l0;
    public float m0;
    public boolean n;
    public final zdd n0;
    public int o0;
    public final aed p0;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public ded(int r4, android.content.Context r5, boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ded.<init>(int, android.content.Context, boolean):void");
    }

    private void setIdleAnimationEnabled(boolean z) {
        ced cedVar = this.d;
        if (cedVar != null) {
            cedVar.setIdleAnimationEnabled(z);
        }
        bed bedVar = this.e;
        if (bedVar != null) {
            bedVar.setIdleAnimationEnabled(z);
        }
    }

    private void setRenderScale(float f) {
        ced cedVar = this.d;
        if (cedVar != null) {
            cedVar.setRenderScale(f);
        }
        if (this.e != null) {
            this.f.h = f / 3.5f;
        }
    }

    private void setRendererPaused(boolean z) {
        ced cedVar = this.d;
        if (cedVar != null) {
            cedVar.setPaused(z);
        }
        bed bedVar = this.e;
        if (bedVar != null) {
            bedVar.setPaused(z);
        }
    }

    public final void a(float f) {
        if (f > 1.0f && this.f != null) {
            setRenderScale(3.5f);
        }
        if (this.N == null) {
            h8b h8bVar = new h8b(new rt4(this.c.getScaleX()));
            this.N = h8bVar;
            i8b i8bVar = new i8b(f);
            i8bVar.a(0.55f);
            i8bVar.b(280.0f);
            h8bVar.m = i8bVar;
            this.N.f(0.001f);
            this.N.b(new ydd(this, (byte) 0));
            this.N.a(new cz0(this, (byte) 14));
        }
        this.N.c(f);
    }

    public final void b() {
        e25 e25Var = this.f;
        if (e25Var == null) {
            return;
        }
        float f = this.K;
        float f2 = this.k0;
        float f3 = this.m0;
        e25Var.d = pl4.z(1.0f, f3, f2, f);
        e25Var.i = pl4.z(1.0f, f3, this.l0, this.L);
    }

    public final void c(ded dedVar) {
        e25 e25Var;
        if (dedVar != null && (e25Var = dedVar.f) != null && this.f != null) {
            this.K = e25Var.d;
            this.L = e25Var.i;
            b();
        }
    }

    public final void d() {
        ?? imageView = new ImageView(getContext());
        this.h = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        yi9 yi9Var = this.h;
        short s = this.b;
        yi9Var.f(2131624371, s, s, null);
        this.h.getAnimatedDrawable().G(0);
        this.c = this.h;
        setOnClickListener(new wmc(this, (byte) 5));
        setClickable(!this.y);
    }

    public final void e(boolean z) {
        ValueAnimator valueAnimator;
        if (this.H != -1) {
            this.H = -1;
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            e25 e25Var = this.f;
            if (e25Var != null) {
                if (z) {
                    this.k0 = (float) Math.IEEEremainder(e25Var.d - this.K, 360.0d);
                    this.l0 = (float) Math.IEEEremainder(this.f.i - this.L, 360.0d);
                    this.m0 = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.M = ofFloat;
                    ofFloat.setDuration(350L);
                    this.M.setInterpolator(k93.h);
                    this.M.addUpdateListener(new grb(this, (byte) 29));
                    this.M.addListener(new e8d(this, (byte) 9));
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
            h8b h8bVar = this.N;
            if (h8bVar != null) {
                h8bVar.d();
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
            ced cedVar = this.d;
            if (cedVar != null) {
                cedVar.N = 3.5f;
                cedVar.a.h = cedVar.M / 3.5f;
                cedVar.f();
            }
            setIdleAnimationEnabled(false);
            e25 e25Var = this.f;
            this.K = e25Var.d;
            this.L = e25Var.i;
            if (this.r) {
                Choreographer choreographer = Choreographer.getInstance();
                zdd zddVar = this.n0;
                choreographer.removeFrameCallback(zddVar);
                this.j0 = 0L;
                Choreographer.getInstance().postFrameCallback(zddVar);
            }
        }
    }

    public float getConversionWobble() {
        return this.O;
    }

    public float getFlightPitch() {
        e25 e25Var = this.f;
        if (e25Var == null) {
            return 0.0f;
        }
        return (float) Math.toRadians(e25Var.i + e25Var.j);
    }

    public float getFlightYaw() {
        e25 e25Var = this.f;
        if (e25Var == null) {
            return 0.0f;
        }
        return (float) Math.toRadians(e25Var.d + e25Var.f);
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
            ced cedVar = this.d;
            if (cedVar != null) {
                cedVar.setPaused(true);
                cedVar.onPause();
            }
            bed bedVar = this.e;
            if (bedVar != null) {
                bedVar.o();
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
                    zdd zddVar = this.n0;
                    if (z) {
                        Choreographer.getInstance().removeFrameCallback(zddVar);
                        this.j0 = 0L;
                        Choreographer.getInstance().postFrameCallback(zddVar);
                    } else {
                        Choreographer.getInstance().removeFrameCallback(zddVar);
                        this.j0 = 0L;
                        this.h0 = 0.0f;
                    }
                } else if (z) {
                    e25 e25Var = this.f;
                    e25Var.d = 0.0f;
                    e25Var.i = 0.0f;
                    m(new twc(this, i, (byte) 5));
                }
                setRendererPaused(!z);
                return;
            }
            yi9 yi9Var = this.h;
            if (yi9Var != null) {
                if (z) {
                    if (!this.w || this.x) {
                        yi9Var.d();
                    }
                    this.w = true;
                    return;
                }
                this.x = yi9Var.b();
                this.h.i();
            }
        }
    }

    public final void k() {
        e25 e25Var = this.f;
        if (e25Var != null) {
            e25Var.f = this.a0 + this.P;
            return;
        }
        yi9 yi9Var = this.h;
        if (yi9Var != null) {
            yi9Var.setRotationY(this.a0 + this.P);
        }
    }

    public final void l(Runnable runnable) {
        this.g0 = runnable;
        if (this.f != null) {
            m(new aed(this, (byte) 1));
        } else if (runnable != null) {
            post(new aed(this, (byte) 1));
        }
    }

    public final void m(Runnable runnable) {
        ced cedVar = this.d;
        if (cedVar != null) {
            cedVar.w = runnable;
            if (cedVar.s && runnable != null) {
                cedVar.w = null;
                runnable.run();
            }
        }
        bed bedVar = this.e;
        if (bedVar != null) {
            bedVar.e0 = runnable;
            if (bedVar.d0 && runnable != null) {
                bedVar.e0 = null;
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
        h8b h8bVar = this.S;
        if (h8bVar != null) {
            h8bVar.d();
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
                        float f = 0.8f / cn.p;
                        e25 e25Var = this.f;
                        e25Var.d = pl4.z(motionEvent.getX(findPointerIndex), this.I, f, e25Var.d);
                        e25 e25Var2 = this.f;
                        e25Var2.i = pl4.z(motionEvent.getY(findPointerIndex), this.J, f, e25Var2.i);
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
        yi9 yi9Var = this.h;
        if (yi9Var != null) {
            yi9Var.getAnimatedDrawable().G(1);
        }
    }

    public void setConversionWobble(float f) {
        this.O = f;
        e25 e25Var = this.f;
        if (e25Var != null) {
            e25Var.g = f + this.Q;
            return;
        }
        yi9 yi9Var = this.h;
        if (yi9Var != null) {
            yi9Var.setRotation(f + this.Q);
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
        e25 e25Var = this.f;
        if (e25Var != null) {
            e25Var.j = f;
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
        e25 e25Var = this.f;
        if (e25Var != null) {
            e25Var.g = this.O + this.Q;
            return;
        }
        yi9 yi9Var = this.h;
        if (yi9Var != null) {
            yi9Var.setRotation(this.O + this.Q);
        }
    }

    public void setPaused(boolean z) {
        this.s = z;
        j();
    }

    public void setStarParticlesView(udb udbVar) {
        ced cedVar = this.d;
        if (cedVar != null) {
            cedVar.setStarParticlesView(udbVar);
        }
        bed bedVar = this.e;
        if (bedVar != null) {
            bedVar.setStarParticlesView(udbVar);
        }
    }
}
