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
public final class ikb extends bva {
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
    public final ukb i0;

    public ikb(ukb ukbVar, Context context, e eVar) {
        super(context, null);
        this.i0 = ukbVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ikb.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        ukb ukbVar = this.i0;
        if (keyCode != 24 && keyEvent.getKeyCode() != 25) {
            if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                ukbVar.p();
                return true;
            }
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        ukbVar.r(keyEvent);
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
        kkb kkbVar;
        int i2;
        ec9 ec9Var;
        ukb ukbVar = this.i0;
        float[] fArr = ukbVar.p0;
        zd8 currentPeerView = ukbVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            jd8 jd8Var = currentPeerView.k0;
            if (jd8Var.W.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!jd8Var.W.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        if (ukbVar.p1 && currentPeerView != null && (ec9Var = currentPeerView.R2) != null) {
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
            Rect rect = am.Q;
            ec9Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.Q0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            ec9Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            z = false;
        } else {
            ukbVar.k0 = false;
            am.r(ukbVar.b1);
            float f3 = ukbVar.Y;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                ukbVar.H = ofFloat;
                ofFloat.addUpdateListener(new fkb(this, (byte) 0));
                ukbVar.H.addListener(new gkb(this, (byte) 0));
                ukbVar.H.setDuration(250L);
                ukbVar.H.setInterpolator(r63.f);
                ukbVar.H.start();
            }
            if (ukbVar.W >= 0.3f) {
                ukbVar.o(true);
            }
            ukbVar.O(false);
            ukbVar.P(false);
            z = true;
        }
        if (motionEvent.getAction() == 0) {
            ukbVar.b0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.V;
                fib fibVar = currentPeerView.c0;
                fd8 fd8Var = currentPeerView.C0;
                xl5 xl5Var = currentPeerView.f0;
                if (xl5Var != null && xl5Var.W && fibVar != null) {
                    if (!xl5Var.D0.contains(motionEvent.getX() - (currentPeerView.f0.getX() + (fd8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.f0.getY() + (fd8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(fibVar, motionEvent)) {
                        currentPeerView.f0.f(true);
                    }
                }
                xl5 xl5Var2 = currentPeerView.g0;
                if (xl5Var2 != null && xl5Var2.W && b6Var != null && !xl5Var2.D0.contains(motionEvent.getX() - (currentPeerView.g0.getX() + (fd8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.g0.getY() + (fd8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(b6Var, motionEvent)) {
                    currentPeerView.g0.f(true);
                }
            }
            ukbVar.o0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        if (!ukbVar.y && !ukbVar.H0 && !ukbVar.I0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = (ukbVar.f0 > 0.0f ? 1 : (ukbVar.f0 == 0.0f ? 0 : -1));
        SparseArray sparseArray = this.g0;
        if (i3 == 0 && !ukbVar.k0 && ukbVar.o0.G0 == 1 && motionEvent.getAction() == 2 && z2 && (((((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0)) != 0.0f && (((i2 = (kkbVar = ukbVar.o0).J0) == 0 && kkbVar.L0 == 0.0f && floatValue < 0.0f) || (i2 == kkbVar.getAdapter().b() - 1 && kkbVar.L0 == 0.0f && i > 0))) || ukbVar.Y != 0.0f)) {
            float f4 = ukbVar.Y;
            if (f4 == 0.0f) {
                ukbVar.Z = -floatValue;
            }
            if ((floatValue < 0.0f && ukbVar.Z > 0.0f) || (i > 0 && ukbVar.Z < 0.0f)) {
                floatValue *= 0.2f;
            }
            ukbVar.Y = f4 - floatValue;
            ukbVar.V();
            float f5 = ukbVar.Y;
            if ((f5 > 0.0f && ukbVar.Z < 0.0f) || (f5 < 0.0f && ukbVar.Z > 0.0f)) {
                ukbVar.Y = 0.0f;
            }
            z3 = true;
        } else {
            z3 = false;
        }
        if (currentPeerView != null && ukbVar.f0 == 0.0f && !ukbVar.k0 && !ukbVar.L0 && !ukbVar.I0 && ukbVar.o0.G0 != 1) {
            am.s1(currentPeerView.C0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            zd8 currentPeerView2 = ukbVar.o0.getCurrentPeerView();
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
                if (ukbVar.f0 != 0.0f && !ukbVar.g1 && ukbVar.q0 < am.M(20.0f)) {
                    if (ukbVar.x.f > 0.5f) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    ukbVar.k(z4);
                }
                zd8 w = ukbVar.w();
                if (w != null) {
                    w.k0.w0 = false;
                }
            }
            if (z && !ukbVar.b0) {
                ukbVar.h();
            }
            if (!dispatchTouchEvent && (!ukb.x1 || !ukbVar.r0)) {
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
        ukb ukbVar = this.i0;
        if (ukbVar.b && !ukbVar.c) {
            e eVar = this.h0;
            am.Y2(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(2131296353, new hkb(this));
        ru7.f(ukbVar.h).b(ukbVar, ru7.C5);
        ru7.f(ukbVar.h).b(ukbVar, ru7.A5);
        ru7.f(ukbVar.h).b(ukbVar, ru7.f1);
        ru7.f(ukbVar.h).b(ukbVar, ru7.e1);
        ru7.f(ukbVar.h).b(ukbVar, ru7.B5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
        ukb ukbVar = this.i0;
        ru7.f(ukbVar.h).n(ukbVar, ru7.C5);
        ru7.f(ukbVar.h).n(ukbVar, ru7.A5);
        ru7.f(ukbVar.h).n(ukbVar, ru7.f1);
        ru7.f(ukbVar.h).n(ukbVar, ru7.e1);
        ru7.f(ukbVar.h).n(ukbVar, ru7.B5);
    }

    @Override
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ikb.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ukb ukbVar = this.i0;
        ((FrameLayout.LayoutParams) ukbVar.d1.getLayoutParams()).topMargin = am.m - am.M(2.0f);
        ukbVar.d1.getLayoutParams().height = am.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        nc8 nc8Var;
        int action = motionEvent.getAction();
        ukb ukbVar = this.i0;
        if (action == 1 || motionEvent.getAction() == 3) {
            ukbVar.k0 = false;
            ukbVar.O(false);
            if (ukbVar.W >= 1.0f) {
                ukbVar.o(true);
            } else if (!ukbVar.H0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(ukbVar.X, 0.0f);
                ukbVar.H = ofFloat;
                ofFloat.addUpdateListener(new fkb(this, (byte) 1));
                ukbVar.H.addListener(new gkb(this, (byte) 1));
                ukbVar.H.setDuration(150L);
                ukbVar.H.setInterpolator(r63.f);
                ukbVar.H.start();
            }
            zd8 w = ukbVar.w();
            if (w != null && (nc8Var = w.l0) != null) {
                nc8Var.setAllowTouches(true);
            }
        }
        if (!ukbVar.k0 && !ukbVar.y && ukbVar.a0 == 0.0f && ((ukbVar.f0 == 0.0f || (!ukbVar.g0 && !ukbVar.h0)) && !ukbVar.j1)) {
            return false;
        }
        ukbVar.j0.onTouchEvent(motionEvent);
        return true;
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.i0.g0 = false;
    }
}
