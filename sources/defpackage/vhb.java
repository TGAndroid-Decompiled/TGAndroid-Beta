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
public final class vhb extends psa {
    public final SparseArray A0;
    public final e B0;
    public final hib C0;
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

    public vhb(hib hibVar, Context context, e eVar) {
        super(context, null);
        this.C0 = hibVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vhb.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        hib hibVar = this.C0;
        if (keyCode != 24 && keyEvent.getKeyCode() != 25) {
            if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                hibVar.p();
                return true;
            }
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        hibVar.r(keyEvent);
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
        xhb xhbVar;
        int i2;
        s99 s99Var;
        hib hibVar = this.C0;
        float[] fArr = hibVar.p0;
        ob8 currentPeerView = hibVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            xa8 xa8Var = currentPeerView.E0;
            if (xa8Var.W.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!xa8Var.W.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        if (hibVar.p1 && currentPeerView != null && (s99Var = currentPeerView.l3) != null) {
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
            Rect rect = pl.Q;
            s99Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.Y0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            s99Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            z = false;
        } else {
            hibVar.k0 = false;
            pl.r(hibVar.b1);
            float f3 = hibVar.Y;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                hibVar.H = ofFloat;
                ofFloat.addUpdateListener(new shb(this, (byte) 0));
                hibVar.H.addListener(new thb(this, (byte) 0));
                hibVar.H.setDuration(250L);
                hibVar.H.setInterpolator(k63.f);
                hibVar.H.start();
            }
            if (hibVar.W >= 0.3f) {
                hibVar.o(true);
            }
            hibVar.O(false);
            hibVar.P(false);
            z = true;
        }
        if (motionEvent.getAction() == 0) {
            hibVar.b0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.s0;
                tfb tfbVar = currentPeerView.w0;
                ta8 ta8Var = currentPeerView.W0;
                gk5 gk5Var = currentPeerView.z0;
                if (gk5Var != null && gk5Var.W && tfbVar != null) {
                    if (!gk5Var.D0.contains(motionEvent.getX() - (currentPeerView.z0.getX() + (ta8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.z0.getY() + (ta8Var.getY() + currentPeerView.getY()))) && !currentPeerView.B0(tfbVar, motionEvent)) {
                        currentPeerView.z0.f(true);
                    }
                }
                gk5 gk5Var2 = currentPeerView.A0;
                if (gk5Var2 != null && gk5Var2.W && b6Var != null && !gk5Var2.D0.contains(motionEvent.getX() - (currentPeerView.A0.getX() + (ta8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.A0.getY() + (ta8Var.getY() + currentPeerView.getY()))) && !currentPeerView.B0(b6Var, motionEvent)) {
                    currentPeerView.A0.f(true);
                }
            }
            hibVar.o0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        if (!hibVar.y && !hibVar.H0 && !hibVar.I0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = (hibVar.f0 > 0.0f ? 1 : (hibVar.f0 == 0.0f ? 0 : -1));
        SparseArray sparseArray = this.A0;
        if (i3 == 0 && !hibVar.k0 && hibVar.o0.G0 == 1 && motionEvent.getAction() == 2 && z2 && (((((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0)) != 0.0f && (((i2 = (xhbVar = hibVar.o0).J0) == 0 && xhbVar.L0 == 0.0f && floatValue < 0.0f) || (i2 == xhbVar.getAdapter().b() - 1 && xhbVar.L0 == 0.0f && i > 0))) || hibVar.Y != 0.0f)) {
            float f4 = hibVar.Y;
            if (f4 == 0.0f) {
                hibVar.Z = -floatValue;
            }
            if ((floatValue < 0.0f && hibVar.Z > 0.0f) || (i > 0 && hibVar.Z < 0.0f)) {
                floatValue *= 0.2f;
            }
            hibVar.Y = f4 - floatValue;
            hibVar.V();
            float f5 = hibVar.Y;
            if ((f5 > 0.0f && hibVar.Z < 0.0f) || (f5 < 0.0f && hibVar.Z > 0.0f)) {
                hibVar.Y = 0.0f;
            }
            z3 = true;
        } else {
            z3 = false;
        }
        if (currentPeerView != null && hibVar.f0 == 0.0f && !hibVar.k0 && !hibVar.L0 && !hibVar.I0 && hibVar.o0.G0 != 1) {
            pl.r1(currentPeerView.W0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            ob8 currentPeerView2 = hibVar.o0.getCurrentPeerView();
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
                if (hibVar.f0 != 0.0f && !hibVar.g1 && hibVar.q0 < pl.M(20.0f)) {
                    if (hibVar.x.f > 0.5f) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    hibVar.k(z4);
                }
                ob8 x2 = hibVar.x();
                if (x2 != null) {
                    x2.E0.w0 = false;
                }
            }
            if (z && !hibVar.b0) {
                hibVar.h();
            }
            if (!dispatchTouchEvent && (!hib.x1 || !hibVar.r0)) {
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
        hib hibVar = this.C0;
        if (hibVar.b && !hibVar.c) {
            e eVar = this.B0;
            pl.X2(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(2131296353, new uhb(this));
        es7.f(hibVar.h).b(hibVar, es7.A5);
        es7.f(hibVar.h).b(hibVar, es7.y5);
        es7.f(hibVar.h).b(hibVar, es7.d1);
        es7.f(hibVar.h).b(hibVar, es7.c1);
        es7.f(hibVar.h).b(hibVar, es7.z5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
        hib hibVar = this.C0;
        es7.f(hibVar.h).n(hibVar, es7.A5);
        es7.f(hibVar.h).n(hibVar, es7.y5);
        es7.f(hibVar.h).n(hibVar, es7.d1);
        es7.f(hibVar.h).n(hibVar, es7.c1);
        es7.f(hibVar.h).n(hibVar, es7.z5);
    }

    @Override
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vhb.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        hib hibVar = this.C0;
        ((FrameLayout.LayoutParams) hibVar.d1.getLayoutParams()).topMargin = pl.m - pl.M(2.0f);
        hibVar.d1.getLayoutParams().height = pl.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ba8 ba8Var;
        int action = motionEvent.getAction();
        hib hibVar = this.C0;
        if (action == 1 || motionEvent.getAction() == 3) {
            hibVar.k0 = false;
            hibVar.O(false);
            if (hibVar.W >= 1.0f) {
                hibVar.o(true);
            } else if (!hibVar.H0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(hibVar.X, 0.0f);
                hibVar.H = ofFloat;
                ofFloat.addUpdateListener(new shb(this, (byte) 1));
                hibVar.H.addListener(new thb(this, (byte) 1));
                hibVar.H.setDuration(150L);
                hibVar.H.setInterpolator(k63.f);
                hibVar.H.start();
            }
            ob8 x = hibVar.x();
            if (x != null && (ba8Var = x.F0) != null) {
                ba8Var.setAllowTouches(true);
            }
        }
        if (!hibVar.k0 && !hibVar.y && hibVar.a0 == 0.0f && ((hibVar.f0 == 0.0f || (!hibVar.g0 && !hibVar.h0)) && !hibVar.j1)) {
            return false;
        }
        hibVar.j0.onTouchEvent(motionEvent);
        return true;
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.C0.g0 = false;
    }
}
