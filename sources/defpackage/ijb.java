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
public final class ijb extends bua {
    public final SparseArray A0;
    public final e B0;
    public final ujb C0;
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

    public ijb(ujb ujbVar, Context context, e eVar) {
        super(context, null);
        this.C0 = ujbVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ijb.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        ujb ujbVar = this.C0;
        if (keyCode != 24 && keyEvent.getKeyCode() != 25) {
            if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                ujbVar.p();
                return true;
            }
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        ujbVar.r(keyEvent);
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
        kjb kjbVar;
        int i2;
        za9 za9Var;
        ujb ujbVar = this.C0;
        float[] fArr = ujbVar.p0;
        wc8 currentPeerView = ujbVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            hc8 hc8Var = currentPeerView.E0;
            if (hc8Var.W.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!hc8Var.W.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        if (ujbVar.p1 && currentPeerView != null && (za9Var = currentPeerView.l3) != null) {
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
            za9Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.Y0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            za9Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            z = false;
        } else {
            ujbVar.k0 = false;
            pl.r(ujbVar.b1);
            float f3 = ujbVar.Y;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                ujbVar.H = ofFloat;
                ofFloat.addUpdateListener(new fjb(this, (byte) 0));
                ujbVar.H.addListener(new gjb(this, (byte) 0));
                ujbVar.H.setDuration(250L);
                ujbVar.H.setInterpolator(j63.f);
                ujbVar.H.start();
            }
            if (ujbVar.W >= 0.3f) {
                ujbVar.o(true);
            }
            ujbVar.O(false);
            ujbVar.P(false);
            z = true;
        }
        if (motionEvent.getAction() == 0) {
            ujbVar.b0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.s0;
                ghb ghbVar = currentPeerView.w0;
                dc8 dc8Var = currentPeerView.W0;
                ok5 ok5Var = currentPeerView.z0;
                if (ok5Var != null && ok5Var.W && ghbVar != null) {
                    if (!ok5Var.D0.contains(motionEvent.getX() - (currentPeerView.z0.getX() + (dc8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.z0.getY() + (dc8Var.getY() + currentPeerView.getY()))) && !currentPeerView.B0(ghbVar, motionEvent)) {
                        currentPeerView.z0.f(true);
                    }
                }
                ok5 ok5Var2 = currentPeerView.A0;
                if (ok5Var2 != null && ok5Var2.W && b6Var != null && !ok5Var2.D0.contains(motionEvent.getX() - (currentPeerView.A0.getX() + (dc8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.A0.getY() + (dc8Var.getY() + currentPeerView.getY()))) && !currentPeerView.B0(b6Var, motionEvent)) {
                    currentPeerView.A0.f(true);
                }
            }
            ujbVar.o0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        if (!ujbVar.y && !ujbVar.H0 && !ujbVar.I0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = (ujbVar.f0 > 0.0f ? 1 : (ujbVar.f0 == 0.0f ? 0 : -1));
        SparseArray sparseArray = this.A0;
        if (i3 == 0 && !ujbVar.k0 && ujbVar.o0.G0 == 1 && motionEvent.getAction() == 2 && z2 && (((((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0)) != 0.0f && (((i2 = (kjbVar = ujbVar.o0).J0) == 0 && kjbVar.L0 == 0.0f && floatValue < 0.0f) || (i2 == kjbVar.getAdapter().b() - 1 && kjbVar.L0 == 0.0f && i > 0))) || ujbVar.Y != 0.0f)) {
            float f4 = ujbVar.Y;
            if (f4 == 0.0f) {
                ujbVar.Z = -floatValue;
            }
            if ((floatValue < 0.0f && ujbVar.Z > 0.0f) || (i > 0 && ujbVar.Z < 0.0f)) {
                floatValue *= 0.2f;
            }
            ujbVar.Y = f4 - floatValue;
            ujbVar.V();
            float f5 = ujbVar.Y;
            if ((f5 > 0.0f && ujbVar.Z < 0.0f) || (f5 < 0.0f && ujbVar.Z > 0.0f)) {
                ujbVar.Y = 0.0f;
            }
            z3 = true;
        } else {
            z3 = false;
        }
        if (currentPeerView != null && ujbVar.f0 == 0.0f && !ujbVar.k0 && !ujbVar.L0 && !ujbVar.I0 && ujbVar.o0.G0 != 1) {
            pl.r1(currentPeerView.W0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            wc8 currentPeerView2 = ujbVar.o0.getCurrentPeerView();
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
                if (ujbVar.f0 != 0.0f && !ujbVar.g1 && ujbVar.q0 < pl.M(20.0f)) {
                    if (ujbVar.x.f > 0.5f) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    ujbVar.k(z4);
                }
                wc8 x2 = ujbVar.x();
                if (x2 != null) {
                    x2.E0.w0 = false;
                }
            }
            if (z && !ujbVar.b0) {
                ujbVar.i();
            }
            if (!dispatchTouchEvent && (!ujb.x1 || !ujbVar.r0)) {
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
        ujb ujbVar = this.C0;
        if (ujbVar.b && !ujbVar.c) {
            e eVar = this.B0;
            pl.X2(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(2131296353, new hjb(this));
        rt7.f(ujbVar.h).b(ujbVar, rt7.C5);
        rt7.f(ujbVar.h).b(ujbVar, rt7.A5);
        rt7.f(ujbVar.h).b(ujbVar, rt7.f1);
        rt7.f(ujbVar.h).b(ujbVar, rt7.e1);
        rt7.f(ujbVar.h).b(ujbVar, rt7.B5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
        ujb ujbVar = this.C0;
        rt7.f(ujbVar.h).n(ujbVar, rt7.C5);
        rt7.f(ujbVar.h).n(ujbVar, rt7.A5);
        rt7.f(ujbVar.h).n(ujbVar, rt7.f1);
        rt7.f(ujbVar.h).n(ujbVar, rt7.e1);
        rt7.f(ujbVar.h).n(ujbVar, rt7.B5);
    }

    @Override
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ijb.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ujb ujbVar = this.C0;
        ((FrameLayout.LayoutParams) ujbVar.d1.getLayoutParams()).topMargin = pl.m - pl.M(2.0f);
        ujbVar.d1.getLayoutParams().height = pl.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        kb8 kb8Var;
        int action = motionEvent.getAction();
        ujb ujbVar = this.C0;
        if (action == 1 || motionEvent.getAction() == 3) {
            ujbVar.k0 = false;
            ujbVar.O(false);
            if (ujbVar.W >= 1.0f) {
                ujbVar.o(true);
            } else if (!ujbVar.H0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(ujbVar.X, 0.0f);
                ujbVar.H = ofFloat;
                ofFloat.addUpdateListener(new fjb(this, (byte) 1));
                ujbVar.H.addListener(new gjb(this, (byte) 1));
                ujbVar.H.setDuration(150L);
                ujbVar.H.setInterpolator(j63.f);
                ujbVar.H.start();
            }
            wc8 x = ujbVar.x();
            if (x != null && (kb8Var = x.F0) != null) {
                kb8Var.setAllowTouches(true);
            }
        }
        if (!ujbVar.k0 && !ujbVar.y && ujbVar.a0 == 0.0f && ((ujbVar.f0 == 0.0f || (!ujbVar.g0 && !ujbVar.h0)) && !ujbVar.j1)) {
            return false;
        }
        ujbVar.j0.onTouchEvent(motionEvent);
        return true;
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.C0.g0 = false;
    }
}
