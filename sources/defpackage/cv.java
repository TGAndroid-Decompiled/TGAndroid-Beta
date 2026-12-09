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
public final class cv extends hf9 {
    public final byte g3;
    public final Object h3;

    public cv(a54 a54Var, Context context, y44 y44Var) {
        super(context, null);
        this.g3 = (byte) 16;
        this.h3 = a54Var;
        setNestedScrollingEnabled(true);
        setSelectorRadius(bm.M(4.0f));
        lxb.l(this, 20, nwb.i6, this.o2);
        setTag(9);
        setItemAnimator(null);
        setLayoutAnimation(null);
        xs xsVar = new xs((byte) 6);
        xsVar.i1(0);
        setLayoutManager(xsVar);
        setAdapter(y44Var);
    }

    @Override
    public final boolean B1(View view) {
        switch (this.g3) {
            case 21:
                if ((view instanceof qk4) && ((qk4) view).getDraggingProgress() > 0.0f) {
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
                f32 f32Var = ((s42) obj).d;
                int M = bm.M(30.0f) + f32Var.f3.b[0];
                if (!f32Var.l1) {
                    i = f32Var.T.c;
                } else {
                    i = 0;
                }
                if (f >= M + i) {
                    return true;
                }
                return false;
            case 11:
                f32 f32Var2 = ((c92) obj).d;
                int M2 = bm.M(30.0f) + f32Var2.f3.b[0];
                if (!f32Var2.l1) {
                    i2 = f32Var2.T.c;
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
                    int M = bm.M(6.0f);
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
        qi4 qi4Var;
        byte b = this.g3;
        Object obj = this.h3;
        iwb iwbVar = this.o2;
        switch (b) {
            case 14:
                if (i == DataSettingsActivity.b0((DataSettingsActivity) obj)) {
                    return Integer.valueOf(nwb.r1(0.1f, nwb.w0(nwb.p7, iwbVar)));
                }
                return Integer.valueOf(nwb.w0(nwb.i6, iwbVar));
            case 17:
                ArrayList arrayList = ((zi4) obj).Q;
                if (i >= 0 && i < arrayList.size()) {
                    qi4Var = (qi4) arrayList.get(i);
                } else {
                    qi4Var = null;
                }
                if (qi4Var != null && qi4Var.l) {
                    return Integer.valueOf(nwb.r1(0.12f, nwb.w0(nwb.p7, iwbVar)));
                }
                return Integer.valueOf(nwb.w0(nwb.i6, iwbVar));
            case 25:
                return 0;
            default:
                return super.b1(i);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        kd kdVar;
        ig9 L;
        byte b = this.g3;
        boolean z = true;
        Object obj = this.h3;
        switch (b) {
            case 9:
                if (motionEvent.getActionMasked() == 0) {
                    l62 l62Var = (l62) obj;
                    if (motionEvent.getY() < l62Var.K0 && (kdVar = l62Var.e0) != null && kdVar.getVisibility() == 0 && (L = L(0)) != null && motionEvent.getY() >= bm.M(32.0f) + Math.max(0, L.a.getTop())) {
                        return false;
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 22:
                if (((mx4) obj).L) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 23:
                g05 g05Var = (g05) obj;
                if (motionEvent.getActionMasked() == 0) {
                    if (motionEvent.getY() >= g05Var.H1 + g05Var.C1) {
                        z = false;
                    }
                    g05Var.J1 = z;
                    ValueAnimator valueAnimator = g05Var.L1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                if (((wc8) obj).g0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 26:
                if (motionEvent.getActionMasked() == 0 && motionEvent.getY() < ((qi6) obj).b0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 29:
                nc9 nc9Var = (nc9) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (motionEvent.getAction() == 1 && nc9Var.getPullingLeftProgress() > 0.95f) {
                        nc9Var.o();
                    } else if (nc9Var.C0 != 0.0f) {
                        ValueAnimator valueAnimator2 = nc9Var.z0;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(nc9Var.C0, 0.0f);
                        nc9Var.z0 = ofFloat;
                        ofFloat.addUpdateListener(new f09(nc9Var, (byte) 9));
                        nc9Var.z0.setDuration(150L);
                        nc9Var.z0.start();
                    }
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
            case 13:
                super.invalidate();
                View view = ((ai2) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 25:
                super.invalidate();
                ((wc8) obj).invalidate();
                return;
            case 28:
                super.invalidate();
                jb8 jb8Var = ((ac8) obj).G;
                if (jb8Var != null) {
                    jb8Var.run();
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
                    ((lb7) this.h3).e.U();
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
                y72 y72Var = (y72) obj;
                y72Var.invalidate();
                y72Var.d.q1(y72Var, i);
                x72 x72Var = y72Var.M;
                boolean z2 = true;
                int i2 = 0;
                if (x72Var.y == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    boolean[] d = x72Var.d();
                    if (d.length == x72Var.y.length) {
                        while (true) {
                            if (i2 < d.length) {
                                if (d[i2] == x72Var.y[i2]) {
                                    i2++;
                                }
                            } else {
                                z2 = z;
                            }
                        }
                    }
                    z = z2;
                } else {
                    x72Var.y = x72Var.d();
                }
                if (z) {
                    x72Var.invalidate();
                    return;
                }
                return;
            case 11:
                return;
            case 27:
                ((lb7) obj).e.F();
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
                bj7 bj7Var = ((kw1) this.h3).b4;
                if (bj7Var != null) {
                    dv7.f(bj7Var.r).b(bj7Var, 332);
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
                bj7 bj7Var = ((kw1) this.h3).b4;
                if (bj7Var != null) {
                    bm.r(bj7Var.F);
                    dv7.f(bj7Var.r).n(bj7Var, 332);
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
                if (motionEvent.getAction() == 0 && motionEvent.getY() < ((d42) obj).d.f3.b[0] - bm.M(80.0f)) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 10:
                if (((y72) obj).V != null) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 12:
                if (((pf2) obj).I) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 15:
                vy3 vy3Var = (vy3) obj;
                boolean h = yy2.e().h(motionEvent, vy3Var.b, vy3Var.f, this.o2);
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
                    ((a54) obj).h.requestDisallowInterceptTouchEvent(true);
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 22:
                if (((mx4) obj).L) {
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
        pa7 pa7Var;
        byte b = this.g3;
        int i6 = 0;
        Object obj = this.h3;
        switch (b) {
            case 2:
                ((wz0) obj).y0();
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 5:
                hh1 hh1Var = (hh1) obj;
                if (hh1Var.w != null && hh1Var.y != null && (i5 = hh1Var.O0) >= 0) {
                    if (hh1Var.N0 != 0) {
                        while (true) {
                            eh1 eh1Var = hh1Var.F;
                            if (i6 < eh1Var.d) {
                                if (i6 >= eh1Var.f && i6 < eh1Var.h) {
                                    ArrayList arrayList = eh1Var.n.q0;
                                    pa7Var = (pa7) arrayList.get((arrayList.size() - (i6 - eh1Var.f)) - 1);
                                } else {
                                    pa7Var = null;
                                }
                                if (pa7Var != null && pa7Var.T == hh1Var.N0) {
                                    i5 = i6;
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                    hh1Var.y.h1(i5, hh1Var.P0, true);
                    hh1Var.O0 = -1;
                    hh1Var.N0 = 0L;
                }
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 7:
                super.onLayout(z, i, i2, i3, i4);
                PhotoViewer.r0().s();
                return;
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                l62 l62Var = (l62) obj;
                l62Var.z0();
                l62Var.w0();
                return;
            case 23:
                super.onLayout(z, i, i2, i3, i4);
                ((g05) obj).E0();
                return;
            case 27:
                lb7 lb7Var = (lb7) obj;
                int i7 = lb7Var.a;
                if (lb7Var.L) {
                    if (i7 != 0) {
                        z0(0);
                    }
                    lb7Var.L = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                lb7Var.j();
                cv cvVar = lb7Var.f;
                if (lb7Var.V) {
                    if (cvVar.computeVerticalScrollRange() > cvVar.computeVerticalScrollExtent()) {
                        lb7Var.postDelayed(new cb7(lb7Var, (byte) 0), 0L);
                    }
                    lb7Var.V = false;
                }
                if (lb7Var.O && i7 == 0) {
                    int i8 = lb7Var.M;
                    int i9 = lb7Var.N;
                    lb7Var.O = false;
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
                if (motionEvent.getAction() == 0 && motionEvent.getY() < ((d42) obj).d.f3.b[0] - bm.M(80.0f)) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 10:
                if (((y72) obj).V != null) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 12:
                if (((pf2) obj).I) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 21:
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    bm.g3(new ok4(this, (byte) 0), 250L);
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
                if (!((jv) obj).r) {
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

    public cv(Object obj, Context context, iwb iwbVar, byte b) {
        super(context, iwbVar);
        this.g3 = b;
        this.h3 = obj;
    }

    public cv(byte b, Context context, Object obj) {
        super(context, null);
        this.g3 = b;
        this.h3 = obj;
    }
}
