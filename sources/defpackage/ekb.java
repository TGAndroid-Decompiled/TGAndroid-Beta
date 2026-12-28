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
public final class ekb extends zua {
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
    public final qkb m0;

    public ekb(qkb qkbVar, Context context, e eVar) {
        super(context, null);
        this.m0 = qkbVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ekb.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        qkb qkbVar = this.m0;
        if (keyCode != 24 && keyEvent.getKeyCode() != 25) {
            if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                qkbVar.p();
                return true;
            }
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        qkbVar.r(keyEvent);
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
        gkb gkbVar;
        int i2;
        vc9 vc9Var;
        qkb qkbVar = this.m0;
        float[] fArr = qkbVar.s0;
        bf8 currentPeerView = qkbVar.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            me8 me8Var = currentPeerView.o0;
            if (me8Var.c0.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!me8Var.c0.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        if (qkbVar.s1 && currentPeerView != null && (vc9Var = currentPeerView.V2) != null) {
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
            Rect rect = nm.Q;
            vc9Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.Q0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            vc9Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            z = false;
        } else {
            qkbVar.n0 = false;
            nm.r(qkbVar.e1);
            float f3 = qkbVar.b0;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                qkbVar.K = ofFloat;
                ofFloat.addUpdateListener(new bkb(this, (byte) 0));
                qkbVar.K.addListener(new ckb(this, (byte) 0));
                qkbVar.K.setDuration(250L);
                qkbVar.K.setInterpolator(h63.f);
                qkbVar.K.start();
            }
            if (qkbVar.Z >= 0.3f) {
                qkbVar.o(true);
            }
            qkbVar.O(false);
            qkbVar.P(false);
            z = true;
        }
        if (motionEvent.getAction() == 0) {
            qkbVar.e0 = false;
            if (currentPeerView != null) {
                a6 a6Var = currentPeerView.c0;
                dib dibVar = currentPeerView.g0;
                ie8 ie8Var = currentPeerView.G0;
                ym5 ym5Var = currentPeerView.j0;
                if (ym5Var != null && ym5Var.c0 && dibVar != null) {
                    if (!ym5Var.G0.contains(motionEvent.getX() - (currentPeerView.j0.getX() + (ie8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.j0.getY() + (ie8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(dibVar, motionEvent)) {
                        currentPeerView.j0.f(true);
                    }
                }
                ym5 ym5Var2 = currentPeerView.k0;
                if (ym5Var2 != null && ym5Var2.c0 && a6Var != null && !ym5Var2.G0.contains(motionEvent.getX() - (currentPeerView.k0.getX() + (ie8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.k0.getY() + (ie8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(a6Var, motionEvent)) {
                    currentPeerView.k0.f(true);
                }
            }
            qkbVar.r0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        if (!qkbVar.y && !qkbVar.K0 && !qkbVar.L0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = (qkbVar.i0 > 0.0f ? 1 : (qkbVar.i0 == 0.0f ? 0 : -1));
        SparseArray sparseArray = this.k0;
        if (i3 == 0 && !qkbVar.n0 && qkbVar.r0.J0 == 1 && motionEvent.getAction() == 2 && z2 && (((((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0)) != 0.0f && (((i2 = (gkbVar = qkbVar.r0).M0) == 0 && gkbVar.O0 == 0.0f && floatValue < 0.0f) || (i2 == gkbVar.getAdapter().b() - 1 && gkbVar.O0 == 0.0f && i > 0))) || qkbVar.b0 != 0.0f)) {
            float f4 = qkbVar.b0;
            if (f4 == 0.0f) {
                qkbVar.c0 = -floatValue;
            }
            if ((floatValue < 0.0f && qkbVar.c0 > 0.0f) || (i > 0 && qkbVar.c0 < 0.0f)) {
                floatValue *= 0.2f;
            }
            qkbVar.b0 = f4 - floatValue;
            qkbVar.V();
            float f5 = qkbVar.b0;
            if ((f5 > 0.0f && qkbVar.c0 < 0.0f) || (f5 < 0.0f && qkbVar.c0 > 0.0f)) {
                qkbVar.b0 = 0.0f;
            }
            z3 = true;
        } else {
            z3 = false;
        }
        if (currentPeerView != null && qkbVar.i0 == 0.0f && !qkbVar.n0 && !qkbVar.O0 && !qkbVar.L0 && qkbVar.r0.J0 != 1) {
            nm.t1(currentPeerView.G0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            bf8 currentPeerView2 = qkbVar.r0.getCurrentPeerView();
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
                if (qkbVar.i0 != 0.0f && !qkbVar.j1 && qkbVar.t0 < nm.M(20.0f)) {
                    if (qkbVar.x.f > 0.5f) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    qkbVar.k(z4);
                }
                bf8 x2 = qkbVar.x();
                if (x2 != null) {
                    x2.o0.z0 = false;
                }
            }
            if (z && !qkbVar.e0) {
                qkbVar.j();
            }
            if (!dispatchTouchEvent && (!qkb.A1 || !qkbVar.u0)) {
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
        qkb qkbVar = this.m0;
        if (qkbVar.b && !qkbVar.c) {
            e eVar = this.l0;
            nm.a3(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(2131296353, new dkb(this));
        yv7.f(qkbVar.h).b(qkbVar, yv7.G5);
        yv7.f(qkbVar.h).b(qkbVar, yv7.E5);
        yv7.f(qkbVar.h).b(qkbVar, yv7.f1);
        yv7.f(qkbVar.h).b(qkbVar, yv7.e1);
        yv7.f(qkbVar.h).b(qkbVar, yv7.F5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
        qkb qkbVar = this.m0;
        yv7.f(qkbVar.h).n(qkbVar, yv7.G5);
        yv7.f(qkbVar.h).n(qkbVar, yv7.E5);
        yv7.f(qkbVar.h).n(qkbVar, yv7.f1);
        yv7.f(qkbVar.h).n(qkbVar, yv7.e1);
        yv7.f(qkbVar.h).n(qkbVar, yv7.F5);
    }

    @Override
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ekb.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        qkb qkbVar = this.m0;
        ((FrameLayout.LayoutParams) qkbVar.g1.getLayoutParams()).topMargin = nm.m - nm.M(2.0f);
        qkbVar.g1.getLayoutParams().height = nm.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        qd8 qd8Var;
        int action = motionEvent.getAction();
        qkb qkbVar = this.m0;
        if (action == 1 || motionEvent.getAction() == 3) {
            qkbVar.n0 = false;
            qkbVar.O(false);
            if (qkbVar.Z >= 1.0f) {
                qkbVar.o(true);
            } else if (!qkbVar.K0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(qkbVar.a0, 0.0f);
                qkbVar.K = ofFloat;
                ofFloat.addUpdateListener(new bkb(this, (byte) 1));
                qkbVar.K.addListener(new ckb(this, (byte) 1));
                qkbVar.K.setDuration(150L);
                qkbVar.K.setInterpolator(h63.f);
                qkbVar.K.start();
            }
            bf8 x = qkbVar.x();
            if (x != null && (qd8Var = x.p0) != null) {
                qd8Var.setAllowTouches(true);
            }
        }
        if (!qkbVar.n0 && !qkbVar.y && qkbVar.d0 == 0.0f && ((qkbVar.i0 == 0.0f || (!qkbVar.j0 && !qkbVar.k0)) && !qkbVar.m1)) {
            return false;
        }
        qkbVar.m0.onTouchEvent(motionEvent);
        return true;
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.m0.j0 = false;
    }
}
