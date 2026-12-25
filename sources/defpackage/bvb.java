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
public final class bvb extends j5b {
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
    public final nvb m0;

    public bvb(nvb nvbVar, Context context, e eVar) {
        super(context, null);
        this.m0 = nvbVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bvb.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        nvb nvbVar = this.m0;
        if (keyCode != 24 && keyEvent.getKeyCode() != 25) {
            if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                nvbVar.p();
                return true;
            }
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        nvbVar.r(keyEvent);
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
        dvb dvbVar;
        int i2;
        bl9 bl9Var;
        nvb nvbVar = this.m0;
        float[] fArr = nvbVar.s0;
        jm8 currentPeerView = nvbVar.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            ul8 ul8Var = currentPeerView.o0;
            if (ul8Var.c0.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!ul8Var.c0.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        if (nvbVar.s1 && currentPeerView != null && (bl9Var = currentPeerView.V2) != null) {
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
            Rect rect = cn.Q;
            bl9Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.Q0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            bl9Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            z = false;
        } else {
            nvbVar.n0 = false;
            cn.r(nvbVar.e1);
            float f3 = nvbVar.b0;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                nvbVar.K = ofFloat;
                ofFloat.addUpdateListener(new yub(this, (byte) 0));
                nvbVar.K.addListener(new zub(this, (byte) 0));
                nvbVar.K.setDuration(250L);
                nvbVar.K.setInterpolator(k93.f);
                nvbVar.K.start();
            }
            if (nvbVar.Z >= 0.3f) {
                nvbVar.o(true);
            }
            nvbVar.O(false);
            nvbVar.P(false);
            z = true;
        }
        if (motionEvent.getAction() == 0) {
            nvbVar.e0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.c0;
                zsb zsbVar = currentPeerView.g0;
                ql8 ql8Var = currentPeerView.G0;
                ss5 ss5Var = currentPeerView.j0;
                if (ss5Var != null && ss5Var.c0 && zsbVar != null) {
                    if (!ss5Var.G0.contains(motionEvent.getX() - (currentPeerView.j0.getX() + (ql8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.j0.getY() + (ql8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(zsbVar, motionEvent)) {
                        currentPeerView.j0.f(true);
                    }
                }
                ss5 ss5Var2 = currentPeerView.k0;
                if (ss5Var2 != null && ss5Var2.c0 && b6Var != null && !ss5Var2.G0.contains(motionEvent.getX() - (currentPeerView.k0.getX() + (ql8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.k0.getY() + (ql8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(b6Var, motionEvent)) {
                    currentPeerView.k0.f(true);
                }
            }
            nvbVar.r0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        if (!nvbVar.y && !nvbVar.K0 && !nvbVar.L0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = (nvbVar.i0 > 0.0f ? 1 : (nvbVar.i0 == 0.0f ? 0 : -1));
        SparseArray sparseArray = this.k0;
        if (i3 == 0 && !nvbVar.n0 && nvbVar.r0.J0 == 1 && motionEvent.getAction() == 2 && z2 && (((((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0)) != 0.0f && (((i2 = (dvbVar = nvbVar.r0).M0) == 0 && dvbVar.O0 == 0.0f && floatValue < 0.0f) || (i2 == dvbVar.getAdapter().b() - 1 && dvbVar.O0 == 0.0f && i > 0))) || nvbVar.b0 != 0.0f)) {
            float f4 = nvbVar.b0;
            if (f4 == 0.0f) {
                nvbVar.c0 = -floatValue;
            }
            if ((floatValue < 0.0f && nvbVar.c0 > 0.0f) || (i > 0 && nvbVar.c0 < 0.0f)) {
                floatValue *= 0.2f;
            }
            nvbVar.b0 = f4 - floatValue;
            nvbVar.V();
            float f5 = nvbVar.b0;
            if ((f5 > 0.0f && nvbVar.c0 < 0.0f) || (f5 < 0.0f && nvbVar.c0 > 0.0f)) {
                nvbVar.b0 = 0.0f;
            }
            z3 = true;
        } else {
            z3 = false;
        }
        if (currentPeerView != null && nvbVar.i0 == 0.0f && !nvbVar.n0 && !nvbVar.O0 && !nvbVar.L0 && nvbVar.r0.J0 != 1) {
            cn.t1(currentPeerView.G0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            jm8 currentPeerView2 = nvbVar.r0.getCurrentPeerView();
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
                if (nvbVar.i0 != 0.0f && !nvbVar.j1 && nvbVar.t0 < cn.M(20.0f)) {
                    if (nvbVar.x.f > 0.5f) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    nvbVar.k(z4);
                }
                jm8 w = nvbVar.w();
                if (w != null) {
                    w.o0.z0 = false;
                }
            }
            if (z && !nvbVar.e0) {
                nvbVar.i();
            }
            if (!dispatchTouchEvent && (!nvb.A1 || !nvbVar.u0)) {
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
        nvb nvbVar = this.m0;
        if (nvbVar.b && !nvbVar.c) {
            e eVar = this.l0;
            cn.Z2(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(2131296353, new avb(this));
        v28.f(nvbVar.h).b(nvbVar, v28.G5);
        v28.f(nvbVar.h).b(nvbVar, v28.E5);
        v28.f(nvbVar.h).b(nvbVar, v28.f1);
        v28.f(nvbVar.h).b(nvbVar, v28.e1);
        v28.f(nvbVar.h).b(nvbVar, v28.F5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
        nvb nvbVar = this.m0;
        v28.f(nvbVar.h).n(nvbVar, v28.G5);
        v28.f(nvbVar.h).n(nvbVar, v28.E5);
        v28.f(nvbVar.h).n(nvbVar, v28.f1);
        v28.f(nvbVar.h).n(nvbVar, v28.e1);
        v28.f(nvbVar.h).n(nvbVar, v28.F5);
    }

    @Override
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bvb.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        nvb nvbVar = this.m0;
        ((FrameLayout.LayoutParams) nvbVar.g1.getLayoutParams()).topMargin = cn.m - cn.M(2.0f);
        nvbVar.g1.getLayoutParams().height = cn.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        yk8 yk8Var;
        int action = motionEvent.getAction();
        nvb nvbVar = this.m0;
        if (action == 1 || motionEvent.getAction() == 3) {
            nvbVar.n0 = false;
            nvbVar.O(false);
            if (nvbVar.Z >= 1.0f) {
                nvbVar.o(true);
            } else if (!nvbVar.K0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(nvbVar.a0, 0.0f);
                nvbVar.K = ofFloat;
                ofFloat.addUpdateListener(new yub(this, (byte) 1));
                nvbVar.K.addListener(new zub(this, (byte) 1));
                nvbVar.K.setDuration(150L);
                nvbVar.K.setInterpolator(k93.f);
                nvbVar.K.start();
            }
            jm8 w = nvbVar.w();
            if (w != null && (yk8Var = w.p0) != null) {
                yk8Var.setAllowTouches(true);
            }
        }
        if (!nvbVar.n0 && !nvbVar.y && nvbVar.d0 == 0.0f && ((nvbVar.i0 == 0.0f || (!nvbVar.j0 && !nvbVar.k0)) && !nvbVar.m1)) {
            return false;
        }
        nvbVar.m0.onTouchEvent(motionEvent);
        return true;
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.m0.j0 = false;
    }
}
