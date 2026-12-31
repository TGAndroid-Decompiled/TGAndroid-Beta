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
public final class teb extends cqa {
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
    public final efb m0;

    public teb(efb efbVar, Context context, e eVar) {
        super(context, null);
        this.m0 = efbVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.teb.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        efb efbVar = this.m0;
        if (keyCode != 24 && keyEvent.getKeyCode() != 25) {
            if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                efbVar.p();
                return true;
            }
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        efbVar.r(keyEvent);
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
        veb vebVar;
        int i2;
        c99 c99Var;
        efb efbVar = this.m0;
        float[] fArr = efbVar.s0;
        xb8 currentPeerView = efbVar.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            ib8 ib8Var = currentPeerView.o0;
            if (ib8Var.c0.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!ib8Var.c0.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        if (efbVar.s1 && currentPeerView != null && (c99Var = currentPeerView.V2) != null) {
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
            Rect rect = pm.Q;
            c99Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.Q0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            c99Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            z = false;
        } else {
            efbVar.n0 = false;
            pm.r(efbVar.e1);
            float f3 = efbVar.b0;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                efbVar.K = ofFloat;
                ofFloat.addUpdateListener(new qeb(this, (byte) 0));
                efbVar.K.addListener(new reb(this, (byte) 0));
                efbVar.K.setDuration(250L);
                efbVar.K.setInterpolator(t43.f);
                efbVar.K.start();
            }
            if (efbVar.Z >= 0.3f) {
                efbVar.o(true);
            }
            efbVar.O(false);
            efbVar.P(false);
            z = true;
        }
        if (motionEvent.getAction() == 0) {
            efbVar.e0 = false;
            if (currentPeerView != null) {
                c6 c6Var = currentPeerView.c0;
                ucb ucbVar = currentPeerView.g0;
                eb8 eb8Var = currentPeerView.G0;
                wj5 wj5Var = currentPeerView.j0;
                if (wj5Var != null && wj5Var.c0 && ucbVar != null) {
                    if (!wj5Var.G0.contains(motionEvent.getX() - (currentPeerView.j0.getX() + (eb8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.j0.getY() + (eb8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(ucbVar, motionEvent)) {
                        currentPeerView.j0.f(true);
                    }
                }
                wj5 wj5Var2 = currentPeerView.k0;
                if (wj5Var2 != null && wj5Var2.c0 && c6Var != null && !wj5Var2.G0.contains(motionEvent.getX() - (currentPeerView.k0.getX() + (eb8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.k0.getY() + (eb8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(c6Var, motionEvent)) {
                    currentPeerView.k0.f(true);
                }
            }
            efbVar.r0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        if (!efbVar.y && !efbVar.K0 && !efbVar.L0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = (efbVar.i0 > 0.0f ? 1 : (efbVar.i0 == 0.0f ? 0 : -1));
        SparseArray sparseArray = this.k0;
        if (i3 == 0 && !efbVar.n0 && efbVar.r0.J0 == 1 && motionEvent.getAction() == 2 && z2 && (((((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0)) != 0.0f && (((i2 = (vebVar = efbVar.r0).M0) == 0 && vebVar.O0 == 0.0f && floatValue < 0.0f) || (i2 == vebVar.getAdapter().b() - 1 && vebVar.O0 == 0.0f && i > 0))) || efbVar.b0 != 0.0f)) {
            float f4 = efbVar.b0;
            if (f4 == 0.0f) {
                efbVar.c0 = -floatValue;
            }
            if ((floatValue < 0.0f && efbVar.c0 > 0.0f) || (i > 0 && efbVar.c0 < 0.0f)) {
                floatValue *= 0.2f;
            }
            efbVar.b0 = f4 - floatValue;
            efbVar.V();
            float f5 = efbVar.b0;
            if ((f5 > 0.0f && efbVar.c0 < 0.0f) || (f5 < 0.0f && efbVar.c0 > 0.0f)) {
                efbVar.b0 = 0.0f;
            }
            z3 = true;
        } else {
            z3 = false;
        }
        if (currentPeerView != null && efbVar.i0 == 0.0f && !efbVar.n0 && !efbVar.O0 && !efbVar.L0 && efbVar.r0.J0 != 1) {
            pm.t1(currentPeerView.G0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            xb8 currentPeerView2 = efbVar.r0.getCurrentPeerView();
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
                if (efbVar.i0 != 0.0f && !efbVar.j1 && efbVar.t0 < pm.M(20.0f)) {
                    if (efbVar.x.f > 0.5f) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    efbVar.k(z4);
                }
                xb8 x2 = efbVar.x();
                if (x2 != null) {
                    x2.o0.z0 = false;
                }
            }
            if (z && !efbVar.e0) {
                efbVar.i();
            }
            if (!dispatchTouchEvent && (!efb.A1 || !efbVar.u0)) {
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
        efb efbVar = this.m0;
        if (efbVar.b && !efbVar.c) {
            e eVar = this.l0;
            pm.a3(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(2131296353, new seb(this));
        ws7.f(efbVar.h).b(efbVar, ws7.G5);
        ws7.f(efbVar.h).b(efbVar, ws7.E5);
        ws7.f(efbVar.h).b(efbVar, ws7.f1);
        ws7.f(efbVar.h).b(efbVar, ws7.e1);
        ws7.f(efbVar.h).b(efbVar, ws7.F5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
        efb efbVar = this.m0;
        ws7.f(efbVar.h).n(efbVar, ws7.G5);
        ws7.f(efbVar.h).n(efbVar, ws7.E5);
        ws7.f(efbVar.h).n(efbVar, ws7.f1);
        ws7.f(efbVar.h).n(efbVar, ws7.e1);
        ws7.f(efbVar.h).n(efbVar, ws7.F5);
    }

    @Override
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.teb.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        efb efbVar = this.m0;
        ((FrameLayout.LayoutParams) efbVar.g1.getLayoutParams()).topMargin = pm.m - pm.M(2.0f);
        efbVar.g1.getLayoutParams().height = pm.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ra8 ra8Var;
        int action = motionEvent.getAction();
        efb efbVar = this.m0;
        if (action == 1 || motionEvent.getAction() == 3) {
            efbVar.n0 = false;
            efbVar.O(false);
            if (efbVar.Z >= 1.0f) {
                efbVar.o(true);
            } else if (!efbVar.K0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(efbVar.a0, 0.0f);
                efbVar.K = ofFloat;
                ofFloat.addUpdateListener(new qeb(this, (byte) 1));
                efbVar.K.addListener(new reb(this, (byte) 1));
                efbVar.K.setDuration(150L);
                efbVar.K.setInterpolator(t43.f);
                efbVar.K.start();
            }
            xb8 x = efbVar.x();
            if (x != null && (ra8Var = x.p0) != null) {
                ra8Var.setAllowTouches(true);
            }
        }
        if (!efbVar.n0 && !efbVar.y && efbVar.d0 == 0.0f && ((efbVar.i0 == 0.0f || (!efbVar.j0 && !efbVar.k0)) && !efbVar.m1)) {
            return false;
        }
        efbVar.m0.onTouchEvent(motionEvent);
        return true;
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.m0.j0 = false;
    }
}
