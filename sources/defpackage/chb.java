package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class chb extends wra {
    public float m0;
    public float n0;
    public float o0;
    public final float[] p0;
    final Path q0;
    public final RectF r0;
    public final RectF s0;
    public final RectF t0;
    public final RectF u0;
    public final RectF v0;
    public final SparseArray w0;
    public final e x0;
    public final ohb y0;

    public chb(ohb ohbVar, Context context, e eVar) {
        super(context, null);
        this.y0 = ohbVar;
        this.x0 = eVar;
        this.p0 = new float[8];
        this.q0 = new Path();
        this.r0 = new RectF();
        this.s0 = new RectF();
        this.t0 = new RectF();
        this.u0 = new RectF();
        this.v0 = new RectF();
        this.w0 = new SparseArray();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.chb.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        ohb ohbVar = this.y0;
        if (keyCode != 24 && keyEvent.getKeyCode() != 25) {
            if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                ohbVar.p();
                return true;
            }
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        ohbVar.r(keyEvent);
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        float floatValue;
        int i;
        ehb ehbVar;
        int i2;
        a99 a99Var;
        ohb ohbVar = this.y0;
        float[] fArr = ohbVar.p0;
        ya8 currentPeerView = ohbVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            ha8 ha8Var = currentPeerView.A0;
            if (ha8Var.W.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!ha8Var.W.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        if (ohbVar.p1 && currentPeerView != null && (a99Var = currentPeerView.h3) != null) {
            float f2 = 0.0f;
            for (View view = currentPeerView; view != null && (view.getParent() instanceof View); view = (View) view.getParent()) {
                f += view.getX();
                f2 += view.getY();
            }
            if (currentPeerView.h3.getReactionsWindow() != null && currentPeerView.h3.getReactionsWindow().c != null) {
                motionEvent.offsetLocation(-f, (-f2) - currentPeerView.h3.getReactionsWindow().c.getTranslationY());
                currentPeerView.h3.getReactionsWindow().c.dispatchTouchEvent(motionEvent);
                return true;
            }
            Rect rect = gl.Q;
            a99Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.W0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            a99Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            z = false;
        } else {
            ohbVar.k0 = false;
            gl.r(ohbVar.b1);
            float f3 = ohbVar.Y;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                ohbVar.H = ofFloat;
                ofFloat.addUpdateListener(new zgb(this, (byte) 0));
                ohbVar.H.addListener(new ahb(this, (byte) 0));
                ohbVar.H.setDuration(250L);
                ohbVar.H.setInterpolator(q53.f);
                ohbVar.H.start();
            }
            if (ohbVar.W >= 0.3f) {
                ohbVar.o(true);
            }
            ohbVar.O(false);
            ohbVar.P(false);
            z = true;
        }
        if (motionEvent.getAction() == 0) {
            ohbVar.b0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.o0;
                afb afbVar = currentPeerView.s0;
                da8 da8Var = currentPeerView.S0;
                kj5 kj5Var = currentPeerView.v0;
                if (kj5Var != null && kj5Var.W && afbVar != null) {
                    if (!kj5Var.D0.contains(motionEvent.getX() - (currentPeerView.v0.getX() + (da8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.v0.getY() + (da8Var.getY() + currentPeerView.getY()))) && !currentPeerView.z0(afbVar, motionEvent)) {
                        currentPeerView.v0.f(true);
                    }
                }
                kj5 kj5Var2 = currentPeerView.w0;
                if (kj5Var2 != null && kj5Var2.W && b6Var != null && !kj5Var2.D0.contains(motionEvent.getX() - (currentPeerView.w0.getX() + (da8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.w0.getY() + (da8Var.getY() + currentPeerView.getY()))) && !currentPeerView.z0(b6Var, motionEvent)) {
                    currentPeerView.w0.f(true);
                }
            }
            ohbVar.o0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        if (!ohbVar.y && !ohbVar.H0 && !ohbVar.I0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = (ohbVar.f0 > 0.0f ? 1 : (ohbVar.f0 == 0.0f ? 0 : -1));
        SparseArray sparseArray = this.w0;
        if (i3 == 0 && !ohbVar.k0 && ohbVar.o0.G0 == 1 && motionEvent.getAction() == 2 && z2 && (((((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0)) != 0.0f && (((i2 = (ehbVar = ohbVar.o0).J0) == 0 && ehbVar.L0 == 0.0f && floatValue < 0.0f) || (i2 == ehbVar.getAdapter().b() - 1 && ehbVar.L0 == 0.0f && i > 0))) || ohbVar.Y != 0.0f)) {
            float f4 = ohbVar.Y;
            if (f4 == 0.0f) {
                ohbVar.Z = -floatValue;
            }
            if ((floatValue < 0.0f && ohbVar.Z > 0.0f) || (i > 0 && ohbVar.Z < 0.0f)) {
                floatValue *= 0.2f;
            }
            ohbVar.Y = f4 - floatValue;
            ohbVar.V();
            float f5 = ohbVar.Y;
            if ((f5 > 0.0f && ohbVar.Z < 0.0f) || (f5 < 0.0f && ohbVar.Z > 0.0f)) {
                ohbVar.Y = 0.0f;
            }
            z3 = true;
        } else {
            z3 = false;
        }
        if (currentPeerView != null && ohbVar.f0 == 0.0f && !ohbVar.k0 && !ohbVar.L0 && !ohbVar.I0 && ohbVar.o0.G0 != 1) {
            gl.q1(currentPeerView.S0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            ya8 currentPeerView2 = ohbVar.o0.getCurrentPeerView();
            currentPeerView2.N2.b(motionEvent, currentPeerView2.S0, null, null, 0);
            motionEvent.offsetLocation(fArr[0], fArr[1]);
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            for (int i4 = 0; i4 < motionEvent.getPointerCount(); i4++) {
                sparseArray.put(motionEvent.getPointerId(i4), Float.valueOf(motionEvent.getX(i4)));
            }
        } else {
            sparseArray.clear();
        }
        if (!z3) {
            boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (ohbVar.f0 != 0.0f && !ohbVar.g1 && ohbVar.q0 < gl.M(20.0f)) {
                    if (ohbVar.x.f > 0.5f) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    ohbVar.k(z4);
                }
                ya8 w = ohbVar.w();
                if (w != null) {
                    w.A0.w0 = false;
                }
            }
            if (z && !ohbVar.b0) {
                ohbVar.h();
            }
            if (!dispatchTouchEvent && (!ohb.x1 || !ohbVar.r0)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.y0.z0) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ohb ohbVar = this.y0;
        if (ohbVar.b && !ohbVar.c) {
            e eVar = this.x0;
            gl.W2(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(2131296353, new bhb(this));
        or7.f(ohbVar.h).b(ohbVar, or7.A5);
        or7.f(ohbVar.h).b(ohbVar, or7.y5);
        or7.f(ohbVar.h).b(ohbVar, or7.d1);
        or7.f(ohbVar.h).b(ohbVar, or7.c1);
        or7.f(ohbVar.h).b(ohbVar, or7.z5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
        ohb ohbVar = this.y0;
        or7.f(ohbVar.h).n(ohbVar, or7.A5);
        or7.f(ohbVar.h).n(ohbVar, or7.y5);
        or7.f(ohbVar.h).n(ohbVar, or7.d1);
        or7.f(ohbVar.h).n(ohbVar, or7.c1);
        or7.f(ohbVar.h).n(ohbVar, or7.z5);
    }

    @Override
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.chb.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ohb ohbVar = this.y0;
        ((FrameLayout.LayoutParams) ohbVar.d1.getLayoutParams()).topMargin = gl.m - gl.M(2.0f);
        ohbVar.d1.getLayoutParams().height = gl.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        l98 l98Var;
        int action = motionEvent.getAction();
        ohb ohbVar = this.y0;
        if (action == 1 || motionEvent.getAction() == 3) {
            ohbVar.k0 = false;
            ohbVar.O(false);
            if (ohbVar.W >= 1.0f) {
                ohbVar.o(true);
            } else if (!ohbVar.H0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(ohbVar.X, 0.0f);
                ohbVar.H = ofFloat;
                ofFloat.addUpdateListener(new zgb(this, (byte) 1));
                ohbVar.H.addListener(new ahb(this, (byte) 1));
                ohbVar.H.setDuration(150L);
                ohbVar.H.setInterpolator(q53.f);
                ohbVar.H.start();
            }
            ya8 w = ohbVar.w();
            if (w != null && (l98Var = w.B0) != null) {
                l98Var.setAllowTouches(true);
            }
        }
        if (!ohbVar.k0 && !ohbVar.y && ohbVar.a0 == 0.0f && ((ohbVar.f0 == 0.0f || (!ohbVar.g0 && !ohbVar.h0)) && !ohbVar.j1)) {
            return false;
        }
        ohbVar.j0.onTouchEvent(motionEvent);
        return true;
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.y0.g0 = false;
    }
}
