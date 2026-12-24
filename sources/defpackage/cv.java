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
public final class cv extends bi9 {
    public final byte f3;
    public final Object g3;

    public cv(n54 n54Var, Context context, l54 l54Var) {
        super(context, null);
        this.f3 = (byte) 16;
        this.g3 = n54Var;
        setNestedScrollingEnabled(true);
        setSelectorRadius(bm.M(4.0f));
        r1c.l(this, 20, p0c.c6, this.o2);
        setTag(9);
        setItemAnimator(null);
        setLayoutAnimation(null);
        ys ysVar = new ys((byte) 6);
        ysVar.i1(0);
        setLayoutManager(ysVar);
        setAdapter(l54Var);
    }

    @Override
    public final boolean C1(View view) {
        switch (this.f3) {
            case 21:
                if ((view instanceof bl4) && ((bl4) view).getDraggingProgress() > 0.0f) {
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
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 8:
                u22 u22Var = ((i42) obj).d;
                int M = bm.M(30.0f) + u22Var.f3.b[0];
                if (!u22Var.l1) {
                    i = u22Var.T.c;
                } else {
                    i = 0;
                }
                if (f >= M + i) {
                    return true;
                }
                return false;
            case 11:
                u22 u22Var2 = ((v82) obj).d;
                int M2 = bm.M(30.0f) + u22Var2.f3.b[0];
                if (!u22Var2.l1) {
                    i2 = u22Var2.T.c;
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
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 3:
                if (view == ((i81) obj).X) {
                    return false;
                }
                return true;
            case 18:
                ck4 ck4Var = (ck4) obj;
                if (!ck4Var.isEnabled() || !ck4Var.K.b()) {
                    return false;
                }
                return true;
            default:
                return super.M0(view);
        }
    }

    @Override
    public final boolean O0(View view, float f, float f2) {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 2:
                return ((sz0) obj).A0(view, f, f2);
            case 18:
                if (((ck4) obj).n) {
                    int M = bm.M(6.0f);
                    RectF rectF = ((ak4) view).f;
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
        cj4 cj4Var;
        byte b = this.f3;
        Object obj = this.g3;
        k0c k0cVar = this.o2;
        switch (b) {
            case 14:
                if (i == DataSettingsActivity.b0((DataSettingsActivity) obj)) {
                    return Integer.valueOf(p0c.p1(0.1f, p0c.u0(p0c.j7, k0cVar)));
                }
                return Integer.valueOf(p0c.u0(p0c.c6, k0cVar));
            case 17:
                ArrayList arrayList = ((kj4) obj).Q;
                if (i >= 0 && i < arrayList.size()) {
                    cj4Var = (cj4) arrayList.get(i);
                } else {
                    cj4Var = null;
                }
                if (cj4Var != null && cj4Var.l) {
                    return Integer.valueOf(p0c.p1(0.12f, p0c.u0(p0c.j7, k0cVar)));
                }
                return Integer.valueOf(p0c.u0(p0c.c6, k0cVar));
            case 25:
                return 0;
            default:
                return super.d1(i);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        kd kdVar;
        cj9 N;
        byte b = this.f3;
        boolean z = true;
        Object obj = this.g3;
        switch (b) {
            case 9:
                if (motionEvent.getActionMasked() == 0) {
                    c62 c62Var = (c62) obj;
                    if (motionEvent.getY() < c62Var.K0 && (kdVar = c62Var.e0) != null && kdVar.getVisibility() == 0 && (N = N(0)) != null && motionEvent.getY() >= bm.M(32.0f) + Math.max(0, N.a.getTop())) {
                        return false;
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 22:
                if (((hy4) obj).L) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 23:
                i15 i15Var = (i15) obj;
                if (motionEvent.getActionMasked() == 0) {
                    if (motionEvent.getY() >= i15Var.I1 + i15Var.D1) {
                        z = false;
                    }
                    i15Var.K1 = z;
                    ValueAnimator valueAnimator = i15Var.M1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            case 25:
                if (((kf8) obj).g0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 26:
                if (motionEvent.getActionMasked() == 0 && motionEvent.getY() < ((ck6) obj).b0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 29:
                hf9 hf9Var = (hf9) obj;
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (motionEvent.getAction() == 1 && hf9Var.getPullingLeftProgress() > 0.95f) {
                        hf9Var.o();
                    } else if (hf9Var.C0 != 0.0f) {
                        ValueAnimator valueAnimator2 = hf9Var.z0;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(hf9Var.C0, 0.0f);
                        hf9Var.z0 = ofFloat;
                        ofFloat.addUpdateListener(new s39(hf9Var, (byte) 8));
                        hf9Var.z0.setDuration(150L);
                        hf9Var.z0.start();
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean drawChild(android.graphics.Canvas r11, android.view.View r12, long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    @Override
    public final void invalidate() {
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 13:
                super.invalidate();
                View view = ((ji2) obj).fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 25:
                super.invalidate();
                ((kf8) obj).invalidate();
                return;
            case 28:
                super.invalidate();
                xd8 xd8Var = ((ne8) obj).G;
                if (xd8Var != null) {
                    xd8Var.run();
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
        switch (this.f3) {
            case 6:
                super.onAttachedToWindow();
                tk7 tk7Var = ((zv1) this.g3).c4;
                if (tk7Var != null) {
                    xw7.f(tk7Var.r).b(tk7Var, 335);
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
                tk7 tk7Var = ((zv1) this.g3).c4;
                if (tk7Var != null) {
                    bm.r(tk7Var.F);
                    xw7.f(tk7Var.r).n(tk7Var, 335);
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
                if (motionEvent.getAction() == 0 && motionEvent.getY() < ((t32) obj).d.f3.b[0] - bm.M(80.0f)) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 10:
                if (((q72) obj).V != null) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 12:
                if (((xf2) obj).I) {
                    return false;
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 15:
                jz3 jz3Var = (jz3) obj;
                boolean h = fz2.e().h(motionEvent, jz3Var.b, jz3Var.f, this.o2);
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
                    ((n54) obj).h.requestDisallowInterceptTouchEvent(true);
                }
                return super.onInterceptTouchEvent(motionEvent);
            case 22:
                if (((hy4) obj).L) {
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
        fc7 fc7Var;
        byte b = this.f3;
        int i6 = 0;
        Object obj = this.g3;
        switch (b) {
            case 2:
                ((sz0) obj).z0();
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
                                    fc7Var = (fc7) arrayList.get((arrayList.size() - (i6 - ch1Var.f)) - 1);
                                } else {
                                    fc7Var = null;
                                }
                                if (fc7Var != null && fc7Var.T == fh1Var.N0) {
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
                PhotoViewer.s0().s();
                return;
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                c62 c62Var = (c62) obj;
                c62Var.A0();
                c62Var.x0();
                return;
            case 23:
                super.onLayout(z, i, i2, i3, i4);
                ((i15) obj).H0();
                return;
            case 27:
                bd7 bd7Var = (bd7) obj;
                int i7 = bd7Var.a;
                if (bd7Var.L) {
                    if (i7 != 0) {
                        B0(0);
                    }
                    bd7Var.L = false;
                }
                super.onLayout(z, i, i2, i3, i4);
                bd7Var.j();
                cv cvVar = bd7Var.f;
                if (bd7Var.V) {
                    if (cvVar.computeVerticalScrollRange() > cvVar.computeVerticalScrollExtent()) {
                        bd7Var.postDelayed(new sc7(bd7Var, (byte) 0), 0L);
                    }
                    bd7Var.V = false;
                }
                if (bd7Var.O && i7 == 0) {
                    int i8 = bd7Var.M;
                    int i9 = bd7Var.N;
                    bd7Var.O = false;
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
        switch (this.f3) {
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
        switch (this.f3) {
            case 23:
                super.onSizeChanged(i, i2, i3, i4);
                for (int i5 = 0; i5 < getChildCount(); i5++) {
                    if (getChildAt(i5) instanceof d15) {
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
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 7:
                if (motionEvent.getAction() == 0 && motionEvent.getY() < ((t32) obj).d.f3.b[0] - bm.M(80.0f)) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 10:
                if (((q72) obj).V != null) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 12:
                if (((xf2) obj).I) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            case 21:
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    bm.h3(new nz3(this, (byte) 26), 250L);
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void p0(int i) {
        switch (this.f3) {
            case 27:
                if (i == 0) {
                    ((bd7) this.g3).e.U();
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
        byte b = this.f3;
        Object obj = this.g3;
        switch (b) {
            case 10:
                q72 q72Var = (q72) obj;
                q72Var.invalidate();
                q72Var.d.q1(q72Var, i);
                p72 p72Var = q72Var.M;
                boolean z2 = true;
                int i2 = 0;
                if (p72Var.y == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    boolean[] d = p72Var.d();
                    if (d.length == p72Var.y.length) {
                        while (true) {
                            if (i2 < d.length) {
                                if (d[i2] == p72Var.y[i2]) {
                                    i2++;
                                }
                            } else {
                                z2 = z;
                            }
                        }
                    }
                    z = z2;
                } else {
                    p72Var.y = p72Var.d();
                }
                if (z) {
                    p72Var.invalidate();
                    return;
                }
                return;
            case 11:
                return;
            case 27:
                ((bd7) obj).e.F();
                return;
            default:
                return;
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
                if (!((jv) obj).r) {
                    super.requestLayout();
                    return;
                }
                return;
            case 20:
                if (!((yk4) obj).o1) {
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
                ((ck4) this.g3).invalidate();
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    private final void H1(int i) {
    }

    public cv(Object obj, Context context, k0c k0cVar, byte b) {
        super(context, k0cVar);
        this.f3 = b;
        this.g3 = obj;
    }

    public cv(byte b, Context context, Object obj) {
        super(context, null);
        this.f3 = b;
        this.g3 = obj;
    }
}
