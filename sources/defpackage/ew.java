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
public final class ew extends un9 {
    public final byte i3;
    public final Object j3;

    public ew(n94 n94Var, Context context, l94 l94Var) {
        super(context, null);
        this.i3 = (byte) 16;
        this.j3 = n94Var;
        setNestedScrollingEnabled(true);
        setSelectorRadius(cn.M(4.0f));
        f8c.l(this, 20, d7c.c6, this.r2);
        setTag(9);
        setItemAnimator(null);
        setLayoutAnimation(null);
        au auVar = new au((byte) 6);
        auVar.i1(0);
        setLayoutManager(auVar);
        setAdapter(l94Var);
    }

    @Override
    public final boolean C1(View view) {
        switch (this.i3) {
            case 21:
                if ((view instanceof aq4) && ((aq4) view).getDraggingProgress() > 0.0f) {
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
                y42 y42Var = ((l62) obj).d;
                int M = cn.M(30.0f) + y42Var.i3.b[0];
                if (!y42Var.o1) {
                    i = y42Var.W.c;
                } else {
                    i = 0;
                }
                if (f >= M + i) {
                    return true;
                }
                return false;
            case 11:
                y42 y42Var2 = ((ya2) obj).d;
                int M2 = cn.M(30.0f) + y42Var2.i3.b[0];
                if (!y42Var2.o1) {
                    i2 = y42Var2.W.c;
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
                if (view == ((ba1) obj).a0) {
                    return false;
                }
                return true;
            case 18:
                ap4 ap4Var = (ap4) obj;
                if (!ap4Var.isEnabled() || !ap4Var.N.b()) {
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
                return ((j11) obj).A0(view, f, f2);
            case 18:
                if (((ap4) obj).n) {
                    int M = cn.M(6.0f);
                    RectF rectF = ((xo4) view).f;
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
        wn4 wn4Var;
        byte b = this.i3;
        Object obj = this.j3;
        z6c z6cVar = this.r2;
        switch (b) {
            case 14:
                if (i == DataSettingsActivity.i0((DataSettingsActivity) obj)) {
                    return Integer.valueOf(d7c.q1(0.1f, d7c.u0(d7c.j7, z6cVar)));
                }
                return Integer.valueOf(d7c.u0(d7c.c6, z6cVar));
            case 17:
                ArrayList arrayList = ((eo4) obj).T;
                if (i >= 0 && i < arrayList.size()) {
                    wn4Var = (wn4) arrayList.get(i);
                } else {
                    wn4Var = null;
                }
                if (wn4Var != null && wn4Var.l) {
                    return Integer.valueOf(d7c.q1(0.12f, d7c.u0(d7c.j7, z6cVar)));
                }
                return Integer.valueOf(d7c.u0(d7c.c6, z6cVar));
            case 25:
                return 0;
            default:
                return super.d1(i);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ew.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        me meVar;
        vo9 N;
        byte b = this.i3;
        boolean z = true;
        Object obj = this.j3;
        switch (b) {
            case 9:
                if (motionEvent.getActionMasked() == 0) {
                    f82 f82Var = (f82) obj;
                    if (motionEvent.getY() < f82Var.N0 && (meVar = f82Var.h0) != null && meVar.getVisibility() == 0 && (N = N(0)) != null && motionEvent.getY() >= cn.M(32.0f) + Math.max(0, N.a.getTop())) {
                        return false;
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 22:
                if (((g35) obj).O) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 23:
                g65 g65Var = (g65) obj;
                if (motionEvent.getActionMasked() == 0) {
                    if (motionEvent.getY() >= g65Var.D0() + g65Var.Q1) {
                        z = false;
                    }
                    g65Var.S1 = z;
                    ValueAnimator valueAnimator = g65Var.U1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                if (((yk8) obj).j0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 26:
                if (motionEvent.getActionMasked() == 0 && motionEvent.getY() < ((bq6) obj).e0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 29:
                bl9 bl9Var = (bl9) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (motionEvent.getAction() == 1 && bl9Var.getPullingLeftProgress() > 0.95f) {
                        bl9Var.o();
                    } else if (bl9Var.F0 != 0.0f) {
                        ValueAnimator valueAnimator2 = bl9Var.C0;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(bl9Var.F0, 0.0f);
                        bl9Var.C0 = ofFloat;
                        ofFloat.addUpdateListener(new j69(bl9Var, (byte) 11));
                        bl9Var.C0.setDuration(150L);
                        bl9Var.C0.start();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r11, android.view.View r12, long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ew.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void invalidate() {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 13:
                super.invalidate();
                View view = ((ok2) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 25:
                super.invalidate();
                ((yk8) obj).invalidate();
                return;
            case 28:
                super.invalidate();
                kj8 kj8Var = ((bk8) obj).J;
                if (kj8Var != null) {
                    kj8Var.run();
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
                gq7 gq7Var = ((wx1) this.j3).f4;
                if (gq7Var != null) {
                    v28.f(gq7Var.r).b(gq7Var, 336);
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
                gq7 gq7Var = ((wx1) this.j3).f4;
                if (gq7Var != null) {
                    cn.r(gq7Var.I);
                    v28.f(gq7Var.r).n(gq7Var, 336);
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
                if (motionEvent.getAction() == 0 && motionEvent.getY() < ((w52) obj).d.i3.b[0] - cn.M(80.0f)) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 10:
                if (((t92) obj).b0 != null) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 12:
                if (((bi2) obj).L) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 15:
                k34 k34Var = (k34) obj;
                boolean h = n13.e().h(motionEvent, k34Var.b, k34Var.f, this.r2);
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
                    ((n94) obj).h.requestDisallowInterceptTouchEvent(true);
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 22:
                if (((g35) obj).O) {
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
        qh7 qh7Var;
        byte b = this.i3;
        int i6 = 0;
        Object obj = this.j3;
        switch (b) {
            case 2:
                ((j11) obj).z0();
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 5:
                yi1 yi1Var = (yi1) obj;
                if (yi1Var.w != null && yi1Var.y != null && (i5 = yi1Var.R0) >= 0) {
                    if (yi1Var.Q0 != 0) {
                        while (true) {
                            vi1 vi1Var = yi1Var.I;
                            if (i6 < vi1Var.d) {
                                if (i6 >= vi1Var.f && i6 < vi1Var.h) {
                                    ArrayList arrayList = vi1Var.n.t0;
                                    qh7Var = (qh7) arrayList.get((arrayList.size() - (i6 - vi1Var.f)) - 1);
                                } else {
                                    qh7Var = null;
                                }
                                if (qh7Var != null && qh7Var.T == yi1Var.Q0) {
                                    i5 = i6;
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                    yi1Var.y.h1(i5, yi1Var.S0, true);
                    yi1Var.R0 = -1;
                    yi1Var.Q0 = 0L;
                }
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 7:
                super.onLayout(z, i, i2, i3, i4);
                PhotoViewer.r0().t();
                return;
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                f82 f82Var = (f82) obj;
                f82Var.A0();
                f82Var.x0();
                return;
            case 23:
                super.onLayout(z, i, i2, i3, i4);
                g65 g65Var = (g65) obj;
                ValueAnimator valueAnimator = g65Var.L1;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    G1();
                }
                g65Var.I0();
                return;
            case 27:
                mi7 mi7Var = (mi7) obj;
                int i7 = mi7Var.a;
                if (mi7Var.O) {
                    if (i7 != 0) {
                        B0(0);
                    }
                    mi7Var.O = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                mi7Var.j();
                ew ewVar = mi7Var.f;
                if (mi7Var.b0) {
                    if (ewVar.computeVerticalScrollRange() > ewVar.computeVerticalScrollExtent()) {
                        mi7Var.postDelayed(new di7(mi7Var, (byte) 0), 0L);
                    }
                    mi7Var.b0 = false;
                }
                if (mi7Var.R && i7 == 0) {
                    int i8 = mi7Var.P;
                    int i9 = mi7Var.Q;
                    mi7Var.R = false;
                    post(new cv(this, i8, i9, (byte) 12));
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
                    if (getChildAt(i5) instanceof b65) {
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
                if (motionEvent.getAction() == 0 && motionEvent.getY() < ((w52) obj).d.i3.b[0] - cn.M(80.0f)) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 10:
                if (((t92) obj).b0 != null) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 12:
                if (((bi2) obj).L) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 21:
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    cn.h3(new yo4(this, (byte) 3), 250L);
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
                    ((mi7) this.j3).e.U();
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
                t92 t92Var = (t92) obj;
                t92Var.invalidate();
                t92Var.d.q1(t92Var, i);
                s92 s92Var = t92Var.P;
                boolean z2 = true;
                int i2 = 0;
                if (s92Var.y == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    boolean[] d = s92Var.d();
                    if (d.length == s92Var.y.length) {
                        while (true) {
                            if (i2 < d.length) {
                                if (d[i2] == s92Var.y[i2]) {
                                    i2++;
                                }
                            } else {
                                z2 = z;
                            }
                        }
                    }
                    z = z2;
                } else {
                    s92Var.y = s92Var.d();
                }
                if (z) {
                    s92Var.invalidate();
                    return;
                }
                return;
            case 11:
                return;
            case 27:
                ((mi7) obj).e.F();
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
                if (!((lw) obj).r) {
                    super.requestLayout();
                    return;
                }
                return;
            case 20:
                if (!((xp4) obj).r1) {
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
                ((ap4) this.j3).invalidate();
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    private final void I1(int i) {
    }

    public ew(Object obj, Context context, z6c z6cVar, byte b) {
        super(context, z6cVar);
        this.i3 = b;
        this.j3 = obj;
    }

    public ew(byte b, Context context, Object obj) {
        super(context, null);
        this.i3 = b;
        this.j3 = obj;
    }
}
