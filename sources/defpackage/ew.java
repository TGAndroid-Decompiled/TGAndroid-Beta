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
public final class ew extends uo9 {
    public final byte i3;
    public final Object j3;

    public ew(p94 p94Var, Context context, n94 n94Var) {
        super(context, null);
        this.i3 = (byte) 16;
        this.j3 = p94Var;
        setNestedScrollingEnabled(true);
        setSelectorRadius(cn.M(4.0f));
        n9c.l(this, 20, l8c.c6, this.r2);
        setTag(9);
        setItemAnimator(null);
        setLayoutAnimation(null);
        au auVar = new au((byte) 6);
        auVar.i1(0);
        setLayoutManager(auVar);
        setAdapter(n94Var);
    }

    @Override
    public final boolean C1(View view) {
        switch (this.i3) {
            case 21:
                if ((view instanceof cq4) && ((cq4) view).getDraggingProgress() > 0.0f) {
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
                a52 a52Var = ((n62) obj).d;
                int M = cn.M(30.0f) + a52Var.i3.b[0];
                if (!a52Var.o1) {
                    i = a52Var.W.c;
                } else {
                    i = 0;
                }
                if (f >= M + i) {
                    return true;
                }
                return false;
            case 11:
                a52 a52Var2 = ((ab2) obj).d;
                int M2 = cn.M(30.0f) + a52Var2.i3.b[0];
                if (!a52Var2.o1) {
                    i2 = a52Var2.W.c;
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
                if (view == ((da1) obj).a0) {
                    return false;
                }
                return true;
            case 18:
                bp4 bp4Var = (bp4) obj;
                if (!bp4Var.isEnabled() || !bp4Var.N.b()) {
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
                return ((k11) obj).A0(view, f, f2);
            case 18:
                if (((bp4) obj).n) {
                    int M = cn.M(6.0f);
                    RectF rectF = ((zo4) view).f;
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
        yn4 yn4Var;
        byte b = this.i3;
        Object obj = this.j3;
        h8c h8cVar = this.r2;
        switch (b) {
            case 14:
                if (i == DataSettingsActivity.i0((DataSettingsActivity) obj)) {
                    return Integer.valueOf(l8c.q1(0.1f, l8c.u0(l8c.j7, h8cVar)));
                }
                return Integer.valueOf(l8c.u0(l8c.c6, h8cVar));
            case 17:
                ArrayList arrayList = ((go4) obj).T;
                if (i >= 0 && i < arrayList.size()) {
                    yn4Var = (yn4) arrayList.get(i);
                } else {
                    yn4Var = null;
                }
                if (yn4Var != null && yn4Var.l) {
                    return Integer.valueOf(l8c.q1(0.12f, l8c.u0(l8c.j7, h8cVar)));
                }
                return Integer.valueOf(l8c.u0(l8c.c6, h8cVar));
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
        vp9 N;
        byte b = this.i3;
        boolean z = true;
        Object obj = this.j3;
        switch (b) {
            case 9:
                if (motionEvent.getActionMasked() == 0) {
                    h82 h82Var = (h82) obj;
                    if (motionEvent.getY() < h82Var.N0 && (meVar = h82Var.h0) != null && meVar.getVisibility() == 0 && (N = N(0)) != null && motionEvent.getY() >= cn.M(32.0f) + Math.max(0, N.a.getTop())) {
                        return false;
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 22:
                if (((i35) obj).O) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 23:
                j65 j65Var = (j65) obj;
                if (motionEvent.getActionMasked() == 0) {
                    if (motionEvent.getY() >= j65Var.L1 + j65Var.G1) {
                        z = false;
                    }
                    j65Var.N1 = z;
                    ValueAnimator valueAnimator = j65Var.P1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                if (((yl8) obj).j0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 26:
                if (motionEvent.getActionMasked() == 0 && motionEvent.getY() < ((eq6) obj).e0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 29:
                bm9 bm9Var = (bm9) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (motionEvent.getAction() == 1 && bm9Var.getPullingLeftProgress() > 0.95f) {
                        bm9Var.o();
                    } else if (bm9Var.F0 != 0.0f) {
                        ValueAnimator valueAnimator2 = bm9Var.C0;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(bm9Var.F0, 0.0f);
                        bm9Var.C0 = ofFloat;
                        ofFloat.addUpdateListener(new f99(bm9Var, (byte) 10));
                        bm9Var.C0.setDuration(150L);
                        bm9Var.C0.start();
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
                View view = ((qk2) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 25:
                super.invalidate();
                ((yl8) obj).invalidate();
                return;
            case 28:
                super.invalidate();
                mk8 mk8Var = ((cl8) obj).J;
                if (mk8Var != null) {
                    mk8Var.run();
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
                tq7 tq7Var = ((yx1) this.j3).f4;
                if (tq7Var != null) {
                    j38.f(tq7Var.r).b(tq7Var, 336);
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
                tq7 tq7Var = ((yx1) this.j3).f4;
                if (tq7Var != null) {
                    cn.r(tq7Var.I);
                    j38.f(tq7Var.r).n(tq7Var, 336);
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
                if (motionEvent.getAction() == 0 && motionEvent.getY() < ((y52) obj).d.i3.b[0] - cn.M(80.0f)) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 10:
                if (((v92) obj).b0 != null) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 12:
                if (((di2) obj).L) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 15:
                m34 m34Var = (m34) obj;
                boolean h = p13.e().h(motionEvent, m34Var.b, m34Var.f, this.r2);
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
                    ((p94) obj).h.requestDisallowInterceptTouchEvent(true);
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 22:
                if (((i35) obj).O) {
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
        fi7 fi7Var;
        byte b = this.i3;
        int i6 = 0;
        Object obj = this.j3;
        switch (b) {
            case 2:
                ((k11) obj).z0();
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 5:
                aj1 aj1Var = (aj1) obj;
                if (aj1Var.w != null && aj1Var.y != null && (i5 = aj1Var.R0) >= 0) {
                    if (aj1Var.Q0 != 0) {
                        while (true) {
                            xi1 xi1Var = aj1Var.I;
                            if (i6 < xi1Var.d) {
                                if (i6 >= xi1Var.f && i6 < xi1Var.h) {
                                    ArrayList arrayList = xi1Var.n.t0;
                                    fi7Var = (fi7) arrayList.get((arrayList.size() - (i6 - xi1Var.f)) - 1);
                                } else {
                                    fi7Var = null;
                                }
                                if (fi7Var != null && fi7Var.T == aj1Var.Q0) {
                                    i5 = i6;
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                    aj1Var.y.h1(i5, aj1Var.S0, true);
                    aj1Var.R0 = -1;
                    aj1Var.Q0 = 0L;
                }
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 7:
                super.onLayout(z, i, i2, i3, i4);
                PhotoViewer.r0().t();
                return;
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                h82 h82Var = (h82) obj;
                h82Var.A0();
                h82Var.x0();
                return;
            case 23:
                super.onLayout(z, i, i2, i3, i4);
                ((j65) obj).H0();
                return;
            case 27:
                aj7 aj7Var = (aj7) obj;
                int i7 = aj7Var.a;
                if (aj7Var.O) {
                    if (i7 != 0) {
                        B0(0);
                    }
                    aj7Var.O = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                aj7Var.j();
                ew ewVar = aj7Var.f;
                if (aj7Var.b0) {
                    if (ewVar.computeVerticalScrollRange() > ewVar.computeVerticalScrollExtent()) {
                        aj7Var.postDelayed(new ri7(aj7Var, (byte) 0), 0L);
                    }
                    aj7Var.b0 = false;
                }
                if (aj7Var.R && i7 == 0) {
                    int i8 = aj7Var.P;
                    int i9 = aj7Var.Q;
                    aj7Var.R = false;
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
                    if (getChildAt(i5) instanceof e65) {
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
                if (motionEvent.getAction() == 0 && motionEvent.getY() < ((y52) obj).d.i3.b[0] - cn.M(80.0f)) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 10:
                if (((v92) obj).b0 != null) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 12:
                if (((di2) obj).L) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 21:
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    cn.h3(new dp4(this, (byte) 2), 250L);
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
                    ((aj7) this.j3).e.U();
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
                v92 v92Var = (v92) obj;
                v92Var.invalidate();
                v92Var.d.q1(v92Var, i);
                u92 u92Var = v92Var.P;
                boolean z2 = true;
                int i2 = 0;
                if (u92Var.y == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    boolean[] d = u92Var.d();
                    if (d.length == u92Var.y.length) {
                        while (true) {
                            if (i2 < d.length) {
                                if (d[i2] == u92Var.y[i2]) {
                                    i2++;
                                }
                            } else {
                                z2 = z;
                            }
                        }
                    }
                    z = z2;
                } else {
                    u92Var.y = u92Var.d();
                }
                if (z) {
                    u92Var.invalidate();
                    return;
                }
                return;
            case 11:
                return;
            case 27:
                ((aj7) obj).e.F();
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
                if (!((zp4) obj).r1) {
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
                ((bp4) this.j3).invalidate();
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    private final void H1(int i) {
    }

    public ew(Object obj, Context context, h8c h8cVar, byte b) {
        super(context, h8cVar);
        this.i3 = b;
        this.j3 = obj;
    }

    public ew(byte b, Context context, Object obj) {
        super(context, null);
        this.i3 = b;
        this.j3 = obj;
    }
}
