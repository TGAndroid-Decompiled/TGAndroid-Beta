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
public final class qeb extends jpa {
    public float g0;
    public float h0;
    public float i0;
    public final float[] j0;
    final Path k0;
    public final RectF l0;
    public final RectF m0;
    public final RectF n0;
    public final RectF o0;
    public final RectF p0;
    public final SparseArray q0;
    public final e r0;
    public final cfb s0;

    public qeb(cfb cfbVar, Context context, e eVar) {
        super(context, null);
        this.s0 = cfbVar;
        this.r0 = eVar;
        this.j0 = new float[8];
        this.k0 = new Path();
        this.l0 = new RectF();
        this.m0 = new RectF();
        this.n0 = new RectF();
        this.o0 = new RectF();
        this.p0 = new RectF();
        this.q0 = new SparseArray();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qeb.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        cfb cfbVar = this.s0;
        if (keyCode != 24 && keyEvent.getKeyCode() != 25) {
            if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                cfbVar.p();
                return true;
            }
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        cfbVar.r(keyEvent);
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
        seb sebVar;
        int i2;
        q69 q69Var;
        cfb cfbVar = this.s0;
        float[] fArr = cfbVar.p0;
        m88 currentPeerView = cfbVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            w78 w78Var = currentPeerView.u0;
            if (w78Var.W.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!w78Var.W.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        if (cfbVar.p1 && currentPeerView != null && (q69Var = currentPeerView.b3) != null) {
            float f2 = 0.0f;
            for (View view = currentPeerView; view != null && (view.getParent() instanceof View); view = (View) view.getParent()) {
                f += view.getX();
                f2 += view.getY();
            }
            if (currentPeerView.b3.getReactionsWindow() != null && currentPeerView.b3.getReactionsWindow().c != null) {
                motionEvent.offsetLocation(-f, (-f2) - currentPeerView.b3.getReactionsWindow().c.getTranslationY());
                currentPeerView.b3.getReactionsWindow().c.dispatchTouchEvent(motionEvent);
                return true;
            }
            Rect rect = gl.Q;
            q69Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.W0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            q69Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            z = false;
        } else {
            cfbVar.k0 = false;
            gl.r(cfbVar.b1);
            float f3 = cfbVar.Y;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                cfbVar.H = ofFloat;
                ofFloat.addUpdateListener(new neb(this, (byte) 0));
                cfbVar.H.addListener(new oeb(this, (byte) 0));
                cfbVar.H.setDuration(250L);
                cfbVar.H.setInterpolator(t43.f);
                cfbVar.H.start();
            }
            if (cfbVar.W >= 0.3f) {
                cfbVar.o(true);
            }
            cfbVar.O(false);
            cfbVar.P(false);
            z = true;
        }
        if (motionEvent.getAction() == 0) {
            cfbVar.b0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.i0;
                pcb pcbVar = currentPeerView.m0;
                s78 s78Var = currentPeerView.M0;
                jh5 jh5Var = currentPeerView.p0;
                if (jh5Var != null && jh5Var.W && pcbVar != null) {
                    if (!jh5Var.D0.contains(motionEvent.getX() - (currentPeerView.p0.getX() + (s78Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.p0.getY() + (s78Var.getY() + currentPeerView.getY()))) && !currentPeerView.z0(pcbVar, motionEvent)) {
                        currentPeerView.p0.f(true);
                    }
                }
                jh5 jh5Var2 = currentPeerView.q0;
                if (jh5Var2 != null && jh5Var2.W && b6Var != null && !jh5Var2.D0.contains(motionEvent.getX() - (currentPeerView.q0.getX() + (s78Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.q0.getY() + (s78Var.getY() + currentPeerView.getY()))) && !currentPeerView.z0(b6Var, motionEvent)) {
                    currentPeerView.q0.f(true);
                }
            }
            cfbVar.o0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        if (!cfbVar.y && !cfbVar.H0 && !cfbVar.I0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = (cfbVar.f0 > 0.0f ? 1 : (cfbVar.f0 == 0.0f ? 0 : -1));
        SparseArray sparseArray = this.q0;
        if (i3 == 0 && !cfbVar.k0 && cfbVar.o0.G0 == 1 && motionEvent.getAction() == 2 && z2 && (((((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0)) != 0.0f && (((i2 = (sebVar = cfbVar.o0).J0) == 0 && sebVar.L0 == 0.0f && floatValue < 0.0f) || (i2 == sebVar.getAdapter().b() - 1 && sebVar.L0 == 0.0f && i > 0))) || cfbVar.Y != 0.0f)) {
            float f4 = cfbVar.Y;
            if (f4 == 0.0f) {
                cfbVar.Z = -floatValue;
            }
            if ((floatValue < 0.0f && cfbVar.Z > 0.0f) || (i > 0 && cfbVar.Z < 0.0f)) {
                floatValue *= 0.2f;
            }
            cfbVar.Y = f4 - floatValue;
            cfbVar.V();
            float f5 = cfbVar.Y;
            if ((f5 > 0.0f && cfbVar.Z < 0.0f) || (f5 < 0.0f && cfbVar.Z > 0.0f)) {
                cfbVar.Y = 0.0f;
            }
            z3 = true;
        } else {
            z3 = false;
        }
        if (currentPeerView != null && cfbVar.f0 == 0.0f && !cfbVar.k0 && !cfbVar.L0 && !cfbVar.I0 && cfbVar.o0.G0 != 1) {
            gl.q1(currentPeerView.M0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            m88 currentPeerView2 = cfbVar.o0.getCurrentPeerView();
            currentPeerView2.H2.b(motionEvent, currentPeerView2.M0, null, null, 0);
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
                if (cfbVar.f0 != 0.0f && !cfbVar.g1 && cfbVar.q0 < gl.M(20.0f)) {
                    if (cfbVar.x.f > 0.5f) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    cfbVar.k(z4);
                }
                m88 w = cfbVar.w();
                if (w != null) {
                    w.u0.w0 = false;
                }
            }
            if (z && !cfbVar.b0) {
                cfbVar.i();
            }
            if (!dispatchTouchEvent && (!cfb.x1 || !cfbVar.r0)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.s0.z0) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        cfb cfbVar = this.s0;
        if (cfbVar.b && !cfbVar.c) {
            e eVar = this.r0;
            gl.W2(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(2131296353, new peb(this));
        ep7.f(cfbVar.h).b(cfbVar, ep7.A5);
        ep7.f(cfbVar.h).b(cfbVar, ep7.y5);
        ep7.f(cfbVar.h).b(cfbVar, ep7.d1);
        ep7.f(cfbVar.h).b(cfbVar, ep7.c1);
        ep7.f(cfbVar.h).b(cfbVar, ep7.z5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
        cfb cfbVar = this.s0;
        ep7.f(cfbVar.h).n(cfbVar, ep7.A5);
        ep7.f(cfbVar.h).n(cfbVar, ep7.y5);
        ep7.f(cfbVar.h).n(cfbVar, ep7.d1);
        ep7.f(cfbVar.h).n(cfbVar, ep7.c1);
        ep7.f(cfbVar.h).n(cfbVar, ep7.z5);
    }

    @Override
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qeb.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        cfb cfbVar = this.s0;
        ((FrameLayout.LayoutParams) cfbVar.d1.getLayoutParams()).topMargin = gl.m - gl.M(2.0f);
        cfbVar.d1.getLayoutParams().height = gl.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a78 a78Var;
        int action = motionEvent.getAction();
        cfb cfbVar = this.s0;
        if (action == 1 || motionEvent.getAction() == 3) {
            cfbVar.k0 = false;
            cfbVar.O(false);
            if (cfbVar.W >= 1.0f) {
                cfbVar.o(true);
            } else if (!cfbVar.H0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(cfbVar.X, 0.0f);
                cfbVar.H = ofFloat;
                ofFloat.addUpdateListener(new neb(this, (byte) 1));
                cfbVar.H.addListener(new oeb(this, (byte) 1));
                cfbVar.H.setDuration(150L);
                cfbVar.H.setInterpolator(t43.f);
                cfbVar.H.start();
            }
            m88 w = cfbVar.w();
            if (w != null && (a78Var = w.v0) != null) {
                a78Var.setAllowTouches(true);
            }
        }
        if (!cfbVar.k0 && !cfbVar.y && cfbVar.a0 == 0.0f && ((cfbVar.f0 == 0.0f || (!cfbVar.g0 && !cfbVar.h0)) && !cfbVar.j1)) {
            return false;
        }
        cfbVar.j0.onTouchEvent(motionEvent);
        return true;
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.s0.g0 = false;
    }
}
