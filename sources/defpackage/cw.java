package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import java.util.ArrayList;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.PhotoViewer;
public final class cw extends oo9 {
    public final byte i3;
    public final Object j3;

    public cw(j94 j94Var, Context context, h94 h94Var) {
        super(context, null);
        this.i3 = (byte) 16;
        this.j3 = j94Var;
        setNestedScrollingEnabled(true);
        setSelectorRadius(an.M(4.0f));
        qsd.l(this, 20, ord.c6, this.r2);
        setTag(9);
        setItemAnimator(null);
        setLayoutAnimation(null);
        yt ytVar = new yt((byte) 6);
        ytVar.i1(0);
        setLayoutManager(ytVar);
        setAdapter(h94Var);
    }

    @Override
    public final boolean C1(View view) {
        switch (this.i3) {
            case 21:
                if ((view instanceof tp4) && ((tp4) view).getDraggingProgress() > 0.0f) {
                    return false;
                }
                return true;
            default:
                return super.C1(view);
        }
    }

    @Override
    public final boolean L0(float f) {
        int i;
        int i2;
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 8:
                t42 t42Var = ((g62) obj).d;
                int M = an.M(30.0f) + t42Var.i3.b[0];
                if (!t42Var.o1) {
                    i = t42Var.W.c;
                } else {
                    i = 0;
                }
                if (f >= M + i) {
                    return true;
                }
                return false;
            case 11:
                t42 t42Var2 = ((ta2) obj).d;
                int M2 = an.M(30.0f) + t42Var2.i3.b[0];
                if (!t42Var2.o1) {
                    i2 = t42Var2.W.c;
                } else {
                    i2 = 0;
                }
                if (f >= M2 + i2) {
                    return true;
                }
                return false;
            default:
                return super.L0(f);
        }
    }

    @Override
    public final boolean M0(View view) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 3:
                if (view == ((x91) obj).a0) {
                    return false;
                }
                return true;
            case 18:
                so4 so4Var = (so4) obj;
                if (!so4Var.isEnabled() || !so4Var.N.b()) {
                    return false;
                }
                return true;
            default:
                return super.M0(view);
        }
    }

    @Override
    public final boolean O0(View view, float f, float f2) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 2:
                return ((e11) obj).A0(view, f, f2);
            case 18:
                if (((so4) obj).n) {
                    int M = an.M(6.0f);
                    RectF rectF = ((qo4) view).f;
                    float f3 = M;
                    if (rectF.left - f3 < f && rectF.right + f3 > f) {
                        return false;
                    }
                }
                return true;
            default:
                return super.O0(view, f, f2);
        }
    }

    @Override
    public final Integer d1(int i) {
        rn4 rn4Var;
        byte b = this.i3;
        Object obj = this.j3;
        krd krdVar = this.r2;
        switch (b) {
            case 14:
                if (i == DataSettingsActivity.j0((DataSettingsActivity) obj)) {
                    return Integer.valueOf(ord.q1(0.1f, ord.u0(ord.j7, krdVar)));
                }
                return Integer.valueOf(ord.u0(ord.c6, krdVar));
            case 17:
                ArrayList arrayList = ((zn4) obj).T;
                if (i >= 0 && i < arrayList.size()) {
                    rn4Var = (rn4) arrayList.get(i);
                } else {
                    rn4Var = null;
                }
                if (rn4Var != null && rn4Var.l) {
                    return Integer.valueOf(ord.q1(0.12f, ord.u0(ord.j7, krdVar)));
                }
                return Integer.valueOf(ord.u0(ord.c6, krdVar));
            case 25:
                return 0;
            default:
                return super.d1(i);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        me meVar;
        pp9 N;
        byte b = this.i3;
        boolean z = true;
        Object obj = this.j3;
        switch (b) {
            case 9:
                if (motionEvent.getActionMasked() == 0) {
                    a82 a82Var = (a82) obj;
                    if (motionEvent.getY() < a82Var.N0 && (meVar = a82Var.h0) != null && meVar.getVisibility() == 0 && (N = N(0)) != null && motionEvent.getY() >= an.M(32.0f) + Math.max(0, N.a.getTop())) {
                        return false;
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 22:
                if (((c35) obj).O) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 23:
                d65 d65Var = (d65) obj;
                if (motionEvent.getActionMasked() == 0) {
                    if (motionEvent.getY() >= d65Var.B0() + d65Var.O1) {
                        z = false;
                    }
                    d65Var.Q1 = z;
                    ValueAnimator valueAnimator = d65Var.S1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                if (((tl8) obj).j0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 26:
                if (motionEvent.getActionMasked() == 0 && motionEvent.getY() < ((xp6) obj).e0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 29:
                vl9 vl9Var = (vl9) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (motionEvent.getAction() == 1 && vl9Var.getPullingLeftProgress() > 0.95f) {
                        vl9Var.o();
                    } else if (vl9Var.F0 != 0.0f) {
                        ValueAnimator valueAnimator2 = vl9Var.C0;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(vl9Var.F0, 0.0f);
                        vl9Var.C0 = ofFloat;
                        ofFloat.addUpdateListener(new d79(vl9Var, (byte) 11));
                        vl9Var.C0.setDuration(150L);
                        vl9Var.C0.start();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r11, android.view.View r12, long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void invalidate() {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 13:
                super.invalidate();
                View view = ((hk2) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 25:
                super.invalidate();
                ((tl8) obj).invalidate();
                return;
            case 28:
                super.invalidate();
                hk8 hk8Var = ((xk8) obj).J;
                if (hk8Var != null) {
                    hk8Var.run();
                    return;
                }
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.i3) {
            case 6:
                super.onAttachedToWindow();
                oq7 oq7Var = ((rx1) this.j3).f4;
                if (oq7Var != null) {
                    e38.f(oq7Var.r).b(oq7Var, 336);
                    return;
                }
                return;
            default:
                super.onAttachedToWindow();
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.i3) {
            case 6:
                super.onDetachedFromWindow();
                oq7 oq7Var = ((rx1) this.j3).f4;
                if (oq7Var != null) {
                    an.r(oq7Var.I);
                    e38.f(oq7Var.r).n(oq7Var, 336);
                    return;
                }
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        byte b = this.i3;
        boolean z = false;
        Object obj = this.j3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() == 0 && motionEvent.getY() < ((r52) obj).d.i3.b[0] - an.M(80.0f)) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 10:
                if (((o92) obj).b0 != null) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 12:
                if (((uh2) obj).L) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 15:
                h34 h34Var = (h34) obj;
                boolean h = h13.e().h(motionEvent, h34Var.b, h34Var.f, this.r2);
                if (super.onInterceptTouchEvent(motionEvent) || h) {
                    return true;
                }
                return false;
            case 16:
                if (getParent() != null && getParent().getParent() != null) {
                    ViewParent parent = getParent().getParent();
                    if (canScrollHorizontally(-1) || canScrollHorizontally(1)) {
                        z = true;
                    }
                    parent.requestDisallowInterceptTouchEvent(z);
                    ((j94) obj).h.requestDisallowInterceptTouchEvent(true);
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 22:
                if (((c35) obj).O) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        vh7 vh7Var;
        byte b = this.i3;
        int i6 = 0;
        Object obj = this.j3;
        switch (b) {
            case 2:
                ((e11) obj).z0();
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 5:
                ui1 ui1Var = (ui1) obj;
                if (ui1Var.w != null && ui1Var.y != null && (i5 = ui1Var.R0) >= 0) {
                    if (ui1Var.Q0 != 0) {
                        while (true) {
                            ri1 ri1Var = ui1Var.I;
                            if (i6 < ri1Var.d) {
                                if (i6 >= ri1Var.f && i6 < ri1Var.h) {
                                    ArrayList arrayList = ri1Var.n.t0;
                                    vh7Var = (vh7) arrayList.get((arrayList.size() - (i6 - ri1Var.f)) - 1);
                                } else {
                                    vh7Var = null;
                                }
                                if (vh7Var != null && vh7Var.T == ui1Var.Q0) {
                                    i5 = i6;
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                    ui1Var.y.h1(i5, ui1Var.S0, true);
                    ui1Var.R0 = -1;
                    ui1Var.Q0 = 0L;
                }
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 7:
                super.onLayout(z, i, i2, i3, i4);
                PhotoViewer.s0().s();
                return;
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                a82 a82Var = (a82) obj;
                a82Var.A0();
                a82Var.x0();
                return;
            case 23:
                super.onLayout(z, i, i2, i3, i4);
                d65 d65Var = (d65) obj;
                ValueAnimator valueAnimator = d65Var.J1;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    G1();
                }
                d65Var.G0();
                return;
            case 27:
                ri7 ri7Var = (ri7) obj;
                int i7 = ri7Var.a;
                if (ri7Var.O) {
                    if (i7 != 0) {
                        B0(0);
                    }
                    ri7Var.O = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                ri7Var.j();
                cw cwVar = ri7Var.f;
                if (ri7Var.b0) {
                    if (cwVar.computeVerticalScrollRange() > cwVar.computeVerticalScrollExtent()) {
                        ri7Var.postDelayed(new ii7(ri7Var, (byte) 0), 0L);
                    }
                    ri7Var.b0 = false;
                }
                if (ri7Var.R && i7 == 0) {
                    int i8 = ri7Var.P;
                    int i9 = ri7Var.Q;
                    ri7Var.R = false;
                    post(new av(this, i8, i9, (byte) 11));
                    return;
                }
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.i3) {
            case 25:
                int size = View.MeasureSpec.getSize(i);
                View.MeasureSpec.getSize(i2);
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, View.MeasureSpec.getMode(i2)));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.i3) {
            case 23:
                super.onSizeChanged(i, i2, i3, i4);
                for (int i5 = 0; i5 < getChildCount(); i5++) {
                    if (getChildAt(i5) instanceof y55) {
                        getChildAt(i5).forceLayout();
                    }
                }
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() == 0 && motionEvent.getY() < ((r52) obj).d.i3.b[0] - an.M(80.0f)) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 10:
                if (((o92) obj).b0 != null) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 12:
                if (((uh2) obj).L) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 21:
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    an.i3(new bp4(this, (byte) 1), 250L);
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void p0(int i) {
        switch (this.i3) {
            case 27:
                if (i == 0) {
                    ((ri7) this.j3).e.U();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void q0(int i) {
        boolean z;
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 10:
                o92 o92Var = (o92) obj;
                o92Var.invalidate();
                o92Var.d.q1(o92Var, i);
                n92 n92Var = o92Var.P;
                boolean z2 = true;
                int i2 = 0;
                if (n92Var.y == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    boolean[] d = n92Var.d();
                    if (d.length == n92Var.y.length) {
                        while (true) {
                            if (i2 < d.length) {
                                if (d[i2] == n92Var.y[i2]) {
                                    i2++;
                                }
                            } else {
                                z2 = z;
                            }
                        }
                    }
                    z = z2;
                } else {
                    n92Var.y = n92Var.d();
                }
                if (z) {
                    n92Var.invalidate();
                    return;
                }
                return;
            case 11:
                return;
            case 27:
                ((ri7) obj).e.F();
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean requestFocus(int i, Rect rect) {
        switch (this.i3) {
            case 17:
                return false;
            default:
                return super.requestFocus(i, rect);
        }
    }

    @Override
    public final void requestLayout() {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 0:
                if (!((jw) obj).r) {
                    super.requestLayout();
                    return;
                }
                return;
            case 20:
                if (!((qp4) obj).r1) {
                    super.requestLayout();
                    return;
                }
                return;
            default:
                super.requestLayout();
                return;
        }
    }

    @Override
    public final void setAlpha(float f) {
        switch (this.i3) {
            case 18:
                super.setAlpha(f);
                ((so4) this.j3).invalidate();
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    private final void I1(int i) {
    }

    public cw(Object obj, Context context, krd krdVar, byte b) {
        super(context, krdVar);
        this.i3 = b;
        this.j3 = obj;
    }

    public cw(byte b, Context context, Object obj) {
        super(context, null);
        this.i3 = b;
        this.j3 = obj;
    }
}
