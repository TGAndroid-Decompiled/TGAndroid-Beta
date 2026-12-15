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
public final class emb extends nwa {
    public float U;
    public float V;
    public float W;
    public final float[] a0;
    final Path b0;
    public final RectF c0;
    public final RectF d0;
    public final RectF e0;
    public final RectF f0;
    public final RectF g0;
    public final SparseArray h0;
    public final e i0;
    public final qmb j0;

    public emb(qmb qmbVar, Context context, e eVar) {
        super(context, null);
        this.j0 = qmbVar;
        this.i0 = eVar;
        this.a0 = new float[8];
        this.b0 = new Path();
        this.c0 = new RectF();
        this.d0 = new RectF();
        this.e0 = new RectF();
        this.f0 = new RectF();
        this.g0 = new RectF();
        this.h0 = new SparseArray();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.emb.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        qmb qmbVar = this.j0;
        if (keyCode != 24 && keyEvent.getKeyCode() != 25) {
            if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                qmbVar.p();
                return true;
            }
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        qmbVar.r(keyEvent);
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
        gmb gmbVar;
        int i2;
        kd9 kd9Var;
        qmb qmbVar = this.j0;
        float[] fArr = qmbVar.p0;
        ff8 currentPeerView = qmbVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            pe8 pe8Var = currentPeerView.l0;
            if (pe8Var.W.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!pe8Var.W.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        if (qmbVar.p1 && currentPeerView != null && (kd9Var = currentPeerView.S2) != null) {
            float f2 = 0.0f;
            for (View view = currentPeerView; view != null && (view.getParent() instanceof View); view = (View) view.getParent()) {
                f += view.getX();
                f2 += view.getY();
            }
            if (currentPeerView.S2.getReactionsWindow() != null && currentPeerView.S2.getReactionsWindow().c != null) {
                motionEvent.offsetLocation(-f, (-f2) - currentPeerView.S2.getReactionsWindow().c.getTranslationY());
                currentPeerView.S2.getReactionsWindow().c.dispatchTouchEvent(motionEvent);
                return true;
            }
            Rect rect = bm.Q;
            kd9Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.Q0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            kd9Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            z = false;
        } else {
            qmbVar.k0 = false;
            bm.r(qmbVar.b1);
            float f3 = qmbVar.Y;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                qmbVar.H = ofFloat;
                ofFloat.addUpdateListener(new bmb(this, (byte) 0));
                qmbVar.H.addListener(new cmb(this, (byte) 0));
                qmbVar.H.setDuration(250L);
                qmbVar.H.setInterpolator(f73.f);
                qmbVar.H.start();
            }
            if (qmbVar.W >= 0.3f) {
                qmbVar.o(true);
            }
            qmbVar.O(false);
            qmbVar.P(false);
            z = true;
        }
        if (motionEvent.getAction() == 0) {
            qmbVar.b0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.W;
                ckb ckbVar = currentPeerView.d0;
                le8 le8Var = currentPeerView.D0;
                vm5 vm5Var = currentPeerView.g0;
                if (vm5Var != null && vm5Var.W && ckbVar != null) {
                    if (!vm5Var.D0.contains(motionEvent.getX() - (currentPeerView.g0.getX() + (le8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.g0.getY() + (le8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(ckbVar, motionEvent)) {
                        currentPeerView.g0.f(true);
                    }
                }
                vm5 vm5Var2 = currentPeerView.h0;
                if (vm5Var2 != null && vm5Var2.W && b6Var != null && !vm5Var2.D0.contains(motionEvent.getX() - (currentPeerView.h0.getX() + (le8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.h0.getY() + (le8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(b6Var, motionEvent)) {
                    currentPeerView.h0.f(true);
                }
            }
            qmbVar.o0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        if (!qmbVar.y && !qmbVar.H0 && !qmbVar.I0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = (qmbVar.f0 > 0.0f ? 1 : (qmbVar.f0 == 0.0f ? 0 : -1));
        SparseArray sparseArray = this.h0;
        if (i3 == 0 && !qmbVar.k0 && qmbVar.o0.G0 == 1 && motionEvent.getAction() == 2 && z2 && (((((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0)) != 0.0f && (((i2 = (gmbVar = qmbVar.o0).J0) == 0 && gmbVar.L0 == 0.0f && floatValue < 0.0f) || (i2 == gmbVar.getAdapter().b() - 1 && gmbVar.L0 == 0.0f && i > 0))) || qmbVar.Y != 0.0f)) {
            float f4 = qmbVar.Y;
            if (f4 == 0.0f) {
                qmbVar.Z = -floatValue;
            }
            if ((floatValue < 0.0f && qmbVar.Z > 0.0f) || (i > 0 && qmbVar.Z < 0.0f)) {
                floatValue *= 0.2f;
            }
            qmbVar.Y = f4 - floatValue;
            qmbVar.V();
            float f5 = qmbVar.Y;
            if ((f5 > 0.0f && qmbVar.Z < 0.0f) || (f5 < 0.0f && qmbVar.Z > 0.0f)) {
                qmbVar.Y = 0.0f;
            }
            z3 = true;
        } else {
            z3 = false;
        }
        if (currentPeerView != null && qmbVar.f0 == 0.0f && !qmbVar.k0 && !qmbVar.L0 && !qmbVar.I0 && qmbVar.o0.G0 != 1) {
            bm.s1(currentPeerView.D0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            ff8 currentPeerView2 = qmbVar.o0.getCurrentPeerView();
            currentPeerView2.y2.b(motionEvent, currentPeerView2.D0, null, null, 0);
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
                if (qmbVar.f0 != 0.0f && !qmbVar.g1 && qmbVar.q0 < bm.M(20.0f)) {
                    if (qmbVar.x.f > 0.5f) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    qmbVar.k(z4);
                }
                ff8 w = qmbVar.w();
                if (w != null) {
                    w.l0.w0 = false;
                }
            }
            if (z && !qmbVar.b0) {
                qmbVar.i();
            }
            if (!dispatchTouchEvent && (!qmb.x1 || !qmbVar.r0)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.j0.z0) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        qmb qmbVar = this.j0;
        if (qmbVar.b && !qmbVar.c) {
            e eVar = this.i0;
            bm.Y2(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(2131296353, new dmb(this));
        sv7.f(qmbVar.h).b(qmbVar, sv7.C5);
        sv7.f(qmbVar.h).b(qmbVar, sv7.A5);
        sv7.f(qmbVar.h).b(qmbVar, sv7.f1);
        sv7.f(qmbVar.h).b(qmbVar, sv7.e1);
        sv7.f(qmbVar.h).b(qmbVar, sv7.B5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
        qmb qmbVar = this.j0;
        sv7.f(qmbVar.h).n(qmbVar, sv7.C5);
        sv7.f(qmbVar.h).n(qmbVar, sv7.A5);
        sv7.f(qmbVar.h).n(qmbVar, sv7.f1);
        sv7.f(qmbVar.h).n(qmbVar, sv7.e1);
        sv7.f(qmbVar.h).n(qmbVar, sv7.B5);
    }

    @Override
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.emb.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        qmb qmbVar = this.j0;
        ((FrameLayout.LayoutParams) qmbVar.d1.getLayoutParams()).topMargin = bm.m - bm.M(2.0f);
        qmbVar.d1.getLayoutParams().height = bm.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        td8 td8Var;
        int action = motionEvent.getAction();
        qmb qmbVar = this.j0;
        if (action == 1 || motionEvent.getAction() == 3) {
            qmbVar.k0 = false;
            qmbVar.O(false);
            if (qmbVar.W >= 1.0f) {
                qmbVar.o(true);
            } else if (!qmbVar.H0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(qmbVar.X, 0.0f);
                qmbVar.H = ofFloat;
                ofFloat.addUpdateListener(new bmb(this, (byte) 1));
                qmbVar.H.addListener(new cmb(this, (byte) 1));
                qmbVar.H.setDuration(150L);
                qmbVar.H.setInterpolator(f73.f);
                qmbVar.H.start();
            }
            ff8 w = qmbVar.w();
            if (w != null && (td8Var = w.m0) != null) {
                td8Var.setAllowTouches(true);
            }
        }
        if (!qmbVar.k0 && !qmbVar.y && qmbVar.a0 == 0.0f && ((qmbVar.f0 == 0.0f || (!qmbVar.g0 && !qmbVar.h0)) && !qmbVar.j1)) {
            return false;
        }
        qmbVar.j0.onTouchEvent(motionEvent);
        return true;
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.j0.g0 = false;
    }
}
