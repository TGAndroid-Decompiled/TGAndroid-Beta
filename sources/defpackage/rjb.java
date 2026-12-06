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
public final class rjb extends kua {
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
    public final dkb i0;

    public rjb(dkb dkbVar, Context context, e eVar) {
        super(context, null);
        this.i0 = dkbVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rjb.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        dkb dkbVar = this.i0;
        if (keyCode != 24 && keyEvent.getKeyCode() != 25) {
            if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                dkbVar.p();
                return true;
            }
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        dkbVar.r(keyEvent);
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
        tjb tjbVar;
        int i2;
        ib9 ib9Var;
        dkb dkbVar = this.i0;
        float[] fArr = dkbVar.p0;
        dd8 currentPeerView = dkbVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            oc8 oc8Var = currentPeerView.k0;
            if (oc8Var.W.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!oc8Var.W.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        if (dkbVar.p1 && currentPeerView != null && (ib9Var = currentPeerView.R2) != null) {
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
            Rect rect = ul.Q;
            ib9Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.Q0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            ib9Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            z = false;
        } else {
            dkbVar.k0 = false;
            ul.r(dkbVar.b1);
            float f3 = dkbVar.Y;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                dkbVar.H = ofFloat;
                ofFloat.addUpdateListener(new ojb(this, (byte) 0));
                dkbVar.H.addListener(new pjb(this, (byte) 0));
                dkbVar.H.setDuration(250L);
                dkbVar.H.setInterpolator(n63.f);
                dkbVar.H.start();
            }
            if (dkbVar.W >= 0.3f) {
                dkbVar.o(true);
            }
            dkbVar.O(false);
            dkbVar.P(false);
            z = true;
        }
        if (motionEvent.getAction() == 0) {
            dkbVar.b0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.V;
                phb phbVar = currentPeerView.c0;
                kc8 kc8Var = currentPeerView.C0;
                uk5 uk5Var = currentPeerView.f0;
                if (uk5Var != null && uk5Var.W && phbVar != null) {
                    if (!uk5Var.D0.contains(motionEvent.getX() - (currentPeerView.f0.getX() + (kc8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.f0.getY() + (kc8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(phbVar, motionEvent)) {
                        currentPeerView.f0.f(true);
                    }
                }
                uk5 uk5Var2 = currentPeerView.g0;
                if (uk5Var2 != null && uk5Var2.W && b6Var != null && !uk5Var2.D0.contains(motionEvent.getX() - (currentPeerView.g0.getX() + (kc8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.g0.getY() + (kc8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(b6Var, motionEvent)) {
                    currentPeerView.g0.f(true);
                }
            }
            dkbVar.o0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        if (!dkbVar.y && !dkbVar.H0 && !dkbVar.I0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = (dkbVar.f0 > 0.0f ? 1 : (dkbVar.f0 == 0.0f ? 0 : -1));
        SparseArray sparseArray = this.g0;
        if (i3 == 0 && !dkbVar.k0 && dkbVar.o0.G0 == 1 && motionEvent.getAction() == 2 && z2 && (((((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0)) != 0.0f && (((i2 = (tjbVar = dkbVar.o0).J0) == 0 && tjbVar.L0 == 0.0f && floatValue < 0.0f) || (i2 == tjbVar.getAdapter().b() - 1 && tjbVar.L0 == 0.0f && i > 0))) || dkbVar.Y != 0.0f)) {
            float f4 = dkbVar.Y;
            if (f4 == 0.0f) {
                dkbVar.Z = -floatValue;
            }
            if ((floatValue < 0.0f && dkbVar.Z > 0.0f) || (i > 0 && dkbVar.Z < 0.0f)) {
                floatValue *= 0.2f;
            }
            dkbVar.Y = f4 - floatValue;
            dkbVar.V();
            float f5 = dkbVar.Y;
            if ((f5 > 0.0f && dkbVar.Z < 0.0f) || (f5 < 0.0f && dkbVar.Z > 0.0f)) {
                dkbVar.Y = 0.0f;
            }
            z3 = true;
        } else {
            z3 = false;
        }
        if (currentPeerView != null && dkbVar.f0 == 0.0f && !dkbVar.k0 && !dkbVar.L0 && !dkbVar.I0 && dkbVar.o0.G0 != 1) {
            ul.r1(currentPeerView.C0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            dd8 currentPeerView2 = dkbVar.o0.getCurrentPeerView();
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
                if (dkbVar.f0 != 0.0f && !dkbVar.g1 && dkbVar.q0 < ul.M(20.0f)) {
                    if (dkbVar.x.f > 0.5f) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    dkbVar.k(z4);
                }
                dd8 w = dkbVar.w();
                if (w != null) {
                    w.k0.w0 = false;
                }
            }
            if (z && !dkbVar.b0) {
                dkbVar.h();
            }
            if (!dispatchTouchEvent && (!dkb.x1 || !dkbVar.r0)) {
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
        dkb dkbVar = this.i0;
        if (dkbVar.b && !dkbVar.c) {
            e eVar = this.h0;
            ul.X2(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(2131296353, new qjb(this));
        yt7.f(dkbVar.h).b(dkbVar, yt7.C5);
        yt7.f(dkbVar.h).b(dkbVar, yt7.A5);
        yt7.f(dkbVar.h).b(dkbVar, yt7.f1);
        yt7.f(dkbVar.h).b(dkbVar, yt7.e1);
        yt7.f(dkbVar.h).b(dkbVar, yt7.B5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
        dkb dkbVar = this.i0;
        yt7.f(dkbVar.h).n(dkbVar, yt7.C5);
        yt7.f(dkbVar.h).n(dkbVar, yt7.A5);
        yt7.f(dkbVar.h).n(dkbVar, yt7.f1);
        yt7.f(dkbVar.h).n(dkbVar, yt7.e1);
        yt7.f(dkbVar.h).n(dkbVar, yt7.B5);
    }

    @Override
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rjb.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        dkb dkbVar = this.i0;
        ((FrameLayout.LayoutParams) dkbVar.d1.getLayoutParams()).topMargin = ul.m - ul.M(2.0f);
        dkbVar.d1.getLayoutParams().height = ul.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        rb8 rb8Var;
        int action = motionEvent.getAction();
        dkb dkbVar = this.i0;
        if (action == 1 || motionEvent.getAction() == 3) {
            dkbVar.k0 = false;
            dkbVar.O(false);
            if (dkbVar.W >= 1.0f) {
                dkbVar.o(true);
            } else if (!dkbVar.H0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(dkbVar.X, 0.0f);
                dkbVar.H = ofFloat;
                ofFloat.addUpdateListener(new ojb(this, (byte) 1));
                dkbVar.H.addListener(new pjb(this, (byte) 1));
                dkbVar.H.setDuration(150L);
                dkbVar.H.setInterpolator(n63.f);
                dkbVar.H.start();
            }
            dd8 w = dkbVar.w();
            if (w != null && (rb8Var = w.l0) != null) {
                rb8Var.setAllowTouches(true);
            }
        }
        if (!dkbVar.k0 && !dkbVar.y && dkbVar.a0 == 0.0f && ((dkbVar.f0 == 0.0f || (!dkbVar.g0 && !dkbVar.h0)) && !dkbVar.j1)) {
            return false;
        }
        dkbVar.j0.onTouchEvent(motionEvent);
        return true;
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.i0.g0 = false;
    }
}
