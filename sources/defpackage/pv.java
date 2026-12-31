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
public final class pv extends rb9 {
    public final byte i3;
    public final Object j3;

    public pv(w34 w34Var, Context context, u34 u34Var) {
        super(context, null);
        this.i3 = (byte) 16;
        this.j3 = w34Var;
        setNestedScrollingEnabled(true);
        setSelectorRadius(pm.M(4.0f));
        bwe.l(this, 20, ave.c6, this.r2);
        setTag(9);
        setItemAnimator(null);
        setLayoutAnimation(null);
        nt ntVar = new nt((byte) 6);
        ntVar.i1(0);
        setLayoutManager(ntVar);
        setAdapter(u34Var);
    }

    @Override
    public final boolean C1(View view) {
        switch (this.i3) {
            case 21:
                if ((view instanceof nj4) && ((nj4) view).getDraggingProgress() > 0.0f) {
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
                s12 s12Var = ((f32) obj).d;
                int M = pm.M(30.0f) + s12Var.i3.b[0];
                if (!s12Var.o1) {
                    i = s12Var.W.c;
                } else {
                    i = 0;
                }
                if (f >= M + i) {
                    return true;
                }
                return false;
            case 11:
                s12 s12Var2 = ((n72) obj).d;
                int M2 = pm.M(30.0f) + s12Var2.i3.b[0];
                if (!s12Var2.o1) {
                    i2 = s12Var2.W.c;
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
                if (view == ((h81) obj).a0) {
                    return false;
                }
                return true;
            case 18:
                qi4 qi4Var = (qi4) obj;
                if (!qi4Var.isEnabled() || !qi4Var.N.c()) {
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
                return ((sz0) obj).z0(view, f, f2);
            case 18:
                if (((qi4) obj).n) {
                    int M = pm.M(6.0f);
                    RectF rectF = ((oi4) view).f;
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
        th4 th4Var;
        byte b = this.i3;
        Object obj = this.j3;
        wue wueVar = this.r2;
        switch (b) {
            case 14:
                if (i == DataSettingsActivity.i0((DataSettingsActivity) obj)) {
                    return Integer.valueOf(ave.q1(0.1f, ave.u0(ave.j7, wueVar)));
                }
                return Integer.valueOf(ave.u0(ave.c6, wueVar));
            case 17:
                ArrayList arrayList = ((yh4) obj).T;
                if (i >= 0 && i < arrayList.size()) {
                    th4Var = (th4) arrayList.get(i);
                } else {
                    th4Var = null;
                }
                if (th4Var != null && th4Var.l) {
                    return Integer.valueOf(ave.q1(0.12f, ave.u0(ave.j7, wueVar)));
                }
                return Integer.valueOf(ave.u0(ave.c6, wueVar));
            case 27:
                return 0;
            default:
                return super.d1(i);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pv.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ke keVar;
        rc9 N;
        byte b = this.i3;
        boolean z = false;
        Object obj = this.j3;
        switch (b) {
            case 9:
                if (motionEvent.getActionMasked() == 0) {
                    x42 x42Var = (x42) obj;
                    if (motionEvent.getY() < x42Var.N0 && (keVar = x42Var.h0) != null && keVar.getVisibility() == 0 && (N = N(0)) != null) {
                        if (motionEvent.getY() >= pm.M(32.0f) + Math.max(0, N.a.getTop())) {
                            return false;
                        }
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 22:
                if (((nw4) obj).O) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 23:
                nz4 nz4Var = (nz4) obj;
                if (motionEvent.getActionMasked() == 0) {
                    if (motionEvent.getY() < nz4Var.A0() + nz4Var.O1) {
                        z = true;
                    }
                    nz4Var.Q1 = z;
                    ValueAnimator valueAnimator = nz4Var.S1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 27:
                if (((ra8) obj).j0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 28:
                if (motionEvent.getActionMasked() == 0 && motionEvent.getY() < ((vg6) obj).e0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r17, android.view.View r18, long r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pv.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void invalidate() {
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 13:
                super.invalidate();
                View view = ((ig2) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 27:
                super.invalidate();
                ((ra8) obj).invalidate();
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
                kg7 kg7Var = ((wu1) this.j3).f4;
                if (kg7Var != null) {
                    ws7.f(kg7Var.r).b(kg7Var, 336);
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
                kg7 kg7Var = ((wu1) this.j3).f4;
                if (kg7Var != null) {
                    pm.r(kg7Var.I);
                    ws7.f(kg7Var.r).n(kg7Var, 336);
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
                if (motionEvent.getAction() == 0 && motionEvent.getY() < ((q22) obj).d.i3.b[0] - pm.M(80.0f)) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 10:
                if (((k62) obj).b0 != null) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 12:
                if (((ce2) obj).L) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 15:
                oy3 oy3Var = (oy3) obj;
                boolean h = zw2.e().h(motionEvent, oy3Var.b, oy3Var.f, this.r2);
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
                if (((nw4) obj).O) {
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
        byte b = this.i3;
        int i6 = 0;
        Object obj = this.j3;
        switch (b) {
            case 2:
                ((sz0) obj).y0();
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 5:
                vg1 vg1Var = (vg1) obj;
                if (vg1Var.w != null && vg1Var.y != null && (i5 = vg1Var.R0) >= 0) {
                    if (vg1Var.Q0 != 0) {
                        while (true) {
                            tg1 tg1Var = vg1Var.I;
                            if (i6 < tg1Var.d) {
                                if (i6 >= tg1Var.f && i6 < tg1Var.h) {
                                    ArrayList arrayList = tg1Var.n.t0;
                                    z77Var = (z77) arrayList.get((arrayList.size() - (i6 - tg1Var.f)) - 1);
                                } else {
                                    z77Var = null;
                                }
                                if (z77Var != null && z77Var.T == vg1Var.Q0) {
                                    i5 = i6;
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                    vg1Var.y.h1(i5, vg1Var.S0, true);
                    vg1Var.R0 = -1;
                    vg1Var.Q0 = 0L;
                }
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 7:
                super.onLayout(z, i, i2, i3, i4);
                PhotoViewer.q0().s();
                return;
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                x42 x42Var = (x42) obj;
                x42Var.z0();
                x42Var.w0();
                return;
            case 23:
                super.onLayout(z, i, i2, i3, i4);
                nz4 nz4Var = (nz4) obj;
                ValueAnimator valueAnimator = nz4Var.J1;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    G1();
                }
                nz4Var.F0();
                return;
            case 29:
                s87 s87Var = (s87) obj;
                int i7 = s87Var.a;
                if (s87Var.O) {
                    if (i7 != 0) {
                        B0(0);
                    }
                    s87Var.O = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                s87Var.j();
                pv pvVar = s87Var.f;
                if (s87Var.b0) {
                    if (pvVar.computeVerticalScrollRange() > pvVar.computeVerticalScrollExtent()) {
                        s87Var.postDelayed(new k87(s87Var, (byte) 0), 0L);
                    }
                    s87Var.b0 = false;
                }
                if (s87Var.R && i7 == 0) {
                    int i8 = s87Var.P;
                    int i9 = s87Var.Q;
                    s87Var.R = false;
                    post(new nu(this, i8, i9, (byte) 11));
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
                    if (getChildAt(i5) instanceof jz4) {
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
                if (motionEvent.getAction() == 0 && motionEvent.getY() < ((q22) obj).d.i3.b[0] - pm.M(80.0f)) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 10:
                if (((k62) obj).b0 != null) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 12:
                if (((ce2) obj).L) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 21:
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    pm.i3(new lj4(this, (byte) 0), 250L);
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
                    ((s87) this.j3).e.U();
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
                k62 k62Var = (k62) obj;
                k62Var.invalidate();
                k62Var.d.q1(k62Var, i);
                j62 j62Var = k62Var.P;
                boolean z2 = true;
                int i2 = 0;
                if (j62Var.y == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    boolean[] d = j62Var.d();
                    if (d.length == j62Var.y.length) {
                        while (true) {
                            if (i2 < d.length) {
                                if (d[i2] == j62Var.y[i2]) {
                                    i2++;
                                }
                            } else {
                                z2 = z;
                            }
                        }
                    }
                    z = z2;
                } else {
                    j62Var.y = j62Var.d();
                }
                if (z) {
                    j62Var.invalidate();
                    return;
                }
                return;
            case 11:
                return;
            case 29:
                ((s87) obj).e.F();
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
                if (!((uv) obj).r) {
                    super.requestLayout();
                    return;
                }
                return;
            case 20:
                if (!((jj4) obj).r1) {
                    super.requestLayout();
                    return;
                }
                return;
            case 26:
                if (!((oz5) obj).s1) {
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
                ((qi4) this.j3).invalidate();
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    private final void I1(int i) {
    }

    public pv(Object obj, Context context, wue wueVar, byte b) {
        super(context, wueVar);
        this.i3 = b;
        this.j3 = obj;
    }

    public pv(byte b, Context context, Object obj) {
        super(context, null);
        this.i3 = b;
        this.j3 = obj;
    }
}
