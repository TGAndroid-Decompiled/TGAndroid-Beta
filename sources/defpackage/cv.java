package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.PhotoViewer;
public final class cv extends gg9 {
    public final byte g3;
    public final Object h3;

    public cv(p54 p54Var, Context context, n54 n54Var) {
        super(context, null);
        this.g3 = (byte) 17;
        this.h3 = p54Var;
        setNestedScrollingEnabled(true);
        setSelectorRadius(bm.M(4.0f));
        izb.l(this, 20, gyb.c6, this.o2);
        setTag(9);
        setItemAnimator(null);
        setLayoutAnimation(null);
        ys ysVar = new ys((byte) 6);
        ysVar.i1(0);
        setLayoutManager(ysVar);
        setAdapter(n54Var);
    }

    @Override
    public final boolean B1(View view) {
        switch (this.g3) {
            case 22:
                if ((view instanceof el4) && ((el4) view).getDraggingProgress() > 0.0f) {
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
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 8:
                b32 b32Var = ((o42) obj).d;
                int M = bm.M(30.0f) + b32Var.f3.b[0];
                if (!b32Var.l1) {
                    i = b32Var.T.c;
                } else {
                    i = 0;
                }
                if (f >= M + i) {
                    return true;
                }
                return false;
            case 12:
                b32 b32Var2 = ((a92) obj).d;
                int M2 = bm.M(30.0f) + b32Var2.f3.b[0];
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
                return super.K0(f);
        }
    }

    @Override
    public final boolean L0(View view) {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 3:
                if (view == ((l81) obj).X) {
                    return false;
                }
                return true;
            case 19:
                gk4 gk4Var = (gk4) obj;
                if (!gk4Var.isEnabled() || !gk4Var.K.b()) {
                    return false;
                }
                return true;
            default:
                return super.L0(view);
        }
    }

    @Override
    public final boolean N0(View view, float f, float f2) {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 2:
                return ((wz0) obj).z0(view, f, f2);
            case 19:
                if (((gk4) obj).n) {
                    int M = bm.M(6.0f);
                    RectF rectF = ((ek4) view).f;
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
        ej4 ej4Var;
        byte b = this.g3;
        Object obj = this.h3;
        cyb cybVar = this.o2;
        switch (b) {
            case 15:
                if (i == DataSettingsActivity.c0((DataSettingsActivity) obj)) {
                    return Integer.valueOf(gyb.p1(0.1f, gyb.u0(gyb.j7, cybVar)));
                }
                return Integer.valueOf(gyb.u0(gyb.c6, cybVar));
            case 18:
                ArrayList arrayList = ((nj4) obj).Q;
                if (i >= 0 && i < arrayList.size()) {
                    ej4Var = (ej4) arrayList.get(i);
                } else {
                    ej4Var = null;
                }
                if (ej4Var != null && ej4Var.l) {
                    return Integer.valueOf(gyb.p1(0.12f, gyb.u0(gyb.j7, cybVar)));
                }
                return Integer.valueOf(gyb.u0(gyb.c6, cybVar));
            case 26:
                return 0;
            default:
                return super.c1(i);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        kd kdVar;
        hh9 M;
        byte b = this.g3;
        boolean z = false;
        Object obj = this.h3;
        switch (b) {
            case 9:
                if (motionEvent.getActionMasked() == 0) {
                    i62 i62Var = (i62) obj;
                    if (motionEvent.getY() < i62Var.K0 && (kdVar = i62Var.e0) != null && kdVar.getVisibility() == 0 && (M = M(0)) != null) {
                        if (motionEvent.getY() >= bm.M(32.0f) + Math.max(0, M.a.getTop())) {
                            return false;
                        }
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 23:
                if (((dy4) obj).L) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 24:
                b15 b15Var = (b15) obj;
                if (motionEvent.getActionMasked() == 0) {
                    if (motionEvent.getY() < b15Var.I1 + b15Var.D1) {
                        z = true;
                    }
                    b15Var.K1 = z;
                    ValueAnimator valueAnimator = b15Var.M1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 26:
                if (((vd8) obj).g0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 27:
                if (motionEvent.getActionMasked() == 0 && motionEvent.getY() < ((qj6) obj).b0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r12, android.view.View r13, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void invalidate() {
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 14:
                super.invalidate();
                View view = ((ji2) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 26:
                super.invalidate();
                ((vd8) obj).invalidate();
                return;
            case 29:
                super.invalidate();
                ic8 ic8Var = ((zc8) obj).G;
                if (ic8Var != null) {
                    ic8Var.run();
                    return;
                }
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final void o0(int i) {
        switch (this.g3) {
            case 28:
                if (i == 0) {
                    ((zb7) this.h3).e.U();
                    return;
                }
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
                sj7 sj7Var = ((gw1) this.h3).b4;
                if (sj7Var != null) {
                    uv7.f(sj7Var.r).b(sj7Var, 332);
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
                sj7 sj7Var = ((gw1) this.h3).b4;
                if (sj7Var != null) {
                    bm.r(sj7Var.F);
                    uv7.f(sj7Var.r).n(sj7Var, 332);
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
                if (motionEvent.getAction() == 0 && motionEvent.getY() < ((z32) obj).d.f3.b[0] - bm.M(80.0f)) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 11:
                if (((v72) obj).V != null) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 13:
                if (((xf2) obj).I) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 16:
                kz3 kz3Var = (kz3) obj;
                boolean h = iz2.e().h(motionEvent, kz3Var.b, kz3Var.f, this.o2);
                if (super.onInterceptTouchEvent(motionEvent) || h) {
                    return true;
                }
                return false;
            case 17:
                if (getParent() != null && getParent().getParent() != null) {
                    ViewParent parent = getParent().getParent();
                    if (canScrollHorizontally(-1) || canScrollHorizontally(1)) {
                        z = true;
                    }
                    parent.requestDisallowInterceptTouchEvent(z);
                    ((p54) obj).h.requestDisallowInterceptTouchEvent(true);
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 23:
                if (((dy4) obj).L) {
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
        db7 db7Var;
        byte b = this.g3;
        int i6 = 0;
        Object obj = this.h3;
        switch (b) {
            case 2:
                ((wz0) obj).y0();
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 5:
                ih1 ih1Var = (ih1) obj;
                if (ih1Var.w != null && ih1Var.y != null && (i5 = ih1Var.O0) >= 0) {
                    if (ih1Var.N0 != 0) {
                        while (true) {
                            fh1 fh1Var = ih1Var.F;
                            if (i6 < fh1Var.d) {
                                if (i6 >= fh1Var.f && i6 < fh1Var.h) {
                                    ArrayList arrayList = fh1Var.n.q0;
                                    db7Var = (db7) arrayList.get((arrayList.size() - (i6 - fh1Var.f)) - 1);
                                } else {
                                    db7Var = null;
                                }
                                if (db7Var != null && db7Var.T == ih1Var.N0) {
                                    i5 = i6;
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                    ih1Var.y.h1(i5, ih1Var.P0, true);
                    ih1Var.O0 = -1;
                    ih1Var.N0 = 0L;
                }
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 7:
                super.onLayout(z, i, i2, i3, i4);
                PhotoViewer.r0().r();
                return;
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                i62 i62Var = (i62) obj;
                i62Var.A0();
                i62Var.x0();
                return;
            case 24:
                super.onLayout(z, i, i2, i3, i4);
                ((b15) obj).G0();
                return;
            case 28:
                zb7 zb7Var = (zb7) obj;
                int i7 = zb7Var.a;
                if (zb7Var.L) {
                    if (i7 != 0) {
                        A0(0);
                    }
                    zb7Var.L = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                zb7Var.j();
                cv cvVar = zb7Var.f;
                if (zb7Var.V) {
                    if (cvVar.computeVerticalScrollRange() > cvVar.computeVerticalScrollExtent()) {
                        zb7Var.postDelayed(new qb7(zb7Var, (byte) 0), 0L);
                    }
                    zb7Var.V = false;
                }
                if (zb7Var.O && i7 == 0) {
                    int i8 = zb7Var.M;
                    int i9 = zb7Var.N;
                    zb7Var.O = false;
                    post(new au(this, i8, i9, (byte) 12));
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
            case 26:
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
            case 24:
                super.onSizeChanged(i, i2, i3, i4);
                for (int i5 = 0; i5 < getChildCount(); i5++) {
                    if (getChildAt(i5) instanceof w05) {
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
                if (motionEvent.getAction() == 0 && motionEvent.getY() < ((z32) obj).d.f3.b[0] - bm.M(80.0f)) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 11:
                if (((v72) obj).V != null) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 13:
                if (((xf2) obj).I) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 22:
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    bm.g3(new wy3(this, (byte) 28), 250L);
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void p0(int i) {
        boolean z;
        byte b = this.g3;
        Object obj = this.h3;
        switch (b) {
            case 11:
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
            case 12:
                return;
            case 28:
                ((zb7) obj).e.F();
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean requestFocus(int i, Rect rect) {
        switch (this.g3) {
            case 18:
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
                if (!((jv) obj).r) {
                    super.requestLayout();
                    return;
                }
                return;
            case 10:
                if (!((ChatAttachAlertPhotoLayout) obj).V0) {
                    super.requestLayout();
                    return;
                }
                return;
            case 21:
                if (!((bl4) obj).o1) {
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
            case 19:
                super.setAlpha(f);
                ((gk4) this.h3).invalidate();
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    private final void G1(int i) {
    }

    public cv(Object obj, Context context, cyb cybVar, byte b) {
        super(context, cybVar);
        this.g3 = b;
        this.h3 = obj;
    }

    public cv(byte b, Context context, Object obj) {
        super(context, null);
        this.g3 = b;
        this.h3 = obj;
    }
}
