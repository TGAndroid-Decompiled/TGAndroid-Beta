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
public final class ulb extends jwa {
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
    public final gmb j0;

    public ulb(gmb gmbVar, Context context, e eVar) {
        super(context, null);
        this.j0 = gmbVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ulb.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        gmb gmbVar = this.j0;
        if (keyCode != 24 && keyEvent.getKeyCode() != 25) {
            if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                gmbVar.p();
                return true;
            }
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        gmbVar.r(keyEvent);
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
        wlb wlbVar;
        int i2;
        gd9 gd9Var;
        gmb gmbVar = this.j0;
        float[] fArr = gmbVar.p0;
        bf8 currentPeerView = gmbVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            le8 le8Var = currentPeerView.l0;
            if (le8Var.W.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!le8Var.W.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        if (gmbVar.p1 && currentPeerView != null && (gd9Var = currentPeerView.S2) != null) {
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
            gd9Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.Q0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            gd9Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            z = false;
        } else {
            gmbVar.k0 = false;
            bm.r(gmbVar.b1);
            float f3 = gmbVar.Y;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                gmbVar.H = ofFloat;
                ofFloat.addUpdateListener(new rlb(this, (byte) 0));
                gmbVar.H.addListener(new slb(this, (byte) 0));
                gmbVar.H.setDuration(250L);
                gmbVar.H.setInterpolator(f73.f);
                gmbVar.H.start();
            }
            if (gmbVar.W >= 0.3f) {
                gmbVar.o(true);
            }
            gmbVar.O(false);
            gmbVar.P(false);
            z = true;
        }
        if (motionEvent.getAction() == 0) {
            gmbVar.b0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.W;
                sjb sjbVar = currentPeerView.d0;
                he8 he8Var = currentPeerView.D0;
                sm5 sm5Var = currentPeerView.g0;
                if (sm5Var != null && sm5Var.W && sjbVar != null) {
                    if (!sm5Var.D0.contains(motionEvent.getX() - (currentPeerView.g0.getX() + (he8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.g0.getY() + (he8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(sjbVar, motionEvent)) {
                        currentPeerView.g0.f(true);
                    }
                }
                sm5 sm5Var2 = currentPeerView.h0;
                if (sm5Var2 != null && sm5Var2.W && b6Var != null && !sm5Var2.D0.contains(motionEvent.getX() - (currentPeerView.h0.getX() + (he8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.h0.getY() + (he8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(b6Var, motionEvent)) {
                    currentPeerView.h0.f(true);
                }
            }
            gmbVar.o0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        if (!gmbVar.y && !gmbVar.H0 && !gmbVar.I0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = (gmbVar.f0 > 0.0f ? 1 : (gmbVar.f0 == 0.0f ? 0 : -1));
        SparseArray sparseArray = this.h0;
        if (i3 == 0 && !gmbVar.k0 && gmbVar.o0.G0 == 1 && motionEvent.getAction() == 2 && z2 && (((((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0)) != 0.0f && (((i2 = (wlbVar = gmbVar.o0).J0) == 0 && wlbVar.L0 == 0.0f && floatValue < 0.0f) || (i2 == wlbVar.getAdapter().b() - 1 && wlbVar.L0 == 0.0f && i > 0))) || gmbVar.Y != 0.0f)) {
            float f4 = gmbVar.Y;
            if (f4 == 0.0f) {
                gmbVar.Z = -floatValue;
            }
            if ((floatValue < 0.0f && gmbVar.Z > 0.0f) || (i > 0 && gmbVar.Z < 0.0f)) {
                floatValue *= 0.2f;
            }
            gmbVar.Y = f4 - floatValue;
            gmbVar.V();
            float f5 = gmbVar.Y;
            if ((f5 > 0.0f && gmbVar.Z < 0.0f) || (f5 < 0.0f && gmbVar.Z > 0.0f)) {
                gmbVar.Y = 0.0f;
            }
            z3 = true;
        } else {
            z3 = false;
        }
        if (currentPeerView != null && gmbVar.f0 == 0.0f && !gmbVar.k0 && !gmbVar.L0 && !gmbVar.I0 && gmbVar.o0.G0 != 1) {
            bm.s1(currentPeerView.D0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            bf8 currentPeerView2 = gmbVar.o0.getCurrentPeerView();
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
                if (gmbVar.f0 != 0.0f && !gmbVar.g1 && gmbVar.q0 < bm.M(20.0f)) {
                    if (gmbVar.x.f > 0.5f) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    gmbVar.k(z4);
                }
                bf8 w = gmbVar.w();
                if (w != null) {
                    w.l0.w0 = false;
                }
            }
            if (z && !gmbVar.b0) {
                gmbVar.i();
            }
            if (!dispatchTouchEvent && (!gmb.x1 || !gmbVar.r0)) {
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
        gmb gmbVar = this.j0;
        if (gmbVar.b && !gmbVar.c) {
            e eVar = this.i0;
            bm.Y2(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(2131296353, new tlb(this));
        ov7.f(gmbVar.h).b(gmbVar, ov7.C5);
        ov7.f(gmbVar.h).b(gmbVar, ov7.A5);
        ov7.f(gmbVar.h).b(gmbVar, ov7.f1);
        ov7.f(gmbVar.h).b(gmbVar, ov7.e1);
        ov7.f(gmbVar.h).b(gmbVar, ov7.B5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
        gmb gmbVar = this.j0;
        ov7.f(gmbVar.h).n(gmbVar, ov7.C5);
        ov7.f(gmbVar.h).n(gmbVar, ov7.A5);
        ov7.f(gmbVar.h).n(gmbVar, ov7.f1);
        ov7.f(gmbVar.h).n(gmbVar, ov7.e1);
        ov7.f(gmbVar.h).n(gmbVar, ov7.B5);
    }

    @Override
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ulb.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        gmb gmbVar = this.j0;
        ((FrameLayout.LayoutParams) gmbVar.d1.getLayoutParams()).topMargin = bm.m - bm.M(2.0f);
        gmbVar.d1.getLayoutParams().height = bm.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        pd8 pd8Var;
        int action = motionEvent.getAction();
        gmb gmbVar = this.j0;
        if (action == 1 || motionEvent.getAction() == 3) {
            gmbVar.k0 = false;
            gmbVar.O(false);
            if (gmbVar.W >= 1.0f) {
                gmbVar.o(true);
            } else if (!gmbVar.H0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(gmbVar.X, 0.0f);
                gmbVar.H = ofFloat;
                ofFloat.addUpdateListener(new rlb(this, (byte) 1));
                gmbVar.H.addListener(new slb(this, (byte) 1));
                gmbVar.H.setDuration(150L);
                gmbVar.H.setInterpolator(f73.f);
                gmbVar.H.start();
            }
            bf8 w = gmbVar.w();
            if (w != null && (pd8Var = w.m0) != null) {
                pd8Var.setAllowTouches(true);
            }
        }
        if (!gmbVar.k0 && !gmbVar.y && gmbVar.a0 == 0.0f && ((gmbVar.f0 == 0.0f || (!gmbVar.g0 && !gmbVar.h0)) && !gmbVar.j1)) {
            return false;
        }
        gmbVar.j0.onTouchEvent(motionEvent);
        return true;
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.j0.g0 = false;
    }
}
