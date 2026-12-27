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
public final class svb extends b6b {
    public float a0;
    public float b0;
    public float c0;
    public final float[] d0;
    final Path e0;
    public final RectF f0;
    public final RectF g0;
    public final RectF h0;
    public final RectF i0;
    public final RectF j0;
    public final SparseArray k0;
    public final e l0;
    public final ewb m0;

    public svb(ewb ewbVar, Context context, e eVar) {
        super(context, null);
        this.m0 = ewbVar;
        this.l0 = eVar;
        this.d0 = new float[8];
        this.e0 = new Path();
        this.f0 = new RectF();
        this.g0 = new RectF();
        this.h0 = new RectF();
        this.i0 = new RectF();
        this.j0 = new RectF();
        this.k0 = new SparseArray();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.svb.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        ewb ewbVar = this.m0;
        if (keyCode != 24 && keyEvent.getKeyCode() != 25) {
            if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                ewbVar.p();
                return true;
            }
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        ewbVar.r(keyEvent);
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
        uvb uvbVar;
        int i2;
        vl9 vl9Var;
        ewb ewbVar = this.m0;
        float[] fArr = ewbVar.s0;
        fn8 currentPeerView = ewbVar.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            qm8 qm8Var = currentPeerView.o0;
            if (qm8Var.c0.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!qm8Var.c0.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        if (ewbVar.s1 && currentPeerView != null && (vl9Var = currentPeerView.V2) != null) {
            float f2 = 0.0f;
            for (View view = currentPeerView; view != null && (view.getParent() instanceof View); view = (View) view.getParent()) {
                f += view.getX();
                f2 += view.getY();
            }
            if (currentPeerView.V2.getReactionsWindow() != null && currentPeerView.V2.getReactionsWindow().c != null) {
                motionEvent.offsetLocation(-f, (-f2) - currentPeerView.V2.getReactionsWindow().c.getTranslationY());
                currentPeerView.V2.getReactionsWindow().c.dispatchTouchEvent(motionEvent);
                return true;
            }
            Rect rect = an.Q;
            vl9Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.Q0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            vl9Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            z = false;
        } else {
            ewbVar.n0 = false;
            an.r(ewbVar.e1);
            float f3 = ewbVar.b0;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                ewbVar.K = ofFloat;
                ofFloat.addUpdateListener(new pvb(this, (byte) 0));
                ewbVar.K.addListener(new qvb(this, (byte) 0));
                ewbVar.K.setDuration(250L);
                ewbVar.K.setInterpolator(d93.f);
                ewbVar.K.start();
            }
            if (ewbVar.Z >= 0.3f) {
                ewbVar.o(true);
            }
            ewbVar.O(false);
            ewbVar.P(false);
            z = true;
        }
        if (motionEvent.getAction() == 0) {
            ewbVar.e0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.c0;
                qtb qtbVar = currentPeerView.g0;
                mm8 mm8Var = currentPeerView.G0;
                ns5 ns5Var = currentPeerView.j0;
                if (ns5Var != null && ns5Var.c0 && qtbVar != null) {
                    if (!ns5Var.G0.contains(motionEvent.getX() - (currentPeerView.j0.getX() + (mm8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.j0.getY() + (mm8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(qtbVar, motionEvent)) {
                        currentPeerView.j0.f(true);
                    }
                }
                ns5 ns5Var2 = currentPeerView.k0;
                if (ns5Var2 != null && ns5Var2.c0 && b6Var != null && !ns5Var2.G0.contains(motionEvent.getX() - (currentPeerView.k0.getX() + (mm8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.k0.getY() + (mm8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(b6Var, motionEvent)) {
                    currentPeerView.k0.f(true);
                }
            }
            ewbVar.r0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        if (!ewbVar.y && !ewbVar.K0 && !ewbVar.L0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = (ewbVar.i0 > 0.0f ? 1 : (ewbVar.i0 == 0.0f ? 0 : -1));
        SparseArray sparseArray = this.k0;
        if (i3 == 0 && !ewbVar.n0 && ewbVar.r0.J0 == 1 && motionEvent.getAction() == 2 && z2 && (((((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0)) != 0.0f && (((i2 = (uvbVar = ewbVar.r0).M0) == 0 && uvbVar.O0 == 0.0f && floatValue < 0.0f) || (i2 == uvbVar.getAdapter().b() - 1 && uvbVar.O0 == 0.0f && i > 0))) || ewbVar.b0 != 0.0f)) {
            float f4 = ewbVar.b0;
            if (f4 == 0.0f) {
                ewbVar.c0 = -floatValue;
            }
            if ((floatValue < 0.0f && ewbVar.c0 > 0.0f) || (i > 0 && ewbVar.c0 < 0.0f)) {
                floatValue *= 0.2f;
            }
            ewbVar.b0 = f4 - floatValue;
            ewbVar.V();
            float f5 = ewbVar.b0;
            if ((f5 > 0.0f && ewbVar.c0 < 0.0f) || (f5 < 0.0f && ewbVar.c0 > 0.0f)) {
                ewbVar.b0 = 0.0f;
            }
            z3 = true;
        } else {
            z3 = false;
        }
        if (currentPeerView != null && ewbVar.i0 == 0.0f && !ewbVar.n0 && !ewbVar.O0 && !ewbVar.L0 && ewbVar.r0.J0 != 1) {
            an.t1(currentPeerView.G0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            fn8 currentPeerView2 = ewbVar.r0.getCurrentPeerView();
            currentPeerView2.B2.b(motionEvent, currentPeerView2.G0, null, null, 0);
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
                if (ewbVar.i0 != 0.0f && !ewbVar.j1 && ewbVar.t0 < an.M(20.0f)) {
                    if (ewbVar.x.f > 0.5f) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    ewbVar.k(z4);
                }
                fn8 x2 = ewbVar.x();
                if (x2 != null) {
                    x2.o0.z0 = false;
                }
            }
            if (z && !ewbVar.e0) {
                ewbVar.i();
            }
            if (!dispatchTouchEvent && (!ewb.A1 || !ewbVar.u0)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.m0.C0) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ewb ewbVar = this.m0;
        if (ewbVar.b && !ewbVar.c) {
            e eVar = this.l0;
            an.a3(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(2131296353, new rvb(this));
        e38.f(ewbVar.h).b(ewbVar, e38.G5);
        e38.f(ewbVar.h).b(ewbVar, e38.E5);
        e38.f(ewbVar.h).b(ewbVar, e38.f1);
        e38.f(ewbVar.h).b(ewbVar, e38.e1);
        e38.f(ewbVar.h).b(ewbVar, e38.F5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
        ewb ewbVar = this.m0;
        e38.f(ewbVar.h).n(ewbVar, e38.G5);
        e38.f(ewbVar.h).n(ewbVar, e38.E5);
        e38.f(ewbVar.h).n(ewbVar, e38.f1);
        e38.f(ewbVar.h).n(ewbVar, e38.e1);
        e38.f(ewbVar.h).n(ewbVar, e38.F5);
    }

    @Override
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.svb.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ewb ewbVar = this.m0;
        ((FrameLayout.LayoutParams) ewbVar.g1.getLayoutParams()).topMargin = an.m - an.M(2.0f);
        ewbVar.g1.getLayoutParams().height = an.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        tl8 tl8Var;
        int action = motionEvent.getAction();
        ewb ewbVar = this.m0;
        if (action == 1 || motionEvent.getAction() == 3) {
            ewbVar.n0 = false;
            ewbVar.O(false);
            if (ewbVar.Z >= 1.0f) {
                ewbVar.o(true);
            } else if (!ewbVar.K0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(ewbVar.a0, 0.0f);
                ewbVar.K = ofFloat;
                ofFloat.addUpdateListener(new pvb(this, (byte) 1));
                ewbVar.K.addListener(new qvb(this, (byte) 1));
                ewbVar.K.setDuration(150L);
                ewbVar.K.setInterpolator(d93.f);
                ewbVar.K.start();
            }
            fn8 x = ewbVar.x();
            if (x != null && (tl8Var = x.p0) != null) {
                tl8Var.setAllowTouches(true);
            }
        }
        if (!ewbVar.n0 && !ewbVar.y && ewbVar.d0 == 0.0f && ((ewbVar.i0 == 0.0f || (!ewbVar.j0 && !ewbVar.k0)) && !ewbVar.m1)) {
            return false;
        }
        ewbVar.m0.onTouchEvent(motionEvent);
        return true;
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.m0.j0 = false;
    }
}
