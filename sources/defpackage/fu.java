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
public final class fu extends ra9 {
    public final byte f3;
    public final Object g3;

    public fu(a34 a34Var, Context context, y24 y24Var) {
        super(context, null);
        this.f3 = (byte) 16;
        this.g3 = a34Var;
        setNestedScrollingEnabled(true);
        setSelectorRadius(hl.M(4.0f));
        vsb.l(this, 20, xrb.i6, this.o2);
        setTag(9);
        setItemAnimator(null);
        setLayoutAnimation(null);
        zr zrVar = new zr((byte) 6);
        zrVar.i1(0);
        setLayoutManager(zrVar);
        setAdapter(y24Var);
    }

    @Override
    public final boolean H0(float f) {
        int i;
        int i2;
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 8:
                s12 s12Var = ((g32) obj).b;
                int M = hl.M(30.0f) + s12Var.Y3[0];
                if (!s12Var.a2) {
                    i = hl.m;
                } else {
                    i = 0;
                }
                if (f >= M + i) {
                    return true;
                }
                return false;
            case 11:
                s12 s12Var2 = ((m72) obj).b;
                int M2 = hl.M(30.0f) + s12Var2.Y3[0];
                if (!s12Var2.a2) {
                    i2 = hl.m;
                } else {
                    i2 = 0;
                }
                if (f >= M2 + i2) {
                    return true;
                }
                return false;
            default:
                return super.H0(f);
        }
    }

    @Override
    public final boolean I0(View view) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 3:
                if (view == ((a71) obj).X) {
                    return false;
                }
                return true;
            case 18:
                ih4 ih4Var = (ih4) obj;
                if (!ih4Var.isEnabled() || !ih4Var.K.b()) {
                    return false;
                }
                return true;
            default:
                return super.I0(view);
        }
    }

    @Override
    public final boolean K0(View view, float f, float f2) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 2:
                return ((oy0) obj).F0(view, f, f2);
            case 18:
                if (((ih4) obj).n) {
                    int M = hl.M(6.0f);
                    RectF rectF = ((gh4) view).f;
                    float f3 = M;
                    if (rectF.left - f3 < f && rectF.right + f3 > f) {
                        return false;
                    }
                }
                return true;
            default:
                return super.K0(view, f, f2);
        }
    }

    @Override
    public final Integer Z0(int i) {
        hg4 hg4Var;
        byte b = this.f3;
        Object obj = this.g3;
        trb trbVar = this.o2;
        switch (b) {
            case 14:
                if (i == DataSettingsActivity.a0((DataSettingsActivity) obj)) {
                    return Integer.valueOf(xrb.p1(0.1f, xrb.v0(xrb.p7, trbVar)));
                }
                return Integer.valueOf(xrb.v0(xrb.i6, trbVar));
            case 17:
                ArrayList arrayList = ((qg4) obj).Q;
                if (i >= 0 && i < arrayList.size()) {
                    hg4Var = (hg4) arrayList.get(i);
                } else {
                    hg4Var = null;
                }
                if (hg4Var != null && hg4Var.l) {
                    return Integer.valueOf(xrb.p1(0.12f, xrb.v0(xrb.p7, trbVar)));
                }
                return Integer.valueOf(xrb.v0(xrb.i6, trbVar));
            case 24:
                return 0;
            default:
                return super.Z0(i);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fu.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        zc zcVar;
        ub9 L;
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 9:
                if (motionEvent.getActionMasked() == 0) {
                    x42 x42Var = (x42) obj;
                    if (motionEvent.getY() < x42Var.t0 && (zcVar = x42Var.K) != null && zcVar.getVisibility() == 0 && (L = L(0)) != null && motionEvent.getY() >= hl.M(32.0f) + Math.max(0, L.a.getTop())) {
                        return false;
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 22:
                if (((cv4) obj).L) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 24:
                if (((h88) obj).g0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                if (motionEvent.getActionMasked() == 0 && motionEvent.getY() < ((df6) obj).b0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 28:
                w79 w79Var = (w79) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (motionEvent.getAction() == 1 && w79Var.getPullingLeftProgress() > 0.95f) {
                        w79Var.o();
                    } else if (w79Var.C0 != 0.0f) {
                        ValueAnimator valueAnimator = w79Var.z0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(w79Var.C0, 0.0f);
                        w79Var.z0 = ofFloat;
                        ofFloat.addUpdateListener(new p18(w79Var, (byte) 27));
                        w79Var.z0.setDuration(150L);
                        w79Var.z0.start();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r12, android.view.View r13, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fu.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void invalidate() {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 13:
                super.invalidate();
                View view = ((lg2) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 24:
                super.invalidate();
                ((h88) obj).invalidate();
                return;
            case 27:
                super.invalidate();
                v68 v68Var = ((m78) obj).G;
                if (v68Var != null) {
                    v68Var.run();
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
                    ((v77) this.g3).e.U();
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
                j62 j62Var = (j62) obj;
                j62Var.invalidate();
                j62Var.b.I1(j62Var, i);
                i62 i62Var = j62Var.w;
                boolean z2 = true;
                int i2 = 0;
                if (i62Var.y == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    boolean[] d = i62Var.d();
                    if (d.length == i62Var.y.length) {
                        while (true) {
                            if (i2 < d.length) {
                                if (d[i2] == i62Var.y[i2]) {
                                    i2++;
                                }
                            } else {
                                z2 = z;
                            }
                        }
                    }
                    z = z2;
                } else {
                    i62Var.y = i62Var.d();
                }
                if (z) {
                    i62Var.invalidate();
                    return;
                }
                return;
            case 11:
                return;
            case 26:
                ((v77) obj).e.F();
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
                if7 if7Var = ((cv1) this.g3).b4;
                if (if7Var != null) {
                    lq7.f(if7Var.r).b(if7Var, 330);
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
                if7 if7Var = ((cv1) this.g3).b4;
                if (if7Var != null) {
                    hl.r(if7Var.F);
                    lq7.f(if7Var.r).n(if7Var, 330);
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
                if (motionEvent.getAction() == 0 && motionEvent.getY() < ((r22) obj).b.Y3[0] - hl.M(80.0f)) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 10:
                if (((j62) obj).K != null) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 12:
                if (((zd2) obj).I) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 15:
                tw3 tw3Var = (tw3) obj;
                boolean h = cx2.e().h(motionEvent, tw3Var.b, tw3Var.f, this.o2);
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
                    ((a34) obj).h.requestDisallowInterceptTouchEvent(true);
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 22:
                if (((cv4) obj).L) {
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
        a77 a77Var;
        byte b = this.f3;
        int i6 = 0;
        Object obj = this.g3;
        switch (b) {
            case 2:
                ((oy0) obj).E0();
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 5:
                yf1 yf1Var = (yf1) obj;
                if (yf1Var.w != null && yf1Var.y != null && (i5 = yf1Var.O0) >= 0) {
                    if (yf1Var.N0 != 0) {
                        while (true) {
                            vf1 vf1Var = yf1Var.F;
                            if (i6 < vf1Var.d) {
                                if (i6 >= vf1Var.f && i6 < vf1Var.h) {
                                    ArrayList arrayList = vf1Var.n.q0;
                                    a77Var = (a77) arrayList.get((arrayList.size() - (i6 - vf1Var.f)) - 1);
                                } else {
                                    a77Var = null;
                                }
                                if (a77Var != null && a77Var.T == yf1Var.N0) {
                                    i5 = i6;
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                    yf1Var.y.h1(i5, yf1Var.P0, true);
                    yf1Var.O0 = -1;
                    yf1Var.N0 = 0L;
                }
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 7:
                super.onLayout(z, i, i2, i3, i4);
                PhotoViewer.r0().r();
                return;
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                x42 x42Var = (x42) obj;
                x42Var.j0();
                x42Var.h0();
                return;
            case 26:
                v77 v77Var = (v77) obj;
                int i7 = v77Var.a;
                if (v77Var.L) {
                    if (i7 != 0) {
                        y0(0);
                    }
                    v77Var.L = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                v77Var.j();
                fu fuVar = v77Var.f;
                if (v77Var.V) {
                    if (fuVar.computeVerticalScrollRange() > fuVar.computeVerticalScrollExtent()) {
                        v77Var.postDelayed(new m77(v77Var, (byte) 0), 0L);
                    }
                    v77Var.V = false;
                }
                if (v77Var.O && i7 == 0) {
                    int i8 = v77Var.M;
                    int i9 = v77Var.N;
                    v77Var.O = false;
                    post(new at(this, i8, i9, (byte) 12));
                    return;
                }
                return;
            case 29:
                super.onLayout(z, i, i2, i3, i4);
                ((rz9) obj).a();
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
                if (motionEvent.getAction() == 0 && motionEvent.getY() < ((r22) obj).b.Y3[0] - hl.M(80.0f)) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 10:
                if (((j62) obj).K != null) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 12:
                if (((zd2) obj).I) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 21:
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    hl.e3(new xw3(this, (byte) 25), 250L);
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
                if (!((mu) obj).r) {
                    super.requestLayout();
                    return;
                }
                return;
            case 20:
                if (!((ei4) obj).s1) {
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
                ((ih4) this.g3).invalidate();
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    @Override
    public final boolean x1(View view) {
        switch (this.f3) {
            case 21:
                if ((view instanceof ii4) && ((ii4) view).getDraggingProgress() > 0.0f) {
                    return false;
                }
                return true;
            default:
                return super.x1(view);
        }
    }

    private final void C1(int i) {
    }

    public fu(Object obj, Context context, trb trbVar, byte b) {
        super(context, trbVar);
        this.f3 = b;
        this.g3 = obj;
    }

    public fu(byte b, Context context, Object obj) {
        super(context, null);
        this.f3 = b;
        this.g3 = obj;
    }
}
