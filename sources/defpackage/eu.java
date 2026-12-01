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
public final class eu extends ub9 {
    public final byte f3;
    public final Object g3;

    public eu(w34 w34Var, Context context, u34 u34Var) {
        super(context, null);
        this.f3 = (byte) 16;
        this.g3 = w34Var;
        setNestedScrollingEnabled(true);
        setSelectorRadius(gl.M(4.0f));
        cub.l(this, 20, etb.i6, this.o2);
        setTag(9);
        setItemAnimator(null);
        setLayoutAnimation(null);
        yr yrVar = new yr((byte) 6);
        yrVar.i1(0);
        setLayoutManager(yrVar);
        setAdapter(u34Var);
    }

    @Override
    public final boolean A1(View view) {
        switch (this.f3) {
            case 21:
                if ((view instanceof ej4) && ((ej4) view).getDraggingProgress() > 0.0f) {
                    return false;
                }
                return true;
            default:
                return super.A1(view);
        }
    }

    @Override
    public final boolean I0(float f) {
        int i;
        int i2;
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 8:
                j22 j22Var = ((w32) obj).d;
                int M = gl.M(30.0f) + j22Var.f3.b[0];
                if (!j22Var.l1) {
                    i = j22Var.T.c;
                } else {
                    i = 0;
                }
                if (f >= M + i) {
                    return true;
                }
                return false;
            case 11:
                j22 j22Var2 = ((g82) obj).d;
                int M2 = gl.M(30.0f) + j22Var2.f3.b[0];
                if (!j22Var2.l1) {
                    i2 = j22Var2.T.c;
                } else {
                    i2 = 0;
                }
                if (f >= M2 + i2) {
                    return true;
                }
                return false;
            default:
                return super.I0(f);
        }
    }

    @Override
    public final boolean J0(View view) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 3:
                if (view == ((l71) obj).X) {
                    return false;
                }
                return true;
            case 18:
                fi4 fi4Var = (fi4) obj;
                if (!fi4Var.isEnabled() || !fi4Var.K.b()) {
                    return false;
                }
                return true;
            default:
                return super.J0(view);
        }
    }

    @Override
    public final boolean L0(View view, float f, float f2) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 2:
                return ((zy0) obj).z0(view, f, f2);
            case 18:
                if (((fi4) obj).n) {
                    int M = gl.M(6.0f);
                    RectF rectF = ((di4) view).f;
                    float f3 = M;
                    if (rectF.left - f3 < f && rectF.right + f3 > f) {
                        return false;
                    }
                }
                return true;
            default:
                return super.L0(view, f, f2);
        }
    }

    @Override
    public final Integer a1(int i) {
        bh4 bh4Var;
        byte b = this.f3;
        Object obj = this.g3;
        atb atbVar = this.o2;
        switch (b) {
            case 14:
                if (i == DataSettingsActivity.b0((DataSettingsActivity) obj)) {
                    return Integer.valueOf(etb.p1(0.1f, etb.v0(etb.p7, atbVar)));
                }
                return Integer.valueOf(etb.v0(etb.i6, atbVar));
            case 17:
                ArrayList arrayList = ((lh4) obj).Q;
                if (i >= 0 && i < arrayList.size()) {
                    bh4Var = (bh4) arrayList.get(i);
                } else {
                    bh4Var = null;
                }
                if (bh4Var != null && bh4Var.l) {
                    return Integer.valueOf(etb.p1(0.12f, etb.v0(etb.p7, atbVar)));
                }
                return Integer.valueOf(etb.v0(etb.i6, atbVar));
            case 24:
                return 0;
            default:
                return super.a1(i);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eu.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        yc ycVar;
        zc9 L;
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 9:
                if (motionEvent.getActionMasked() == 0) {
                    p52 p52Var = (p52) obj;
                    if (motionEvent.getY() < p52Var.K0 && (ycVar = p52Var.e0) != null && ycVar.getVisibility() == 0 && (L = L(0)) != null && motionEvent.getY() >= gl.M(32.0f) + Math.max(0, L.a.getTop())) {
                        return false;
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 22:
                if (((yv4) obj).L) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 24:
                if (((l98) obj).g0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                if (motionEvent.getActionMasked() == 0 && motionEvent.getY() < ((ag6) obj).b0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 28:
                a99 a99Var = (a99) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (motionEvent.getAction() == 1 && a99Var.getPullingLeftProgress() > 0.95f) {
                        a99Var.o();
                    } else if (a99Var.C0 != 0.0f) {
                        ValueAnimator valueAnimator = a99Var.z0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(a99Var.C0, 0.0f);
                        a99Var.z0 = ofFloat;
                        ofFloat.addUpdateListener(new x79(a99Var, (byte) 1));
                        a99Var.z0.setDuration(150L);
                        a99Var.z0.start();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r12, android.view.View r13, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eu.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void invalidate() {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 13:
                super.invalidate();
                View view = ((eh2) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 24:
                super.invalidate();
                ((l98) obj).invalidate();
                return;
            case 27:
                super.invalidate();
                z78 z78Var = ((q88) obj).G;
                if (z78Var != null) {
                    z78Var.run();
                    return;
                }
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final void n0(int i) {
        switch (this.f3) {
            case 26:
                if (i == 0) {
                    ((v87) this.g3).e.U();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void o0(int i) {
        boolean z;
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 10:
                c72 c72Var = (c72) obj;
                c72Var.invalidate();
                c72Var.d.q1(c72Var, i);
                b72 b72Var = c72Var.M;
                boolean z2 = true;
                int i2 = 0;
                if (b72Var.y == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    boolean[] d = b72Var.d();
                    if (d.length == b72Var.y.length) {
                        while (true) {
                            if (i2 < d.length) {
                                if (d[i2] == b72Var.y[i2]) {
                                    i2++;
                                }
                            } else {
                                z2 = z;
                            }
                        }
                    }
                    z = z2;
                } else {
                    b72Var.y = b72Var.d();
                }
                if (z) {
                    b72Var.invalidate();
                    return;
                }
                return;
            case 11:
                return;
            case 26:
                ((v87) obj).e.F();
                return;
            default:
                return;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.f3) {
            case 6:
                super.onAttachedToWindow();
                jg7 jg7Var = ((ov1) this.g3).b4;
                if (jg7Var != null) {
                    or7.f(jg7Var.r).b(jg7Var, 330);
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
        switch (this.f3) {
            case 6:
                super.onDetachedFromWindow();
                jg7 jg7Var = ((ov1) this.g3).b4;
                if (jg7Var != null) {
                    gl.r(jg7Var.F);
                    or7.f(jg7Var.r).n(jg7Var, 330);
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
        byte b = this.f3;
        boolean z = false;
        Object obj = this.g3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() == 0 && motionEvent.getY() < ((h32) obj).d.f3.b[0] - gl.M(80.0f)) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 10:
                if (((c72) obj).V != null) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 12:
                if (((te2) obj).I) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 15:
                rx3 rx3Var = (rx3) obj;
                boolean h = vx2.e().h(motionEvent, rx3Var.b, rx3Var.f, this.o2);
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
                    ((w34) obj).h.requestDisallowInterceptTouchEvent(true);
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 22:
                if (((yv4) obj).L) {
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
        z77 z77Var;
        byte b = this.f3;
        int i6 = 0;
        Object obj = this.g3;
        switch (b) {
            case 2:
                ((zy0) obj).y0();
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 5:
                kg1 kg1Var = (kg1) obj;
                if (kg1Var.w != null && kg1Var.y != null && (i5 = kg1Var.O0) >= 0) {
                    if (kg1Var.N0 != 0) {
                        while (true) {
                            hg1 hg1Var = kg1Var.F;
                            if (i6 < hg1Var.d) {
                                if (i6 >= hg1Var.f && i6 < hg1Var.h) {
                                    ArrayList arrayList = hg1Var.n.q0;
                                    z77Var = (z77) arrayList.get((arrayList.size() - (i6 - hg1Var.f)) - 1);
                                } else {
                                    z77Var = null;
                                }
                                if (z77Var != null && z77Var.T == kg1Var.N0) {
                                    i5 = i6;
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                    kg1Var.y.h1(i5, kg1Var.P0, true);
                    kg1Var.O0 = -1;
                    kg1Var.N0 = 0L;
                }
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 7:
                super.onLayout(z, i, i2, i3, i4);
                PhotoViewer.r0().r();
                return;
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                p52 p52Var = (p52) obj;
                p52Var.z0();
                p52Var.w0();
                return;
            case 26:
                v87 v87Var = (v87) obj;
                int i7 = v87Var.a;
                if (v87Var.L) {
                    if (i7 != 0) {
                        z0(0);
                    }
                    v87Var.L = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                v87Var.j();
                eu euVar = v87Var.f;
                if (v87Var.V) {
                    if (euVar.computeVerticalScrollRange() > euVar.computeVerticalScrollExtent()) {
                        v87Var.postDelayed(new m87(v87Var, (byte) 0), 0L);
                    }
                    v87Var.V = false;
                }
                if (v87Var.O && i7 == 0) {
                    int i8 = v87Var.M;
                    int i9 = v87Var.N;
                    v87Var.O = false;
                    post(new zs(this, i8, i9, (byte) 12));
                    return;
                }
                return;
            case 29:
                super.onLayout(z, i, i2, i3, i4);
                ((v0a) obj).a();
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.f3) {
            case 24:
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
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() == 0 && motionEvent.getY() < ((h32) obj).d.f3.b[0] - gl.M(80.0f)) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 10:
                if (((c72) obj).V != null) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 12:
                if (((te2) obj).I) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 21:
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    gl.e3(new zw3(this, (byte) 28), 250L);
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean requestFocus(int i, Rect rect) {
        switch (this.f3) {
            case 17:
                return false;
            default:
                return super.requestFocus(i, rect);
        }
    }

    @Override
    public final void requestLayout() {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 0:
                if (!((lu) obj).r) {
                    super.requestLayout();
                    return;
                }
                return;
            case 20:
                if (!((bj4) obj).o1) {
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
        switch (this.f3) {
            case 18:
                super.setAlpha(f);
                ((fi4) this.g3).invalidate();
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    private final void F1(int i) {
    }

    public eu(Object obj, Context context, atb atbVar, byte b) {
        super(context, atbVar);
        this.f3 = b;
        this.g3 = obj;
    }

    public eu(byte b, Context context, Object obj) {
        super(context, null);
        this.f3 = b;
        this.g3 = obj;
    }
}
