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
public final class bv extends ye9 {
    public final byte g3;
    public final Object h3;

    public bv(y44 y44Var, Context context, w44 w44Var) {
        super(context, null);
        this.g3 = (byte) 16;
        this.h3 = y44Var;
        setNestedScrollingEnabled(true);
        setSelectorRadius(am.M(4.0f));
        hxb.l(this, 20, jwb.i6, this.o2);
        setTag(9);
        setItemAnimator(null);
        setLayoutAnimation(null);
        xs xsVar = new xs((byte) 6);
        xsVar.i1(0);
        setLayoutManager(xsVar);
        setAdapter(w44Var);
    }

    @Override
    public final boolean B1(View view) {
        switch (this.g3) {
            case 21:
                if ((view instanceof pk4) && ((pk4) view).getDraggingProgress() > 0.0f) {
                    return false;
                }
                return true;
            default:
                return super.B1(view);
        }
    }

    @Override
    public final boolean J0(float f) {
        int i;
        int i2;
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 8:
                b32 b32Var = ((o42) obj).d;
                int M = am.M(30.0f) + b32Var.f3.b[0];
                if (!b32Var.l1) {
                    i = b32Var.T.c;
                } else {
                    i = 0;
                }
                if (f >= M + i) {
                    return true;
                }
                return false;
            case 11:
                b32 b32Var2 = ((a92) obj).d;
                int M2 = am.M(30.0f) + b32Var2.f3.b[0];
                if (!b32Var2.l1) {
                    i2 = b32Var2.T.c;
                } else {
                    i2 = 0;
                }
                if (f >= M2 + i2) {
                    return true;
                }
                return false;
            default:
                return super.J0(f);
        }
    }

    @Override
    public final boolean K0(View view) {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 3:
                if (view == ((i81) obj).X) {
                    return false;
                }
                return true;
            case 18:
                rj4 rj4Var = (rj4) obj;
                if (!rj4Var.isEnabled() || !rj4Var.K.b()) {
                    return false;
                }
                return true;
            default:
                return super.K0(view);
        }
    }

    @Override
    public final boolean M0(View view, float f, float f2) {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 2:
                return ((wz0) obj).z0(view, f, f2);
            case 18:
                if (((rj4) obj).n) {
                    int M = am.M(6.0f);
                    RectF rectF = ((pj4) view).f;
                    float f3 = M;
                    if (rectF.left - f3 < f && rectF.right + f3 > f) {
                        return false;
                    }
                }
                return true;
            default:
                return super.M0(view, f, f2);
        }
    }

    @Override
    public final Integer b1(int i) {
        oi4 oi4Var;
        byte b = this.g3;
        Object obj = this.h3;
        ewb ewbVar = this.o2;
        switch (b) {
            case 14:
                if (i == DataSettingsActivity.c0((DataSettingsActivity) obj)) {
                    return Integer.valueOf(jwb.r1(0.1f, jwb.w0(jwb.p7, ewbVar)));
                }
                return Integer.valueOf(jwb.w0(jwb.i6, ewbVar));
            case 17:
                ArrayList arrayList = ((yi4) obj).Q;
                if (i >= 0 && i < arrayList.size()) {
                    oi4Var = (oi4) arrayList.get(i);
                } else {
                    oi4Var = null;
                }
                if (oi4Var != null && oi4Var.l) {
                    return Integer.valueOf(jwb.r1(0.12f, jwb.w0(jwb.p7, ewbVar)));
                }
                return Integer.valueOf(jwb.w0(jwb.i6, ewbVar));
            case 25:
                return 0;
            default:
                return super.b1(i);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bv.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        jd jdVar;
        zf9 L;
        byte b = this.g3;
        boolean z = true;
        Object obj = this.h3;
        switch (b) {
            case 9:
                if (motionEvent.getActionMasked() == 0) {
                    i62 i62Var = (i62) obj;
                    if (motionEvent.getY() < i62Var.K0 && (jdVar = i62Var.e0) != null && jdVar.getVisibility() == 0 && (L = L(0)) != null && motionEvent.getY() >= am.M(32.0f) + Math.max(0, L.a.getTop())) {
                        return false;
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 22:
                if (((kx4) obj).L) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 23:
                g05 g05Var = (g05) obj;
                if (motionEvent.getActionMasked() == 0) {
                    if (motionEvent.getY() >= g05Var.I1 + g05Var.D1) {
                        z = false;
                    }
                    g05Var.K1 = z;
                    ValueAnimator valueAnimator = g05Var.M1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                if (((nc8) obj).g0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 26:
                if (motionEvent.getActionMasked() == 0 && motionEvent.getY() < ((pi6) obj).b0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 29:
                ec9 ec9Var = (ec9) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (motionEvent.getAction() == 1 && ec9Var.getPullingLeftProgress() > 0.95f) {
                        ec9Var.o();
                    } else if (ec9Var.C0 != 0.0f) {
                        ValueAnimator valueAnimator2 = ec9Var.z0;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(ec9Var.C0, 0.0f);
                        ec9Var.z0 = ofFloat;
                        ofFloat.addUpdateListener(new e39(ec9Var, (byte) 7));
                        ec9Var.z0.setDuration(150L);
                        ec9Var.z0.start();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r12, android.view.View r13, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bv.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void invalidate() {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 13:
                super.invalidate();
                View view = ((zh2) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 25:
                super.invalidate();
                ((nc8) obj).invalidate();
                return;
            case 28:
                super.invalidate();
                ab8 ab8Var = ((rb8) obj).G;
                if (ab8Var != null) {
                    ab8Var.run();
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
        switch (this.g3) {
            case 27:
                if (i == 0) {
                    ((ya7) this.h3).e.U();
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
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 10:
                v72 v72Var = (v72) obj;
                v72Var.invalidate();
                v72Var.d.q1(v72Var, i);
                u72 u72Var = v72Var.M;
                boolean z2 = true;
                int i2 = 0;
                if (u72Var.y == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    boolean[] d = u72Var.d();
                    if (d.length == u72Var.y.length) {
                        while (true) {
                            if (i2 < d.length) {
                                if (d[i2] == u72Var.y[i2]) {
                                    i2++;
                                }
                            } else {
                                z2 = z;
                            }
                        }
                    }
                    z = z2;
                } else {
                    u72Var.y = u72Var.d();
                }
                if (z) {
                    u72Var.invalidate();
                    return;
                }
                return;
            case 11:
                return;
            case 27:
                ((ya7) obj).e.F();
                return;
            default:
                return;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.g3) {
            case 6:
                super.onAttachedToWindow();
                pi7 pi7Var = ((hw1) this.h3).b4;
                if (pi7Var != null) {
                    ru7.f(pi7Var.r).b(pi7Var, 332);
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
        switch (this.g3) {
            case 6:
                super.onDetachedFromWindow();
                pi7 pi7Var = ((hw1) this.h3).b4;
                if (pi7Var != null) {
                    am.r(pi7Var.F);
                    ru7.f(pi7Var.r).n(pi7Var, 332);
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
        byte b = this.g3;
        boolean z = false;
        Object obj = this.h3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() == 0 && motionEvent.getY() < ((z32) obj).d.f3.b[0] - am.M(80.0f)) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 10:
                if (((v72) obj).V != null) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 12:
                if (((of2) obj).I) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 15:
                ty3 ty3Var = (ty3) obj;
                boolean h = vy2.e().h(motionEvent, ty3Var.b, ty3Var.f, this.o2);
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
                    ((y44) obj).h.requestDisallowInterceptTouchEvent(true);
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 22:
                if (((kx4) obj).L) {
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
        ca7 ca7Var;
        byte b = this.g3;
        int i6 = 0;
        Object obj = this.h3;
        switch (b) {
            case 2:
                ((wz0) obj).y0();
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 5:
                fh1 fh1Var = (fh1) obj;
                if (fh1Var.w != null && fh1Var.y != null && (i5 = fh1Var.O0) >= 0) {
                    if (fh1Var.N0 != 0) {
                        while (true) {
                            ch1 ch1Var = fh1Var.F;
                            if (i6 < ch1Var.d) {
                                if (i6 >= ch1Var.f && i6 < ch1Var.h) {
                                    ArrayList arrayList = ch1Var.n.q0;
                                    ca7Var = (ca7) arrayList.get((arrayList.size() - (i6 - ch1Var.f)) - 1);
                                } else {
                                    ca7Var = null;
                                }
                                if (ca7Var != null && ca7Var.T == fh1Var.N0) {
                                    i5 = i6;
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                    fh1Var.y.h1(i5, fh1Var.P0, true);
                    fh1Var.O0 = -1;
                    fh1Var.N0 = 0L;
                }
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 7:
                super.onLayout(z, i, i2, i3, i4);
                PhotoViewer.r0().s();
                return;
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                i62 i62Var = (i62) obj;
                i62Var.z0();
                i62Var.w0();
                return;
            case 23:
                super.onLayout(z, i, i2, i3, i4);
                ((g05) obj).G0();
                return;
            case 27:
                ya7 ya7Var = (ya7) obj;
                int i7 = ya7Var.a;
                if (ya7Var.L) {
                    if (i7 != 0) {
                        z0(0);
                    }
                    ya7Var.L = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                ya7Var.j();
                bv bvVar = ya7Var.f;
                if (ya7Var.V) {
                    if (bvVar.computeVerticalScrollRange() > bvVar.computeVerticalScrollExtent()) {
                        ya7Var.postDelayed(new oa7(ya7Var, (byte) 0), 0L);
                    }
                    ya7Var.V = false;
                }
                if (ya7Var.O && i7 == 0) {
                    int i8 = ya7Var.M;
                    int i9 = ya7Var.N;
                    ya7Var.O = false;
                    post(new zt(this, i8, i9, (byte) 12));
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
        switch (this.g3) {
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
        switch (this.g3) {
            case 23:
                super.onSizeChanged(i, i2, i3, i4);
                for (int i5 = 0; i5 < getChildCount(); i5++) {
                    if (getChildAt(i5) instanceof b05) {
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
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() == 0 && motionEvent.getY() < ((z32) obj).d.f3.b[0] - am.M(80.0f)) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 10:
                if (((v72) obj).V != null) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 12:
                if (((of2) obj).I) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 21:
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    am.g3(new fy3(this, (byte) 28), 250L);
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean requestFocus(int i, Rect rect) {
        switch (this.g3) {
            case 17:
                return false;
            default:
                return super.requestFocus(i, rect);
        }
    }

    @Override
    public final void requestLayout() {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 0:
                if (!((iv) obj).r) {
                    super.requestLayout();
                    return;
                }
                return;
            case 20:
                if (!((mk4) obj).o1) {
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
        switch (this.g3) {
            case 18:
                super.setAlpha(f);
                ((rj4) this.h3).invalidate();
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    private final void G1(int i) {
    }

    public bv(Object obj, Context context, ewb ewbVar, byte b) {
        super(context, ewbVar);
        this.g3 = b;
        this.h3 = obj;
    }

    public bv(byte b, Context context, Object obj) {
        super(context, null);
        this.g3 = b;
        this.h3 = obj;
    }
}
