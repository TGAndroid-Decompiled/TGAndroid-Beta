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
public final class gmb extends pwa {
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
    public final smb j0;

    public gmb(smb smbVar, Context context, e eVar) {
        super(context, null);
        this.j0 = smbVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gmb.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        smb smbVar = this.j0;
        if (keyCode != 24 && keyEvent.getKeyCode() != 25) {
            if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                smbVar.p();
                return true;
            }
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        smbVar.r(keyEvent);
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
        imb imbVar;
        int i2;
        md9 md9Var;
        smb smbVar = this.j0;
        float[] fArr = smbVar.p0;
        hf8 currentPeerView = smbVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            re8 re8Var = currentPeerView.l0;
            if (re8Var.W.w()) {
                float x = currentPeerView.getX();
                float y = ((View) currentPeerView.getParent()).getY() + currentPeerView.getY();
                motionEvent.offsetLocation(-x, -y);
                if (!re8Var.W.m(currentPeerView.getContext()).onTouchEvent(motionEvent)) {
                    motionEvent.offsetLocation(x, y);
                }
                return true;
            }
        }
        float f = 0.0f;
        if (smbVar.p1 && currentPeerView != null && (md9Var = currentPeerView.S2) != null) {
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
            md9Var.getHitRect(rect);
            rect.offset((int) f, (int) f2);
            if (motionEvent.getAction() == 0 && !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                currentPeerView.Q0(false);
                return true;
            }
            motionEvent.offsetLocation(-rect.left, -rect.top);
            md9Var.dispatchTouchEvent(motionEvent);
            return true;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            z = false;
        } else {
            smbVar.k0 = false;
            bm.r(smbVar.b1);
            float f3 = smbVar.Y;
            if (f3 != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                smbVar.H = ofFloat;
                ofFloat.addUpdateListener(new dmb(this, (byte) 0));
                smbVar.H.addListener(new emb(this, (byte) 0));
                smbVar.H.setDuration(250L);
                smbVar.H.setInterpolator(f73.f);
                smbVar.H.start();
            }
            if (smbVar.W >= 0.3f) {
                smbVar.o(true);
            }
            smbVar.O(false);
            smbVar.P(false);
            z = true;
        }
        if (motionEvent.getAction() == 0) {
            smbVar.b0 = false;
            if (currentPeerView != null) {
                b6 b6Var = currentPeerView.W;
                ekb ekbVar = currentPeerView.d0;
                ne8 ne8Var = currentPeerView.D0;
                xm5 xm5Var = currentPeerView.g0;
                if (xm5Var != null && xm5Var.W && ekbVar != null) {
                    if (!xm5Var.D0.contains(motionEvent.getX() - (currentPeerView.g0.getX() + (ne8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.g0.getY() + (ne8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(ekbVar, motionEvent)) {
                        currentPeerView.g0.f(true);
                    }
                }
                xm5 xm5Var2 = currentPeerView.h0;
                if (xm5Var2 != null && xm5Var2.W && b6Var != null && !xm5Var2.D0.contains(motionEvent.getX() - (currentPeerView.h0.getX() + (ne8Var.getX() + currentPeerView.getX())), motionEvent.getY() - (currentPeerView.h0.getY() + (ne8Var.getY() + currentPeerView.getY()))) && !currentPeerView.t0(b6Var, motionEvent)) {
                    currentPeerView.h0.f(true);
                }
            }
            smbVar.o0.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        }
        if (!smbVar.y && !smbVar.H0 && !smbVar.I0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = (smbVar.f0 > 0.0f ? 1 : (smbVar.f0 == 0.0f ? 0 : -1));
        SparseArray sparseArray = this.h0;
        if (i3 == 0 && !smbVar.k0 && smbVar.o0.G0 == 1 && motionEvent.getAction() == 2 && z2 && (((((Float) sparseArray.get(motionEvent.getPointerId(0), Float.valueOf(0.0f))).floatValue() - motionEvent.getX(0)) != 0.0f && (((i2 = (imbVar = smbVar.o0).J0) == 0 && imbVar.L0 == 0.0f && floatValue < 0.0f) || (i2 == imbVar.getAdapter().b() - 1 && imbVar.L0 == 0.0f && i > 0))) || smbVar.Y != 0.0f)) {
            float f4 = smbVar.Y;
            if (f4 == 0.0f) {
                smbVar.Z = -floatValue;
            }
            if ((floatValue < 0.0f && smbVar.Z > 0.0f) || (i > 0 && smbVar.Z < 0.0f)) {
                floatValue *= 0.2f;
            }
            smbVar.Y = f4 - floatValue;
            smbVar.V();
            float f5 = smbVar.Y;
            if ((f5 > 0.0f && smbVar.Z < 0.0f) || (f5 < 0.0f && smbVar.Z > 0.0f)) {
                smbVar.Y = 0.0f;
            }
            z3 = true;
        } else {
            z3 = false;
        }
        if (currentPeerView != null && smbVar.f0 == 0.0f && !smbVar.k0 && !smbVar.L0 && !smbVar.I0 && smbVar.o0.G0 != 1) {
            bm.s1(currentPeerView.D0, this, fArr);
            motionEvent.offsetLocation(-fArr[0], -fArr[1]);
            hf8 currentPeerView2 = smbVar.o0.getCurrentPeerView();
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
                if (smbVar.f0 != 0.0f && !smbVar.g1 && smbVar.q0 < bm.M(20.0f)) {
                    if (smbVar.x.f > 0.5f) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    smbVar.k(z4);
                }
                hf8 w = smbVar.w();
                if (w != null) {
                    w.l0.w0 = false;
                }
            }
            if (z && !smbVar.b0) {
                smbVar.i();
            }
            if (!dispatchTouchEvent && (!smb.x1 || !smbVar.r0)) {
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
        smb smbVar = this.j0;
        if (smbVar.b && !smbVar.c) {
            e eVar = this.i0;
            bm.Y2(eVar.getParentActivity(), eVar.getClassGuid());
        }
        setTag(2131296353, new fmb(this));
        uv7.f(smbVar.h).b(smbVar, uv7.C5);
        uv7.f(smbVar.h).b(smbVar, uv7.A5);
        uv7.f(smbVar.h).b(smbVar, uv7.f1);
        uv7.f(smbVar.h).b(smbVar, uv7.e1);
        uv7.f(smbVar.h).b(smbVar, uv7.B5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(2131296353, null);
        smb smbVar = this.j0;
        uv7.f(smbVar.h).n(smbVar, uv7.C5);
        uv7.f(smbVar.h).n(smbVar, uv7.A5);
        uv7.f(smbVar.h).n(smbVar, uv7.f1);
        uv7.f(smbVar.h).n(smbVar, uv7.e1);
        uv7.f(smbVar.h).n(smbVar, uv7.B5);
    }

    @Override
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gmb.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        smb smbVar = this.j0;
        ((FrameLayout.LayoutParams) smbVar.d1.getLayoutParams()).topMargin = bm.m - bm.M(2.0f);
        smbVar.d1.getLayoutParams().height = bm.M(2.0f);
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        vd8 vd8Var;
        int action = motionEvent.getAction();
        smb smbVar = this.j0;
        if (action == 1 || motionEvent.getAction() == 3) {
            smbVar.k0 = false;
            smbVar.O(false);
            if (smbVar.W >= 1.0f) {
                smbVar.o(true);
            } else if (!smbVar.H0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(smbVar.X, 0.0f);
                smbVar.H = ofFloat;
                ofFloat.addUpdateListener(new dmb(this, (byte) 1));
                smbVar.H.addListener(new emb(this, (byte) 1));
                smbVar.H.setDuration(150L);
                smbVar.H.setInterpolator(f73.f);
                smbVar.H.start();
            }
            hf8 w = smbVar.w();
            if (w != null && (vd8Var = w.m0) != null) {
                vd8Var.setAllowTouches(true);
            }
        }
        if (!smbVar.k0 && !smbVar.y && smbVar.a0 == 0.0f && ((smbVar.f0 == 0.0f || (!smbVar.g0 && !smbVar.h0)) && !smbVar.j1)) {
            return false;
        }
        smbVar.j0.onTouchEvent(motionEvent);
        return true;
    }

    @Override
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.j0.g0 = false;
    }
}
