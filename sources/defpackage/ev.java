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
public final class ev extends bn9 {
    public final byte j3;
    public final Object k3;

    public ev(i84 i84Var, Context context, g84 g84Var) {
        super(context, null);
        this.j3 = (byte) 16;
        this.k3 = i84Var;
        setNestedScrollingEnabled(true);
        setSelectorRadius(cm.M(4.0f));
        m7c.l(this, 20, j6c.c6, this.r2);
        setTag(9);
        setItemAnimator(null);
        setLayoutAnimation(null);
        zs zsVar = new zs((byte) 6);
        zsVar.i1(0);
        setLayoutManager(zsVar);
        setAdapter(g84Var);
    }

    @Override
    public final boolean B1(View view) {
        switch (this.j3) {
            case 21:
                if ((view instanceof vo4) && ((vo4) view).getDraggingProgress() > 0.0f) {
                    return false;
                }
                return true;
            default:
                return super.B1(view);
        }
    }

    @Override
    public final boolean K0(float f) {
        int i;
        int i2;
        byte b = this.j3;
        Object obj = this.k3;
        switch (b) {
            case 8:
                d42 d42Var = ((q52) obj).d;
                int M = cm.M(30.0f) + d42Var.i3.b[0];
                if (!d42Var.o1) {
                    i = d42Var.W.c;
                } else {
                    i = 0;
                }
                if (f >= M + i) {
                    return true;
                }
                return false;
            case 11:
                d42 d42Var2 = ((da2) obj).d;
                int M2 = cm.M(30.0f) + d42Var2.i3.b[0];
                if (!d42Var2.o1) {
                    i2 = d42Var2.W.c;
                } else {
                    i2 = 0;
                }
                if (f >= M2 + i2) {
                    return true;
                }
                return false;
            default:
                return super.K0(f);
        }
    }

    @Override
    public final boolean L0(View view) {
        byte b = this.j3;
        Object obj = this.k3;
        switch (b) {
            case 3:
                if (view == ((c91) obj).a0) {
                    return false;
                }
                return true;
            case 18:
                wn4 wn4Var = (wn4) obj;
                if (!wn4Var.isEnabled() || !wn4Var.N.b()) {
                    return false;
                }
                return true;
            default:
                return super.L0(view);
        }
    }

    @Override
    public final boolean N0(View view, float f, float f2) {
        byte b = this.j3;
        Object obj = this.k3;
        switch (b) {
            case 2:
                return ((k01) obj).y0(view, f, f2);
            case 18:
                if (((wn4) obj).n) {
                    int M = cm.M(6.0f);
                    RectF rectF = ((un4) view).f;
                    float f3 = M;
                    if (rectF.left - f3 < f && rectF.right + f3 > f) {
                        return false;
                    }
                }
                return true;
            default:
                return super.N0(view, f, f2);
        }
    }

    @Override
    public final Integer c1(int i) {
        tm4 tm4Var;
        byte b = this.j3;
        Object obj = this.k3;
        f6c f6cVar = this.r2;
        switch (b) {
            case 14:
                if (i == DataSettingsActivity.i0((DataSettingsActivity) obj)) {
                    return Integer.valueOf(j6c.p1(0.1f, j6c.u0(j6c.j7, f6cVar)));
                }
                return Integer.valueOf(j6c.u0(j6c.c6, f6cVar));
            case 17:
                ArrayList arrayList = ((bn4) obj).T;
                if (i >= 0 && i < arrayList.size()) {
                    tm4Var = (tm4) arrayList.get(i);
                } else {
                    tm4Var = null;
                }
                if (tm4Var != null && tm4Var.l) {
                    return Integer.valueOf(j6c.p1(0.12f, j6c.u0(j6c.j7, f6cVar)));
                }
                return Integer.valueOf(j6c.u0(j6c.c6, f6cVar));
            case 25:
                return 0;
            default:
                return super.c1(i);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ev.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ld ldVar;
        co9 N;
        byte b = this.j3;
        boolean z = true;
        Object obj = this.k3;
        switch (b) {
            case 9:
                if (motionEvent.getActionMasked() == 0) {
                    k72 k72Var = (k72) obj;
                    if (motionEvent.getY() < k72Var.N0 && (ldVar = k72Var.h0) != null && ldVar.getVisibility() == 0 && (N = N(0)) != null && motionEvent.getY() >= cm.M(32.0f) + Math.max(0, N.a.getTop())) {
                        return false;
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 22:
                if (((e25) obj).O) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 23:
                c55 c55Var = (c55) obj;
                if (motionEvent.getActionMasked() == 0) {
                    if (motionEvent.getY() >= c55Var.L1 + c55Var.G1) {
                        z = false;
                    }
                    c55Var.N1 = z;
                    ValueAnimator valueAnimator = c55Var.P1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                if (((mk8) obj).j0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 26:
                if (motionEvent.getActionMasked() == 0 && motionEvent.getY() < ((vo6) obj).e0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 29:
                hk9 hk9Var = (hk9) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (motionEvent.getAction() == 1 && hk9Var.getPullingLeftProgress() > 0.95f) {
                        hk9Var.o();
                    } else if (hk9Var.F0 != 0.0f) {
                        ValueAnimator valueAnimator2 = hk9Var.C0;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(hk9Var.F0, 0.0f);
                        hk9Var.C0 = ofFloat;
                        ofFloat.addUpdateListener(new v79(hk9Var, (byte) 9));
                        hk9Var.C0.setDuration(150L);
                        hk9Var.C0.start();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r11, android.view.View r12, long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ev.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void invalidate() {
        byte b = this.j3;
        Object obj = this.k3;
        switch (b) {
            case 13:
                super.invalidate();
                View view = ((mj2) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 25:
                super.invalidate();
                ((mk8) obj).invalidate();
                return;
            case 28:
                super.invalidate();
                zi8 zi8Var = ((pj8) obj).J;
                if (zi8Var != null) {
                    zi8Var.run();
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
        switch (this.j3) {
            case 6:
                super.onAttachedToWindow();
                ip7 ip7Var = ((zw1) this.k3).e4;
                if (ip7Var != null) {
                    v18.f(ip7Var.r).b(ip7Var, 332);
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
        switch (this.j3) {
            case 6:
                super.onDetachedFromWindow();
                ip7 ip7Var = ((zw1) this.k3).e4;
                if (ip7Var != null) {
                    cm.r(ip7Var.I);
                    v18.f(ip7Var.r).n(ip7Var, 332);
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
        byte b = this.j3;
        boolean z = false;
        Object obj = this.k3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() == 0 && motionEvent.getY() < ((b52) obj).d.i3.b[0] - cm.M(80.0f)) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 10:
                if (((y82) obj).b0 != null) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 12:
                if (((ah2) obj).L) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 15:
                e24 e24Var = (e24) obj;
                boolean h = n03.e().h(motionEvent, e24Var.b, e24Var.f, this.r2);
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
                    ((i84) obj).h.requestDisallowInterceptTouchEvent(true);
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 22:
                if (((e25) obj).O) {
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
        ug7 ug7Var;
        byte b = this.j3;
        int i6 = 0;
        Object obj = this.k3;
        switch (b) {
            case 2:
                ((k01) obj).x0();
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 5:
                ci1 ci1Var = (ci1) obj;
                if (ci1Var.w != null && ci1Var.y != null && (i5 = ci1Var.R0) >= 0) {
                    if (ci1Var.Q0 != 0) {
                        while (true) {
                            zh1 zh1Var = ci1Var.I;
                            if (i6 < zh1Var.d) {
                                if (i6 >= zh1Var.f && i6 < zh1Var.h) {
                                    ArrayList arrayList = zh1Var.n.t0;
                                    ug7Var = (ug7) arrayList.get((arrayList.size() - (i6 - zh1Var.f)) - 1);
                                } else {
                                    ug7Var = null;
                                }
                                if (ug7Var != null && ug7Var.T == ci1Var.Q0) {
                                    i5 = i6;
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                    ci1Var.y.h1(i5, ci1Var.S0, true);
                    ci1Var.R0 = -1;
                    ci1Var.Q0 = 0L;
                }
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 7:
                super.onLayout(z, i, i2, i3, i4);
                PhotoViewer.q0().r();
                return;
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                k72 k72Var = (k72) obj;
                k72Var.A0();
                k72Var.w0();
                return;
            case 23:
                super.onLayout(z, i, i2, i3, i4);
                ((c55) obj).G0();
                return;
            case 27:
                ph7 ph7Var = (ph7) obj;
                int i7 = ph7Var.a;
                if (ph7Var.O) {
                    if (i7 != 0) {
                        B0(0);
                    }
                    ph7Var.O = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                ph7Var.j();
                ev evVar = ph7Var.f;
                if (ph7Var.b0) {
                    if (evVar.computeVerticalScrollRange() > evVar.computeVerticalScrollExtent()) {
                        ph7Var.postDelayed(new gh7(ph7Var, (byte) 0), 0L);
                    }
                    ph7Var.b0 = false;
                }
                if (ph7Var.R && i7 == 0) {
                    int i8 = ph7Var.P;
                    int i9 = ph7Var.Q;
                    ph7Var.R = false;
                    post(new cu(this, i8, i9, (byte) 12));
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
        switch (this.j3) {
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
        switch (this.j3) {
            case 23:
                super.onSizeChanged(i, i2, i3, i4);
                for (int i5 = 0; i5 < getChildCount(); i5++) {
                    if (getChildAt(i5) instanceof x45) {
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
        byte b = this.j3;
        Object obj = this.k3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() == 0 && motionEvent.getY() < ((b52) obj).d.i3.b[0] - cm.M(80.0f)) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 10:
                if (((y82) obj).b0 != null) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 12:
                if (((ah2) obj).L) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 21:
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    cm.g3(new b24(this, (byte) 28), 250L);
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void p0(int i) {
        switch (this.j3) {
            case 27:
                if (i == 0) {
                    ((ph7) this.k3).e.U();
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
        byte b = this.j3;
        Object obj = this.k3;
        switch (b) {
            case 10:
                y82 y82Var = (y82) obj;
                y82Var.invalidate();
                y82Var.d.q1(y82Var, i);
                x82 x82Var = y82Var.P;
                boolean z2 = true;
                int i2 = 0;
                if (x82Var.y == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    boolean[] d = x82Var.d();
                    if (d.length == x82Var.y.length) {
                        while (true) {
                            if (i2 < d.length) {
                                if (d[i2] == x82Var.y[i2]) {
                                    i2++;
                                }
                            } else {
                                z2 = z;
                            }
                        }
                    }
                    z = z2;
                } else {
                    x82Var.y = x82Var.d();
                }
                if (z) {
                    x82Var.invalidate();
                    return;
                }
                return;
            case 11:
                return;
            case 27:
                ((ph7) obj).e.F();
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean requestFocus(int i, Rect rect) {
        switch (this.j3) {
            case 17:
                return false;
            default:
                return super.requestFocus(i, rect);
        }
    }

    @Override
    public final void requestLayout() {
        byte b = this.j3;
        Object obj = this.k3;
        switch (b) {
            case 0:
                if (!((lv) obj).r) {
                    super.requestLayout();
                    return;
                }
                return;
            case 20:
                if (!((so4) obj).r1) {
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
        switch (this.j3) {
            case 18:
                super.setAlpha(f);
                ((wn4) this.k3).invalidate();
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    private final void G1(int i) {
    }

    public ev(Object obj, Context context, f6c f6cVar, byte b) {
        super(context, f6cVar);
        this.j3 = b;
        this.k3 = obj;
    }

    public ev(byte b, Context context, Object obj) {
        super(context, null);
        this.j3 = b;
        this.k3 = obj;
    }
}
