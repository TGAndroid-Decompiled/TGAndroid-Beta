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
public final class eob extends oya {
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
    public final qob j0;

    public eob(qob qobVar, Context context, e eVar) {
        super(context, null);
        this.j0 = qobVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eob.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        qob qobVar = this.j0;
        if (keyCode != 24 && keyEvent.getKeyCode() != 25) {
            if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                qobVar.p();
                return true;
            }
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        qobVar.r(keyEvent);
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
        gob gobVar;
        int i2;
        hf9 hf9Var;
        qob qobVar = this.j0;
        float[] fArr = qobVar.p0;
        vg8 currentPeerView = qobVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            gg8 gg8Var = currentPeerView.l0;
            if (gg8Var.W.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!gg8Var.W.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        if (qobVar.p1 && currentPeerView != null && (hf9Var = currentPeerView.S2) != null) {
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
            hf9Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.Q0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            hf9Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            z = false;
        } else {
            qobVar.k0 = false;
            bm.r(qobVar.b1);
            float f3 = qobVar.Y;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                qobVar.H = ofFloat;
                ofFloat.addUpdateListener(new bob(this, (byte) 0));
                qobVar.H.addListener(new cob(this, (byte) 0));
                qobVar.H.setDuration(250L);
                qobVar.H.setInterpolator(a73.f);
                qobVar.H.start();
            }
            if (qobVar.W >= 0.3f) {
                qobVar.o(true);
            }
            qobVar.O(false);
            qobVar.P(false);
            z = true;
        }
        if (motionEvent.getAction() == 0) {
            qobVar.b0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.W;
                cmb cmbVar = currentPeerView.d0;
                cg8 cg8Var = currentPeerView.D0;
                in5 in5Var = currentPeerView.g0;
                if (in5Var != null && in5Var.W && cmbVar != null) {
                    if (!in5Var.D0.contains(motionEvent.getX() - (currentPeerView.g0.getX() + (cg8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.g0.getY() + (cg8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(cmbVar, motionEvent)) {
                        currentPeerView.g0.f(true);
                    }
                }
                in5 in5Var2 = currentPeerView.h0;
                if (in5Var2 != null && in5Var2.W && b6Var != null && !in5Var2.D0.contains(motionEvent.getX() - (currentPeerView.h0.getX() + (cg8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.h0.getY() + (cg8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(b6Var, motionEvent)) {
                    currentPeerView.h0.f(true);
                }
            }
            qobVar.o0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        if (!qobVar.y && !qobVar.H0 && !qobVar.I0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = (qobVar.f0 > 0.0f ? 1 : (qobVar.f0 == 0.0f ? 0 : -1));
        SparseArray sparseArray = this.h0;
        if (i3 == 0 && !qobVar.k0 && qobVar.o0.G0 == 1 && motionEvent.getAction() == 2 && z2 && (((((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0)) != 0.0f && (((i2 = (gobVar = qobVar.o0).J0) == 0 && gobVar.L0 == 0.0f && floatValue < 0.0f) || (i2 == gobVar.getAdapter().b() - 1 && gobVar.L0 == 0.0f && i > 0))) || qobVar.Y != 0.0f)) {
            float f4 = qobVar.Y;
            if (f4 == 0.0f) {
                qobVar.Z = -floatValue;
            }
            if ((floatValue < 0.0f && qobVar.Z > 0.0f) || (i > 0 && qobVar.Z < 0.0f)) {
                floatValue *= 0.2f;
            }
            qobVar.Y = f4 - floatValue;
            qobVar.V();
            float f5 = qobVar.Y;
            if ((f5 > 0.0f && qobVar.Z < 0.0f) || (f5 < 0.0f && qobVar.Z > 0.0f)) {
                qobVar.Y = 0.0f;
            }
            z3 = true;
        } else {
            z3 = false;
        }
        if (currentPeerView != null && qobVar.f0 == 0.0f && !qobVar.k0 && !qobVar.L0 && !qobVar.I0 && qobVar.o0.G0 != 1) {
            bm.t1(currentPeerView.D0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            vg8 currentPeerView2 = qobVar.o0.getCurrentPeerView();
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
                if (qobVar.f0 != 0.0f && !qobVar.g1 && qobVar.q0 < bm.M(20.0f)) {
                    if (qobVar.x.f > 0.5f) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    qobVar.k(z4);
                }
                vg8 x2 = qobVar.x();
                if (x2 != null) {
                    x2.l0.w0 = false;
                }
            }
            if (z && !qobVar.b0) {
                qobVar.h();
            }
            if (!dispatchTouchEvent && (!qob.x1 || !qobVar.r0)) {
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
        qob qobVar = this.j0;
        if (qobVar.b && !qobVar.c) {
            e eVar = this.i0;
            bm.Z2(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(2131296353, new dob(this));
        xw7.f(qobVar.h).b(qobVar, xw7.F5);
        xw7.f(qobVar.h).b(qobVar, xw7.D5);
        xw7.f(qobVar.h).b(qobVar, xw7.f1);
        xw7.f(qobVar.h).b(qobVar, xw7.e1);
        xw7.f(qobVar.h).b(qobVar, xw7.E5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
        qob qobVar = this.j0;
        xw7.f(qobVar.h).n(qobVar, xw7.F5);
        xw7.f(qobVar.h).n(qobVar, xw7.D5);
        xw7.f(qobVar.h).n(qobVar, xw7.f1);
        xw7.f(qobVar.h).n(qobVar, xw7.e1);
        xw7.f(qobVar.h).n(qobVar, xw7.E5);
    }

    @Override
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eob.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        qob qobVar = this.j0;
        ((FrameLayout.LayoutParams) qobVar.d1.getLayoutParams()).topMargin = bm.m - bm.M(2.0f);
        qobVar.d1.getLayoutParams().height = bm.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        kf8 kf8Var;
        int action = motionEvent.getAction();
        qob qobVar = this.j0;
        if (action == 1 || motionEvent.getAction() == 3) {
            qobVar.k0 = false;
            qobVar.O(false);
            if (qobVar.W >= 1.0f) {
                qobVar.o(true);
            } else if (!qobVar.H0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(qobVar.X, 0.0f);
                qobVar.H = ofFloat;
                ofFloat.addUpdateListener(new bob(this, (byte) 1));
                qobVar.H.addListener(new cob(this, (byte) 1));
                qobVar.H.setDuration(150L);
                qobVar.H.setInterpolator(a73.f);
                qobVar.H.start();
            }
            vg8 x = qobVar.x();
            if (x != null && (kf8Var = x.m0) != null) {
                kf8Var.setAllowTouches(true);
            }
        }
        if (!qobVar.k0 && !qobVar.y && qobVar.a0 == 0.0f && ((qobVar.f0 == 0.0f || (!qobVar.g0 && !qobVar.h0)) && !qobVar.j1)) {
            return false;
        }
        qobVar.j0.onTouchEvent(motionEvent);
        return true;
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.j0.g0 = false;
    }
}
