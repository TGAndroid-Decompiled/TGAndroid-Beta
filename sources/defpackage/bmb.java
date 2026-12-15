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
public final class bmb extends mwa {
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
    public final nmb j0;

    public bmb(nmb nmbVar, Context context, e eVar) {
        super(context, null);
        this.j0 = nmbVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bmb.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        nmb nmbVar = this.j0;
        if (keyCode != 24 && keyEvent.getKeyCode() != 25) {
            if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                nmbVar.p();
                return true;
            }
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        nmbVar.r(keyEvent);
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
        dmb dmbVar;
        int i2;
        jd9 jd9Var;
        nmb nmbVar = this.j0;
        float[] fArr = nmbVar.p0;
        ef8 currentPeerView = nmbVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            oe8 oe8Var = currentPeerView.l0;
            if (oe8Var.W.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!oe8Var.W.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        if (nmbVar.p1 && currentPeerView != null && (jd9Var = currentPeerView.S2) != null) {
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
            jd9Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.Q0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            jd9Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            z = false;
        } else {
            nmbVar.k0 = false;
            bm.r(nmbVar.b1);
            float f3 = nmbVar.Y;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                nmbVar.H = ofFloat;
                ofFloat.addUpdateListener(new ylb(this, (byte) 0));
                nmbVar.H.addListener(new zlb(this, (byte) 0));
                nmbVar.H.setDuration(250L);
                nmbVar.H.setInterpolator(f73.f);
                nmbVar.H.start();
            }
            if (nmbVar.W >= 0.3f) {
                nmbVar.o(true);
            }
            nmbVar.O(false);
            nmbVar.P(false);
            z = true;
        }
        if (motionEvent.getAction() == 0) {
            nmbVar.b0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.W;
                zjb zjbVar = currentPeerView.d0;
                ke8 ke8Var = currentPeerView.D0;
                um5 um5Var = currentPeerView.g0;
                if (um5Var != null && um5Var.W && zjbVar != null) {
                    if (!um5Var.D0.contains(motionEvent.getX() - (currentPeerView.g0.getX() + (ke8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.g0.getY() + (ke8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(zjbVar, motionEvent)) {
                        currentPeerView.g0.f(true);
                    }
                }
                um5 um5Var2 = currentPeerView.h0;
                if (um5Var2 != null && um5Var2.W && b6Var != null && !um5Var2.D0.contains(motionEvent.getX() - (currentPeerView.h0.getX() + (ke8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.h0.getY() + (ke8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(b6Var, motionEvent)) {
                    currentPeerView.h0.f(true);
                }
            }
            nmbVar.o0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        if (!nmbVar.y && !nmbVar.H0 && !nmbVar.I0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = (nmbVar.f0 > 0.0f ? 1 : (nmbVar.f0 == 0.0f ? 0 : -1));
        SparseArray sparseArray = this.h0;
        if (i3 == 0 && !nmbVar.k0 && nmbVar.o0.G0 == 1 && motionEvent.getAction() == 2 && z2 && (((((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0)) != 0.0f && (((i2 = (dmbVar = nmbVar.o0).J0) == 0 && dmbVar.L0 == 0.0f && floatValue < 0.0f) || (i2 == dmbVar.getAdapter().b() - 1 && dmbVar.L0 == 0.0f && i > 0))) || nmbVar.Y != 0.0f)) {
            float f4 = nmbVar.Y;
            if (f4 == 0.0f) {
                nmbVar.Z = -floatValue;
            }
            if ((floatValue < 0.0f && nmbVar.Z > 0.0f) || (i > 0 && nmbVar.Z < 0.0f)) {
                floatValue *= 0.2f;
            }
            nmbVar.Y = f4 - floatValue;
            nmbVar.V();
            float f5 = nmbVar.Y;
            if ((f5 > 0.0f && nmbVar.Z < 0.0f) || (f5 < 0.0f && nmbVar.Z > 0.0f)) {
                nmbVar.Y = 0.0f;
            }
            z3 = true;
        } else {
            z3 = false;
        }
        if (currentPeerView != null && nmbVar.f0 == 0.0f && !nmbVar.k0 && !nmbVar.L0 && !nmbVar.I0 && nmbVar.o0.G0 != 1) {
            bm.s1(currentPeerView.D0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            ef8 currentPeerView2 = nmbVar.o0.getCurrentPeerView();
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
                if (nmbVar.f0 != 0.0f && !nmbVar.g1 && nmbVar.q0 < bm.M(20.0f)) {
                    if (nmbVar.x.f > 0.5f) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    nmbVar.k(z4);
                }
                ef8 w = nmbVar.w();
                if (w != null) {
                    w.l0.w0 = false;
                }
            }
            if (z && !nmbVar.b0) {
                nmbVar.i();
            }
            if (!dispatchTouchEvent && (!nmb.x1 || !nmbVar.r0)) {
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
        nmb nmbVar = this.j0;
        if (nmbVar.b && !nmbVar.c) {
            e eVar = this.i0;
            bm.Y2(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(2131296353, new amb(this));
        rv7.f(nmbVar.h).b(nmbVar, rv7.C5);
        rv7.f(nmbVar.h).b(nmbVar, rv7.A5);
        rv7.f(nmbVar.h).b(nmbVar, rv7.f1);
        rv7.f(nmbVar.h).b(nmbVar, rv7.e1);
        rv7.f(nmbVar.h).b(nmbVar, rv7.B5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
        nmb nmbVar = this.j0;
        rv7.f(nmbVar.h).n(nmbVar, rv7.C5);
        rv7.f(nmbVar.h).n(nmbVar, rv7.A5);
        rv7.f(nmbVar.h).n(nmbVar, rv7.f1);
        rv7.f(nmbVar.h).n(nmbVar, rv7.e1);
        rv7.f(nmbVar.h).n(nmbVar, rv7.B5);
    }

    @Override
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bmb.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        nmb nmbVar = this.j0;
        ((FrameLayout.LayoutParams) nmbVar.d1.getLayoutParams()).topMargin = bm.m - bm.M(2.0f);
        nmbVar.d1.getLayoutParams().height = bm.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        sd8 sd8Var;
        int action = motionEvent.getAction();
        nmb nmbVar = this.j0;
        if (action == 1 || motionEvent.getAction() == 3) {
            nmbVar.k0 = false;
            nmbVar.O(false);
            if (nmbVar.W >= 1.0f) {
                nmbVar.o(true);
            } else if (!nmbVar.H0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(nmbVar.X, 0.0f);
                nmbVar.H = ofFloat;
                ofFloat.addUpdateListener(new ylb(this, (byte) 1));
                nmbVar.H.addListener(new zlb(this, (byte) 1));
                nmbVar.H.setDuration(150L);
                nmbVar.H.setInterpolator(f73.f);
                nmbVar.H.start();
            }
            ef8 w = nmbVar.w();
            if (w != null && (sd8Var = w.m0) != null) {
                sd8Var.setAllowTouches(true);
            }
        }
        if (!nmbVar.k0 && !nmbVar.y && nmbVar.a0 == 0.0f && ((nmbVar.f0 == 0.0f || (!nmbVar.g0 && !nmbVar.h0)) && !nmbVar.j1)) {
            return false;
        }
        nmbVar.j0.onTouchEvent(motionEvent);
        return true;
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.j0.g0 = false;
    }
}
