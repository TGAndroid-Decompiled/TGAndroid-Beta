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
public final class ov extends ch9 {
    public final byte i3;
    public final Object j3;

    public ov(u54 u54Var, Context context, s54 s54Var) {
        super(context, null);
        this.i3 = (byte) 16;
        this.j3 = u54Var;
        setNestedScrollingEnabled(true);
        setSelectorRadius(nm.M(4.0f));
        ane.l(this, 20, yle.c6, this.r2);
        setTag(9);
        setItemAnimator(null);
        setLayoutAnimation(null);
        lt ltVar = new lt((byte) 6);
        ltVar.i1(0);
        setLayoutManager(ltVar);
        setAdapter(s54Var);
    }

    @Override
    public final boolean C1(View view) {
        switch (this.i3) {
            case 21:
                if ((view instanceof am4) && ((am4) view).getDraggingProgress() > 0.0f) {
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
                w22 w22Var = ((j42) obj).d;
                int M = nm.M(30.0f) + w22Var.i3.b[0];
                if (!w22Var.o1) {
                    i = w22Var.W.c;
                } else {
                    i = 0;
                }
                if (f >= M + i) {
                    return true;
                }
                return false;
            case 11:
                w22 w22Var2 = ((u82) obj).d;
                int M2 = nm.M(30.0f) + w22Var2.i3.b[0];
                if (!w22Var2.o1) {
                    i2 = w22Var2.W.c;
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
                if (view == ((t81) obj).a0) {
                    return false;
                }
                return true;
            case 18:
                cl4 cl4Var = (cl4) obj;
                if (!cl4Var.isEnabled() || !cl4Var.N.c()) {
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
                return ((d01) obj).A0(view, f, f2);
            case 18:
                if (((cl4) obj).n) {
                    int M = nm.M(6.0f);
                    RectF rectF = ((zk4) view).f;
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
        ak4 ak4Var;
        byte b = this.i3;
        Object obj = this.j3;
        ule uleVar = this.r2;
        switch (b) {
            case 14:
                if (i == DataSettingsActivity.j0((DataSettingsActivity) obj)) {
                    return Integer.valueOf(yle.q1(0.1f, yle.u0(yle.j7, uleVar)));
                }
                return Integer.valueOf(yle.u0(yle.c6, uleVar));
            case 17:
                ArrayList arrayList = ((ik4) obj).T;
                if (i >= 0 && i < arrayList.size()) {
                    ak4Var = (ak4) arrayList.get(i);
                } else {
                    ak4Var = null;
                }
                if (ak4Var != null && ak4Var.l) {
                    return Integer.valueOf(yle.q1(0.12f, yle.u0(yle.j7, uleVar)));
                }
                return Integer.valueOf(yle.u0(yle.c6, uleVar));
            case 27:
                return 0;
            default:
                return super.d1(i);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ie ieVar;
        ci9 N;
        byte b = this.i3;
        boolean z = false;
        Object obj = this.j3;
        switch (b) {
            case 9:
                if (motionEvent.getActionMasked() == 0) {
                    b62 b62Var = (b62) obj;
                    if (motionEvent.getY() < b62Var.N0 && (ieVar = b62Var.h0) != null && ieVar.getVisibility() == 0 && (N = N(0)) != null) {
                        if (motionEvent.getY() >= nm.M(32.0f) + Math.max(0, N.a.getTop())) {
                            return false;
                        }
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 22:
                if (((dz4) obj).O) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 23:
                c25 c25Var = (c25) obj;
                if (motionEvent.getActionMasked() == 0) {
                    if (motionEvent.getY() < c25Var.B0() + c25Var.O1) {
                        z = true;
                    }
                    c25Var.Q1 = z;
                    ValueAnimator valueAnimator = c25Var.S1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 27:
                if (((if8) obj).j0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 28:
                if (motionEvent.getActionMasked() == 0 && motionEvent.getY() < ((lk6) obj).e0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r17, android.view.View r18, long r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ov.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void invalidate() {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 13:
                super.invalidate();
                View view = ((vh2) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 27:
                super.invalidate();
                ((if8) obj).invalidate();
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
                qk7 qk7Var = ((yv1) this.j3).f4;
                if (qk7Var != null) {
                    ex7.f(qk7Var.r).b(qk7Var, 336);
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
                qk7 qk7Var = ((yv1) this.j3).f4;
                if (qk7Var != null) {
                    nm.r(qk7Var.I);
                    ex7.f(qk7Var.r).n(qk7Var, 336);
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
                if (motionEvent.getAction() == 0 && motionEvent.getY() < ((u32) obj).d.i3.b[0] - nm.M(80.0f)) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 10:
                if (((p72) obj).b0 != null) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 12:
                if (((mf2) obj).L) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 15:
                f04 f04Var = (f04) obj;
                boolean h = oy2.e().h(motionEvent, f04Var.b, f04Var.f, this.r2);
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
                    ((u54) obj).h.requestDisallowInterceptTouchEvent(true);
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 22:
                if (((dz4) obj).O) {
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
        dc7 dc7Var;
        byte b = this.i3;
        int i6 = 0;
        Object obj = this.j3;
        switch (b) {
            case 2:
                ((d01) obj).z0();
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 5:
                kh1 kh1Var = (kh1) obj;
                if (kh1Var.w != null && kh1Var.y != null && (i5 = kh1Var.R0) >= 0) {
                    if (kh1Var.Q0 != 0) {
                        while (true) {
                            ih1 ih1Var = kh1Var.I;
                            if (i6 < ih1Var.d) {
                                if (i6 >= ih1Var.f && i6 < ih1Var.h) {
                                    ArrayList arrayList = ih1Var.n.t0;
                                    dc7Var = (dc7) arrayList.get((arrayList.size() - (i6 - ih1Var.f)) - 1);
                                } else {
                                    dc7Var = null;
                                }
                                if (dc7Var != null && dc7Var.T == kh1Var.Q0) {
                                    i5 = i6;
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                    kh1Var.y.h1(i5, kh1Var.S0, true);
                    kh1Var.R0 = -1;
                    kh1Var.Q0 = 0L;
                }
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 7:
                super.onLayout(z, i, i2, i3, i4);
                PhotoViewer.s0().s();
                return;
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                b62 b62Var = (b62) obj;
                b62Var.A0();
                b62Var.x0();
                return;
            case 23:
                super.onLayout(z, i, i2, i3, i4);
                c25 c25Var = (c25) obj;
                ValueAnimator valueAnimator = c25Var.J1;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    G1();
                }
                c25Var.G0();
                return;
            case 29:
                wc7 wc7Var = (wc7) obj;
                int i7 = wc7Var.a;
                if (wc7Var.O) {
                    if (i7 != 0) {
                        B0(0);
                    }
                    wc7Var.O = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                wc7Var.j();
                ov ovVar = wc7Var.f;
                if (wc7Var.b0) {
                    if (ovVar.computeVerticalScrollRange() > ovVar.computeVerticalScrollExtent()) {
                        wc7Var.postDelayed(new oc7(wc7Var, (byte) 0), 0L);
                    }
                    wc7Var.b0 = false;
                }
                if (wc7Var.R && i7 == 0) {
                    int i8 = wc7Var.P;
                    int i9 = wc7Var.Q;
                    wc7Var.R = false;
                    post(new mu(this, i8, i9, (byte) 11));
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
            case 27:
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
                    if (getChildAt(i5) instanceof y15) {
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
                if (motionEvent.getAction() == 0 && motionEvent.getY() < ((u32) obj).d.i3.b[0] - nm.M(80.0f)) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 10:
                if (((p72) obj).b0 != null) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 12:
                if (((mf2) obj).L) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 21:
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    nm.i3(new al4(this, (byte) 3), 250L);
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void p0(int i) {
        switch (this.i3) {
            case 29:
                if (i == 0) {
                    ((wc7) this.j3).e.U();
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
                p72 p72Var = (p72) obj;
                p72Var.invalidate();
                p72Var.d.q1(p72Var, i);
                o72 o72Var = p72Var.P;
                boolean z2 = true;
                int i2 = 0;
                if (o72Var.y == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    boolean[] d = o72Var.d();
                    if (d.length == o72Var.y.length) {
                        while (true) {
                            if (i2 < d.length) {
                                if (d[i2] == o72Var.y[i2]) {
                                    i2++;
                                }
                            } else {
                                z2 = z;
                            }
                        }
                    }
                    z = z2;
                } else {
                    o72Var.y = o72Var.d();
                }
                if (z) {
                    o72Var.invalidate();
                    return;
                }
                return;
            case 11:
                return;
            case 29:
                ((wc7) obj).e.F();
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
                if (!((vv) obj).r) {
                    super.requestLayout();
                    return;
                }
                return;
            case 20:
                if (!((xl4) obj).r1) {
                    super.requestLayout();
                    return;
                }
                return;
            case 26:
                if (!((z26) obj).s1) {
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
                ((cl4) this.j3).invalidate();
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    private final void I1(int i) {
    }

    public ov(Object obj, Context context, ule uleVar, byte b) {
        super(context, uleVar);
        this.i3 = b;
        this.j3 = obj;
    }

    public ov(byte b, Context context, Object obj) {
        super(context, null);
        this.i3 = b;
        this.j3 = obj;
    }
}
