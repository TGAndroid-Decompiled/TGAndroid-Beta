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
public final class nkb extends hva {
    public float T;
    public float U;
    public float V;
    public final float[] W;
    final Path a0;
    public final RectF b0;
    public final RectF c0;
    public final RectF d0;
    public final RectF e0;
    public final RectF f0;
    public final SparseArray g0;
    public final e h0;
    public final zkb i0;

    public nkb(zkb zkbVar, Context context, e eVar) {
        super(context, null);
        this.i0 = zkbVar;
        this.h0 = eVar;
        this.W = new float[8];
        this.a0 = new Path();
        this.b0 = new RectF();
        this.c0 = new RectF();
        this.d0 = new RectF();
        this.e0 = new RectF();
        this.f0 = new RectF();
        this.g0 = new SparseArray();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nkb.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        zkb zkbVar = this.i0;
        if (keyCode != 24 && keyEvent.getKeyCode() != 25) {
            if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                zkbVar.p();
                return true;
            }
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        zkbVar.r(keyEvent);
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
        pkb pkbVar;
        int i2;
        nc9 nc9Var;
        zkb zkbVar = this.i0;
        float[] fArr = zkbVar.p0;
        ie8 currentPeerView = zkbVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            sd8 sd8Var = currentPeerView.k0;
            if (sd8Var.W.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!sd8Var.W.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        if (zkbVar.p1 && currentPeerView != null && (nc9Var = currentPeerView.R2) != null) {
            float f2 = 0.0f;
            for (View view = currentPeerView; view != null && (view.getParent() instanceof View); view = (View) view.getParent()) {
                f += view.getX();
                f2 += view.getY();
            }
            if (currentPeerView.R2.getReactionsWindow() != null && currentPeerView.R2.getReactionsWindow().c != null) {
                motionEvent.offsetLocation(-f, (-f2) - currentPeerView.R2.getReactionsWindow().c.getTranslationY());
                currentPeerView.R2.getReactionsWindow().c.dispatchTouchEvent(motionEvent);
                return true;
            }
            Rect rect = bm.Q;
            nc9Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.Q0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            nc9Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            z = false;
        } else {
            zkbVar.k0 = false;
            bm.r(zkbVar.b1);
            float f3 = zkbVar.Y;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                zkbVar.H = ofFloat;
                ofFloat.addUpdateListener(new kkb(this, (byte) 0));
                zkbVar.H.addListener(new lkb(this, (byte) 0));
                zkbVar.H.setDuration(250L);
                zkbVar.H.setInterpolator(t63.f);
                zkbVar.H.start();
            }
            if (zkbVar.W >= 0.3f) {
                zkbVar.o(true);
            }
            zkbVar.O(false);
            zkbVar.P(false);
            z = true;
        }
        if (motionEvent.getAction() == 0) {
            zkbVar.b0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.V;
                lib libVar = currentPeerView.c0;
                od8 od8Var = currentPeerView.C0;
                yl5 yl5Var = currentPeerView.f0;
                if (yl5Var != null && yl5Var.W && libVar != null) {
                    if (!yl5Var.D0.contains(motionEvent.getX() - (currentPeerView.f0.getX() + (od8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.f0.getY() + (od8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(libVar, motionEvent)) {
                        currentPeerView.f0.f(true);
                    }
                }
                yl5 yl5Var2 = currentPeerView.g0;
                if (yl5Var2 != null && yl5Var2.W && b6Var != null && !yl5Var2.D0.contains(motionEvent.getX() - (currentPeerView.g0.getX() + (od8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.g0.getY() + (od8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(b6Var, motionEvent)) {
                    currentPeerView.g0.f(true);
                }
            }
            zkbVar.o0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        if (!zkbVar.y && !zkbVar.H0 && !zkbVar.I0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = (zkbVar.f0 > 0.0f ? 1 : (zkbVar.f0 == 0.0f ? 0 : -1));
        SparseArray sparseArray = this.g0;
        if (i3 == 0 && !zkbVar.k0 && zkbVar.o0.G0 == 1 && motionEvent.getAction() == 2 && z2 && (((((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0)) != 0.0f && (((i2 = (pkbVar = zkbVar.o0).J0) == 0 && pkbVar.L0 == 0.0f && floatValue < 0.0f) || (i2 == pkbVar.getAdapter().b() - 1 && pkbVar.L0 == 0.0f && i > 0))) || zkbVar.Y != 0.0f)) {
            float f4 = zkbVar.Y;
            if (f4 == 0.0f) {
                zkbVar.Z = -floatValue;
            }
            if ((floatValue < 0.0f && zkbVar.Z > 0.0f) || (i > 0 && zkbVar.Z < 0.0f)) {
                floatValue *= 0.2f;
            }
            zkbVar.Y = f4 - floatValue;
            zkbVar.V();
            float f5 = zkbVar.Y;
            if ((f5 > 0.0f && zkbVar.Z < 0.0f) || (f5 < 0.0f && zkbVar.Z > 0.0f)) {
                zkbVar.Y = 0.0f;
            }
            z3 = true;
        } else {
            z3 = false;
        }
        if (currentPeerView != null && zkbVar.f0 == 0.0f && !zkbVar.k0 && !zkbVar.L0 && !zkbVar.I0 && zkbVar.o0.G0 != 1) {
            bm.s1(currentPeerView.C0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            ie8 currentPeerView2 = zkbVar.o0.getCurrentPeerView();
            currentPeerView2.x2.b(motionEvent, currentPeerView2.C0, null, null, 0);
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
                if (zkbVar.f0 != 0.0f && !zkbVar.g1 && zkbVar.q0 < bm.M(20.0f)) {
                    if (zkbVar.x.f > 0.5f) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    zkbVar.k(z4);
                }
                ie8 w = zkbVar.w();
                if (w != null) {
                    w.k0.w0 = false;
                }
            }
            if (z && !zkbVar.b0) {
                zkbVar.h();
            }
            if (!dispatchTouchEvent && (!zkb.x1 || !zkbVar.r0)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.i0.z0) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        zkb zkbVar = this.i0;
        if (zkbVar.b && !zkbVar.c) {
            e eVar = this.h0;
            bm.Y2(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(2131296353, new mkb(this));
        dv7.f(zkbVar.h).b(zkbVar, dv7.C5);
        dv7.f(zkbVar.h).b(zkbVar, dv7.A5);
        dv7.f(zkbVar.h).b(zkbVar, dv7.f1);
        dv7.f(zkbVar.h).b(zkbVar, dv7.e1);
        dv7.f(zkbVar.h).b(zkbVar, dv7.B5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
        zkb zkbVar = this.i0;
        dv7.f(zkbVar.h).n(zkbVar, dv7.C5);
        dv7.f(zkbVar.h).n(zkbVar, dv7.A5);
        dv7.f(zkbVar.h).n(zkbVar, dv7.f1);
        dv7.f(zkbVar.h).n(zkbVar, dv7.e1);
        dv7.f(zkbVar.h).n(zkbVar, dv7.B5);
    }

    @Override
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nkb.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        zkb zkbVar = this.i0;
        ((FrameLayout.LayoutParams) zkbVar.d1.getLayoutParams()).topMargin = bm.m - bm.M(2.0f);
        zkbVar.d1.getLayoutParams().height = bm.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        wc8 wc8Var;
        int action = motionEvent.getAction();
        zkb zkbVar = this.i0;
        if (action == 1 || motionEvent.getAction() == 3) {
            zkbVar.k0 = false;
            zkbVar.O(false);
            if (zkbVar.W >= 1.0f) {
                zkbVar.o(true);
            } else if (!zkbVar.H0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(zkbVar.X, 0.0f);
                zkbVar.H = ofFloat;
                ofFloat.addUpdateListener(new kkb(this, (byte) 1));
                zkbVar.H.addListener(new lkb(this, (byte) 1));
                zkbVar.H.setDuration(150L);
                zkbVar.H.setInterpolator(t63.f);
                zkbVar.H.start();
            }
            ie8 w = zkbVar.w();
            if (w != null && (wc8Var = w.l0) != null) {
                wc8Var.setAllowTouches(true);
            }
        }
        if (!zkbVar.k0 && !zkbVar.y && zkbVar.a0 == 0.0f && ((zkbVar.f0 == 0.0f || (!zkbVar.g0 && !zkbVar.h0)) && !zkbVar.j1)) {
            return false;
        }
        zkbVar.j0.onTouchEvent(motionEvent);
        return true;
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.i0.g0 = false;
    }
}
