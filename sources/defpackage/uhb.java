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
public final class uhb extends osa {
    public final SparseArray A0;
    public final e B0;
    public final gib C0;
    public float q0;
    public float r0;
    public float s0;
    public final float[] t0;
    final Path u0;
    public final RectF v0;
    public final RectF w0;
    public final RectF x0;
    public final RectF y0;
    public final RectF z0;

    public uhb(gib gibVar, Context context, e eVar) {
        super(context, null);
        this.C0 = gibVar;
        this.B0 = eVar;
        this.t0 = new float[8];
        this.u0 = new Path();
        this.v0 = new RectF();
        this.w0 = new RectF();
        this.x0 = new RectF();
        this.y0 = new RectF();
        this.z0 = new RectF();
        this.A0 = new SparseArray();
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uhb.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        gib gibVar = this.C0;
        if (keyCode != 24 && keyEvent.getKeyCode() != 25) {
            if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                gibVar.p();
                return true;
            }
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        gibVar.r(keyEvent);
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
        whb whbVar;
        int i2;
        q99 q99Var;
        gib gibVar = this.C0;
        float[] fArr = gibVar.p0;
        nb8 currentPeerView = gibVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            wa8 wa8Var = currentPeerView.E0;
            if (wa8Var.W.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!wa8Var.W.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        if (gibVar.p1 && currentPeerView != null && (q99Var = currentPeerView.l3) != null) {
            float f2 = 0.0f;
            for (View view = currentPeerView; view != null && (view.getParent() instanceof View); view = (View) view.getParent()) {
                f += view.getX();
                f2 += view.getY();
            }
            if (currentPeerView.l3.getReactionsWindow() != null && currentPeerView.l3.getReactionsWindow().c != null) {
                motionEvent.offsetLocation(-f, (-f2) - currentPeerView.l3.getReactionsWindow().c.getTranslationY());
                currentPeerView.l3.getReactionsWindow().c.dispatchTouchEvent(motionEvent);
                return true;
            }
            Rect rect = ol.Q;
            q99Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.Y0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            q99Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            z = false;
        } else {
            gibVar.k0 = false;
            ol.r(gibVar.b1);
            float f3 = gibVar.Y;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                gibVar.H = ofFloat;
                ofFloat.addUpdateListener(new rhb(this, (byte) 0));
                gibVar.H.addListener(new shb(this, (byte) 0));
                gibVar.H.setDuration(250L);
                gibVar.H.setInterpolator(j63.f);
                gibVar.H.start();
            }
            if (gibVar.W >= 0.3f) {
                gibVar.o(true);
            }
            gibVar.O(false);
            gibVar.P(false);
            z = true;
        }
        if (motionEvent.getAction() == 0) {
            gibVar.b0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.s0;
                sfb sfbVar = currentPeerView.w0;
                sa8 sa8Var = currentPeerView.W0;
                ek5 ek5Var = currentPeerView.z0;
                if (ek5Var != null && ek5Var.W && sfbVar != null) {
                    if (!ek5Var.D0.contains(motionEvent.getX() - (currentPeerView.z0.getX() + (sa8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.z0.getY() + (sa8Var.getY() + currentPeerView.getY()))) && !currentPeerView.B0(sfbVar, motionEvent)) {
                        currentPeerView.z0.f(true);
                    }
                }
                ek5 ek5Var2 = currentPeerView.A0;
                if (ek5Var2 != null && ek5Var2.W && b6Var != null && !ek5Var2.D0.contains(motionEvent.getX() - (currentPeerView.A0.getX() + (sa8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.A0.getY() + (sa8Var.getY() + currentPeerView.getY()))) && !currentPeerView.B0(b6Var, motionEvent)) {
                    currentPeerView.A0.f(true);
                }
            }
            gibVar.o0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        if (!gibVar.y && !gibVar.H0 && !gibVar.I0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = (gibVar.f0 > 0.0f ? 1 : (gibVar.f0 == 0.0f ? 0 : -1));
        SparseArray sparseArray = this.A0;
        if (i3 == 0 && !gibVar.k0 && gibVar.o0.G0 == 1 && motionEvent.getAction() == 2 && z2 && (((((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0)) != 0.0f && (((i2 = (whbVar = gibVar.o0).J0) == 0 && whbVar.L0 == 0.0f && floatValue < 0.0f) || (i2 == whbVar.getAdapter().b() - 1 && whbVar.L0 == 0.0f && i > 0))) || gibVar.Y != 0.0f)) {
            float f4 = gibVar.Y;
            if (f4 == 0.0f) {
                gibVar.Z = -floatValue;
            }
            if ((floatValue < 0.0f && gibVar.Z > 0.0f) || (i > 0 && gibVar.Z < 0.0f)) {
                floatValue *= 0.2f;
            }
            gibVar.Y = f4 - floatValue;
            gibVar.V();
            float f5 = gibVar.Y;
            if ((f5 > 0.0f && gibVar.Z < 0.0f) || (f5 < 0.0f && gibVar.Z > 0.0f)) {
                gibVar.Y = 0.0f;
            }
            z3 = true;
        } else {
            z3 = false;
        }
        if (currentPeerView != null && gibVar.f0 == 0.0f && !gibVar.k0 && !gibVar.L0 && !gibVar.I0 && gibVar.o0.G0 != 1) {
            ol.q1(currentPeerView.W0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            nb8 currentPeerView2 = gibVar.o0.getCurrentPeerView();
            currentPeerView2.R2.b(motionEvent, currentPeerView2.W0, null, null, 0);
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
                if (gibVar.f0 != 0.0f && !gibVar.g1 && gibVar.q0 < ol.M(20.0f)) {
                    if (gibVar.x.f > 0.5f) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    gibVar.k(z4);
                }
                nb8 x2 = gibVar.x();
                if (x2 != null) {
                    x2.E0.w0 = false;
                }
            }
            if (z && !gibVar.b0) {
                gibVar.h();
            }
            if (!dispatchTouchEvent && (!gib.x1 || !gibVar.r0)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.C0.z0) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gib gibVar = this.C0;
        if (gibVar.b && !gibVar.c) {
            e eVar = this.B0;
            ol.W2(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(2131296353, new thb(this));
        ds7.f(gibVar.h).b(gibVar, ds7.A5);
        ds7.f(gibVar.h).b(gibVar, ds7.y5);
        ds7.f(gibVar.h).b(gibVar, ds7.d1);
        ds7.f(gibVar.h).b(gibVar, ds7.c1);
        ds7.f(gibVar.h).b(gibVar, ds7.z5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
        gib gibVar = this.C0;
        ds7.f(gibVar.h).n(gibVar, ds7.A5);
        ds7.f(gibVar.h).n(gibVar, ds7.y5);
        ds7.f(gibVar.h).n(gibVar, ds7.d1);
        ds7.f(gibVar.h).n(gibVar, ds7.c1);
        ds7.f(gibVar.h).n(gibVar, ds7.z5);
    }

    @Override
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uhb.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        gib gibVar = this.C0;
        ((FrameLayout.LayoutParams) gibVar.d1.getLayoutParams()).topMargin = ol.m - ol.M(2.0f);
        gibVar.d1.getLayoutParams().height = ol.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        aa8 aa8Var;
        int action = motionEvent.getAction();
        gib gibVar = this.C0;
        if (action == 1 || motionEvent.getAction() == 3) {
            gibVar.k0 = false;
            gibVar.O(false);
            if (gibVar.W >= 1.0f) {
                gibVar.o(true);
            } else if (!gibVar.H0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(gibVar.X, 0.0f);
                gibVar.H = ofFloat;
                ofFloat.addUpdateListener(new rhb(this, (byte) 1));
                gibVar.H.addListener(new shb(this, (byte) 1));
                gibVar.H.setDuration(150L);
                gibVar.H.setInterpolator(j63.f);
                gibVar.H.start();
            }
            nb8 x = gibVar.x();
            if (x != null && (aa8Var = x.F0) != null) {
                aa8Var.setAllowTouches(true);
            }
        }
        if (!gibVar.k0 && !gibVar.y && gibVar.a0 == 0.0f && ((gibVar.f0 == 0.0f || (!gibVar.g0 && !gibVar.h0)) && !gibVar.j1)) {
            return false;
        }
        gibVar.j0.onTouchEvent(motionEvent);
        return true;
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.C0.g0 = false;
    }
}
