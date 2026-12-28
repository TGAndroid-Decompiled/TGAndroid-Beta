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
public final class ov extends kf9 {
    public final byte i3;
    public final Object j3;

    public ov(t54 t54Var, Context context, r54 r54Var) {
        super(context, null);
        this.i3 = (byte) 16;
        this.j3 = t54Var;
        setNestedScrollingEnabled(true);
        setSelectorRadius(nm.M(4.0f));
        cke.l(this, 20, aje.c6, this.r2);
        setTag(9);
        setItemAnimator(null);
        setLayoutAnimation(null);
        lt ltVar = new lt((byte) 6);
        ltVar.i1(0);
        setLayoutManager(ltVar);
        setAdapter(r54Var);
    }

    @Override
    public final boolean C1(View view) {
        switch (this.i3) {
            case 21:
                if ((view instanceof zl4) && ((zl4) view).getDraggingProgress() > 0.0f) {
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
                v22 v22Var = ((i42) obj).d;
                int M = nm.M(30.0f) + v22Var.i3.b[0];
                if (!v22Var.o1) {
                    i = v22Var.W.c;
                } else {
                    i = 0;
                }
                if (f >= M + i) {
                    return true;
                }
                return false;
            case 11:
                v22 v22Var2 = ((t82) obj).d;
                int M2 = nm.M(30.0f) + v22Var2.i3.b[0];
                if (!v22Var2.o1) {
                    i2 = v22Var2.W.c;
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
                if (view == ((s81) obj).a0) {
                    return false;
                }
                return true;
            case 18:
                bl4 bl4Var = (bl4) obj;
                if (!bl4Var.isEnabled() || !bl4Var.N.c()) {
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
                if (((bl4) obj).n) {
                    int M = nm.M(6.0f);
                    RectF rectF = ((yk4) view).f;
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
        zj4 zj4Var;
        byte b = this.i3;
        Object obj = this.j3;
        wie wieVar = this.r2;
        switch (b) {
            case 14:
                if (i == DataSettingsActivity.j0((DataSettingsActivity) obj)) {
                    return Integer.valueOf(aje.q1(0.1f, aje.u0(aje.j7, wieVar)));
                }
                return Integer.valueOf(aje.u0(aje.c6, wieVar));
            case 17:
                ArrayList arrayList = ((hk4) obj).T;
                if (i >= 0 && i < arrayList.size()) {
                    zj4Var = (zj4) arrayList.get(i);
                } else {
                    zj4Var = null;
                }
                if (zj4Var != null && zj4Var.l) {
                    return Integer.valueOf(aje.q1(0.12f, aje.u0(aje.j7, wieVar)));
                }
                return Integer.valueOf(aje.u0(aje.c6, wieVar));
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
        kg9 N;
        byte b = this.i3;
        boolean z = false;
        Object obj = this.j3;
        switch (b) {
            case 9:
                if (motionEvent.getActionMasked() == 0) {
                    a62 a62Var = (a62) obj;
                    if (motionEvent.getY() < a62Var.N0 && (ieVar = a62Var.h0) != null && ieVar.getVisibility() == 0 && (N = N(0)) != null) {
                        if (motionEvent.getY() >= nm.M(32.0f) + Math.max(0, N.a.getTop())) {
                            return false;
                        }
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 22:
                if (((cz4) obj).O) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 23:
                b25 b25Var = (b25) obj;
                if (motionEvent.getActionMasked() == 0) {
                    if (motionEvent.getY() < b25Var.B0() + b25Var.O1) {
                        z = true;
                    }
                    b25Var.Q1 = z;
                    ValueAnimator valueAnimator = b25Var.S1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 27:
                if (((qd8) obj).j0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 28:
                if (motionEvent.getActionMasked() == 0 && motionEvent.getY() < ((qj6) obj).e0) {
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
                View view = ((uh2) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 27:
                super.invalidate();
                ((qd8) obj).invalidate();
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
                kj7 kj7Var = ((yv1) this.j3).f4;
                if (kj7Var != null) {
                    yv7.f(kj7Var.r).b(kj7Var, 336);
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
                kj7 kj7Var = ((yv1) this.j3).f4;
                if (kj7Var != null) {
                    nm.r(kj7Var.I);
                    yv7.f(kj7Var.r).n(kj7Var, 336);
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
                if (motionEvent.getAction() == 0 && motionEvent.getY() < ((t32) obj).d.i3.b[0] - nm.M(80.0f)) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 10:
                if (((o72) obj).b0 != null) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 12:
                if (((lf2) obj).L) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 15:
                e04 e04Var = (e04) obj;
                boolean h = my2.e().h(motionEvent, e04Var.b, e04Var.f, this.r2);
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
                    ((t54) obj).h.requestDisallowInterceptTouchEvent(true);
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 22:
                if (((cz4) obj).O) {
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
        xa7 xa7Var;
        byte b = this.i3;
        int i6 = 0;
        Object obj = this.j3;
        switch (b) {
            case 2:
                ((d01) obj).z0();
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 5:
                jh1 jh1Var = (jh1) obj;
                if (jh1Var.w != null && jh1Var.y != null && (i5 = jh1Var.R0) >= 0) {
                    if (jh1Var.Q0 != 0) {
                        while (true) {
                            hh1 hh1Var = jh1Var.I;
                            if (i6 < hh1Var.d) {
                                if (i6 >= hh1Var.f && i6 < hh1Var.h) {
                                    ArrayList arrayList = hh1Var.n.t0;
                                    xa7Var = (xa7) arrayList.get((arrayList.size() - (i6 - hh1Var.f)) - 1);
                                } else {
                                    xa7Var = null;
                                }
                                if (xa7Var != null && xa7Var.T == jh1Var.Q0) {
                                    i5 = i6;
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                    jh1Var.y.h1(i5, jh1Var.S0, true);
                    jh1Var.R0 = -1;
                    jh1Var.Q0 = 0L;
                }
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 7:
                super.onLayout(z, i, i2, i3, i4);
                PhotoViewer.s0().s();
                return;
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                a62 a62Var = (a62) obj;
                a62Var.A0();
                a62Var.x0();
                return;
            case 23:
                super.onLayout(z, i, i2, i3, i4);
                b25 b25Var = (b25) obj;
                ValueAnimator valueAnimator = b25Var.J1;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    G1();
                }
                b25Var.G0();
                return;
            case 29:
                qb7 qb7Var = (qb7) obj;
                int i7 = qb7Var.a;
                if (qb7Var.O) {
                    if (i7 != 0) {
                        B0(0);
                    }
                    qb7Var.O = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                qb7Var.j();
                ov ovVar = qb7Var.f;
                if (qb7Var.b0) {
                    if (ovVar.computeVerticalScrollRange() > ovVar.computeVerticalScrollExtent()) {
                        qb7Var.postDelayed(new ib7(qb7Var, (byte) 0), 0L);
                    }
                    qb7Var.b0 = false;
                }
                if (qb7Var.R && i7 == 0) {
                    int i8 = qb7Var.P;
                    int i9 = qb7Var.Q;
                    qb7Var.R = false;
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
                    if (getChildAt(i5) instanceof x15) {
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
                if (motionEvent.getAction() == 0 && motionEvent.getY() < ((t32) obj).d.i3.b[0] - nm.M(80.0f)) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 10:
                if (((o72) obj).b0 != null) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 12:
                if (((lf2) obj).L) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 21:
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    nm.i3(new zk4(this, (byte) 3), 250L);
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
                    ((qb7) this.j3).e.U();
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
                o72 o72Var = (o72) obj;
                o72Var.invalidate();
                o72Var.d.q1(o72Var, i);
                n72 n72Var = o72Var.P;
                boolean z2 = true;
                int i2 = 0;
                if (n72Var.y == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    boolean[] d = n72Var.d();
                    if (d.length == n72Var.y.length) {
                        while (true) {
                            if (i2 < d.length) {
                                if (d[i2] == n72Var.y[i2]) {
                                    i2++;
                                }
                            } else {
                                z2 = z;
                            }
                        }
                    }
                    z = z2;
                } else {
                    n72Var.y = n72Var.d();
                }
                if (z) {
                    n72Var.invalidate();
                    return;
                }
                return;
            case 11:
                return;
            case 29:
                ((qb7) obj).e.F();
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
                if (!((wl4) obj).r1) {
                    super.requestLayout();
                    return;
                }
                return;
            case 26:
                if (!((y26) obj).s1) {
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
                ((bl4) this.j3).invalidate();
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    private final void I1(int i) {
    }

    public ov(Object obj, Context context, wie wieVar, byte b) {
        super(context, wieVar);
        this.i3 = b;
        this.j3 = obj;
    }

    public ov(byte b, Context context, Object obj) {
        super(context, null);
        this.i3 = b;
        this.j3 = obj;
    }
}
