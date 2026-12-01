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
public final class bhb extends vra {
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
    public final nhb y0;

    public bhb(nhb nhbVar, Context context, e eVar) {
        super(context, null);
        this.y0 = nhbVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bhb.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        nhb nhbVar = this.y0;
        if (keyCode != 24 && keyEvent.getKeyCode() != 25) {
            if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                nhbVar.p();
                return true;
            }
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        nhbVar.r(keyEvent);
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
        dhb dhbVar;
        int i2;
        y89 y89Var;
        nhb nhbVar = this.y0;
        float[] fArr = nhbVar.p0;
        xa8 currentPeerView = nhbVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            ga8 ga8Var = currentPeerView.A0;
            if (ga8Var.W.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!ga8Var.W.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        if (nhbVar.p1 && currentPeerView != null && (y89Var = currentPeerView.h3) != null) {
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
            y89Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.W0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            y89Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            z = false;
        } else {
            nhbVar.k0 = false;
            gl.r(nhbVar.b1);
            float f3 = nhbVar.Y;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                nhbVar.H = ofFloat;
                ofFloat.addUpdateListener(new ygb(this, (byte) 0));
                nhbVar.H.addListener(new zgb(this, (byte) 0));
                nhbVar.H.setDuration(250L);
                nhbVar.H.setInterpolator(q53.f);
                nhbVar.H.start();
            }
            if (nhbVar.W >= 0.3f) {
                nhbVar.o(true);
            }
            nhbVar.O(false);
            nhbVar.P(false);
            z = true;
        }
        if (motionEvent.getAction() == 0) {
            nhbVar.b0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.o0;
                zeb zebVar = currentPeerView.s0;
                ca8 ca8Var = currentPeerView.S0;
                lj5 lj5Var = currentPeerView.v0;
                if (lj5Var != null && lj5Var.W && zebVar != null) {
                    if (!lj5Var.D0.contains(motionEvent.getX() - (currentPeerView.v0.getX() + (ca8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.v0.getY() + (ca8Var.getY() + currentPeerView.getY()))) && !currentPeerView.z0(zebVar, motionEvent)) {
                        currentPeerView.v0.f(true);
                    }
                }
                lj5 lj5Var2 = currentPeerView.w0;
                if (lj5Var2 != null && lj5Var2.W && b6Var != null && !lj5Var2.D0.contains(motionEvent.getX() - (currentPeerView.w0.getX() + (ca8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.w0.getY() + (ca8Var.getY() + currentPeerView.getY()))) && !currentPeerView.z0(b6Var, motionEvent)) {
                    currentPeerView.w0.f(true);
                }
            }
            nhbVar.o0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        if (!nhbVar.y && !nhbVar.H0 && !nhbVar.I0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = (nhbVar.f0 > 0.0f ? 1 : (nhbVar.f0 == 0.0f ? 0 : -1));
        SparseArray sparseArray = this.w0;
        if (i3 == 0 && !nhbVar.k0 && nhbVar.o0.G0 == 1 && motionEvent.getAction() == 2 && z2 && (((((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0)) != 0.0f && (((i2 = (dhbVar = nhbVar.o0).J0) == 0 && dhbVar.L0 == 0.0f && floatValue < 0.0f) || (i2 == dhbVar.getAdapter().b() - 1 && dhbVar.L0 == 0.0f && i > 0))) || nhbVar.Y != 0.0f)) {
            float f4 = nhbVar.Y;
            if (f4 == 0.0f) {
                nhbVar.Z = -floatValue;
            }
            if ((floatValue < 0.0f && nhbVar.Z > 0.0f) || (i > 0 && nhbVar.Z < 0.0f)) {
                floatValue *= 0.2f;
            }
            nhbVar.Y = f4 - floatValue;
            nhbVar.V();
            float f5 = nhbVar.Y;
            if ((f5 > 0.0f && nhbVar.Z < 0.0f) || (f5 < 0.0f && nhbVar.Z > 0.0f)) {
                nhbVar.Y = 0.0f;
            }
            z3 = true;
        } else {
            z3 = false;
        }
        if (currentPeerView != null && nhbVar.f0 == 0.0f && !nhbVar.k0 && !nhbVar.L0 && !nhbVar.I0 && nhbVar.o0.G0 != 1) {
            gl.q1(currentPeerView.S0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            xa8 currentPeerView2 = nhbVar.o0.getCurrentPeerView();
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
                if (nhbVar.f0 != 0.0f && !nhbVar.g1 && nhbVar.q0 < gl.M(20.0f)) {
                    if (nhbVar.x.f > 0.5f) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    nhbVar.k(z4);
                }
                xa8 w = nhbVar.w();
                if (w != null) {
                    w.A0.w0 = false;
                }
            }
            if (z && !nhbVar.b0) {
                nhbVar.h();
            }
            if (!dispatchTouchEvent && (!nhb.x1 || !nhbVar.r0)) {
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
        nhb nhbVar = this.y0;
        if (nhbVar.b && !nhbVar.c) {
            e eVar = this.x0;
            gl.W2(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(2131296353, new ahb(this));
        nr7.f(nhbVar.h).b(nhbVar, nr7.A5);
        nr7.f(nhbVar.h).b(nhbVar, nr7.y5);
        nr7.f(nhbVar.h).b(nhbVar, nr7.d1);
        nr7.f(nhbVar.h).b(nhbVar, nr7.c1);
        nr7.f(nhbVar.h).b(nhbVar, nr7.z5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
        nhb nhbVar = this.y0;
        nr7.f(nhbVar.h).n(nhbVar, nr7.A5);
        nr7.f(nhbVar.h).n(nhbVar, nr7.y5);
        nr7.f(nhbVar.h).n(nhbVar, nr7.d1);
        nr7.f(nhbVar.h).n(nhbVar, nr7.c1);
        nr7.f(nhbVar.h).n(nhbVar, nr7.z5);
    }

    @Override
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bhb.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        nhb nhbVar = this.y0;
        ((FrameLayout.LayoutParams) nhbVar.d1.getLayoutParams()).topMargin = gl.m - gl.M(2.0f);
        nhbVar.d1.getLayoutParams().height = gl.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        k98 k98Var;
        int action = motionEvent.getAction();
        nhb nhbVar = this.y0;
        if (action == 1 || motionEvent.getAction() == 3) {
            nhbVar.k0 = false;
            nhbVar.O(false);
            if (nhbVar.W >= 1.0f) {
                nhbVar.o(true);
            } else if (!nhbVar.H0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(nhbVar.X, 0.0f);
                nhbVar.H = ofFloat;
                ofFloat.addUpdateListener(new ygb(this, (byte) 1));
                nhbVar.H.addListener(new zgb(this, (byte) 1));
                nhbVar.H.setDuration(150L);
                nhbVar.H.setInterpolator(q53.f);
                nhbVar.H.start();
            }
            xa8 w = nhbVar.w();
            if (w != null && (k98Var = w.B0) != null) {
                k98Var.setAllowTouches(true);
            }
        }
        if (!nhbVar.k0 && !nhbVar.y && nhbVar.a0 == 0.0f && ((nhbVar.f0 == 0.0f || (!nhbVar.g0 && !nhbVar.h0)) && !nhbVar.j1)) {
            return false;
        }
        nhbVar.j0.onTouchEvent(motionEvent);
        return true;
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.y0.g0 = false;
    }
}
