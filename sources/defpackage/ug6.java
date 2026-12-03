package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
public final class ug6 extends psa implements ep7 {
    public final byte q0 = 0;
    public final w59 r0;
    public boolean s0;
    public final e t0;

    public ug6(wg6 wg6Var, Context context) {
        super(context, null);
        this.t0 = wg6Var;
        this.s0 = true;
        this.r0 = new w59((byte) 3);
    }

    public final void Z() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        uwc uwcVar = ((ywc) this.t0).y0;
        if (uwcVar != null) {
            uwcVar.f(obtain);
        }
        super.dispatchTouchEvent(obtain);
        obtain.recycle();
    }

    public final int c0(qfc qfcVar, int i) {
        int[] iArr = {0};
        q6b q6bVar = new q6b(iArr, (byte) 12);
        this.s0 = true;
        qfcVar.j(q6bVar);
        try {
            qfcVar.scrollBy(0, i);
            qfcVar.u0(q6bVar);
            this.s0 = false;
            return iArr[0];
        } catch (Throwable th) {
            qfcVar.u0(q6bVar);
            this.s0 = false;
            throw th;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        uwc uwcVar;
        fxc fxcVar;
        boolean z;
        float f;
        float f2;
        boolean z2;
        dzc dzcVar;
        boolean z3;
        int i;
        boolean z4;
        int i2;
        dzc dzcVar2;
        float f3;
        Iterator it;
        boolean z5;
        byte b;
        long j;
        boolean z6;
        switch (this.q0) {
            case 1:
                ywc ywcVar = (ywc) this.t0;
                ezc ezcVar = ywcVar.p0;
                int i3 = 1;
                if (ezcVar != null) {
                    uyc uycVar = ezcVar.C1;
                    LinkedHashMap linkedHashMap = ezcVar.f;
                    uyc uycVar2 = ezcVar.B1;
                    boolean z7 = false;
                    if (!ezcVar.b && ((fxcVar = ezcVar.c.E) == null || !fxcVar.a || ezcVar.q0 || ezcVar.r0)) {
                        if (!ezcVar.b1 && !ezcVar.t0 && ezcVar.B()) {
                            if (ezcVar.i1) {
                                ezcVar.h0();
                            }
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked == 0) {
                                ezcVar.removeCallbacks(uycVar2);
                                ezcVar.removeCallbacks(uycVar);
                                ezcVar.h0 = null;
                                ezcVar.p0 = false;
                                ezcVar.j0 = false;
                                ezcVar.o0 = false;
                                ezcVar.n0 = false;
                                ezcVar.r0 = false;
                                ezcVar.q0 = false;
                                ezcVar.w0 = motionEvent.getPointerId(0);
                                float x = motionEvent.getX();
                                float y = motionEvent.getY();
                                float[] fArr = {x, y};
                                ezcVar.s.mapPoints(fArr);
                                dzc dzcVar3 = ezcVar.i0;
                                if (dzcVar3 == null || dzcVar3.H != 2) {
                                    i = 1;
                                } else {
                                    float Q = (ezcVar.Q(dzcVar3) * 0.5f) + pl.M(9.0f);
                                    double radians = Math.toRadians(dzcVar3.i.a);
                                    int i4 = -1;
                                    while (true) {
                                        i = i3;
                                        if (i4 <= i3) {
                                            float f4 = i4 * Q;
                                            double d = radians;
                                            float[] M = ezcVar.M((((float) Math.cos(d)) * f4) + dzcVar3.e.a + dzcVar3.n.a, (f4 * ((float) Math.sin(d))) + dzcVar3.f.a + dzcVar3.o.a);
                                            if (Utilities.t(x, y, M[0], M[i]) < pl.M(22.0f)) {
                                                z4 = i;
                                                i2 = i;
                                            } else {
                                                i4 += 2;
                                                i3 = i;
                                                radians = d;
                                            }
                                        }
                                    }
                                }
                                z4 = false;
                                i2 = i;
                                ezcVar.j0 = z4;
                                if (z4) {
                                    dzcVar2 = ezcVar.i0;
                                } else {
                                    float f5 = fArr[0];
                                    float f6 = fArr[i2];
                                    Iterator it2 = linkedHashMap.values().iterator();
                                    dzc dzcVar4 = null;
                                    while (it2.hasNext()) {
                                        dzc dzcVar5 = (dzc) it2.next();
                                        if (dzcVar5.H == 2 && Utilities.t(f5, f6, dzcVar5.e.a, dzcVar5.f.a) < ezcVar.Q(dzcVar5) * 0.44f) {
                                            if (dzcVar4 != null) {
                                                f3 = f6;
                                                it = it2;
                                                if (dzcVar5.I <= dzcVar4.I) {
                                                }
                                            } else {
                                                f3 = f6;
                                                it = it2;
                                            }
                                            dzcVar4 = dzcVar5;
                                        } else {
                                            f3 = f6;
                                            it = it2;
                                        }
                                        f6 = f3;
                                        it2 = it;
                                    }
                                    dzcVar2 = dzcVar4;
                                }
                                ezcVar.h0 = dzcVar2;
                                if (!ezcVar.j0 && dzcVar2 != ezcVar.i0) {
                                    ezcVar.i0 = null;
                                    ezcVar.h0();
                                }
                                dzc dzcVar6 = ezcVar.h0;
                                if (dzcVar6 != null) {
                                    z5 = i2;
                                } else {
                                    z5 = false;
                                }
                                ezcVar.v0 = z5;
                                if (dzcVar6 == null) {
                                    Iterator it3 = linkedHashMap.values().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            dzc dzcVar7 = (dzc) it3.next();
                                            RectF b0 = ezcVar.b0(dzcVar7);
                                            if (b0 != null && b0.contains(x, y)) {
                                                if (ezc.b(dzcVar7)) {
                                                    if (Math.abs(x - b0.centerX()) < b0.width() * 0.35f && Math.abs(y - b0.centerY()) < b0.height() * 0.35f) {
                                                        z6 = i2;
                                                    } else {
                                                        z6 = false;
                                                    }
                                                    ezcVar.s0 = z6;
                                                    ezcVar.h0 = dzcVar7;
                                                }
                                            }
                                        }
                                    }
                                }
                                dzc dzcVar8 = ezcVar.h0;
                                if (dzcVar8 != null && ((b = dzcVar8.H) == 0 || b == 2)) {
                                    ezcVar.y0 = x;
                                    ezcVar.z0 = y;
                                    SystemClock.uptimeMillis();
                                    dzc dzcVar9 = ezcVar.h0;
                                    ezcVar.L0 = dzcVar9.H;
                                    ezcVar.H0 = dzcVar9.e.b;
                                    ezcVar.I0 = dzcVar9.f.b;
                                    ezcVar.K0 = dzcVar9.i.b;
                                    ezcVar.J0 = dzcVar9.h.b;
                                    VelocityTracker velocityTracker = ezcVar.P0;
                                    if (velocityTracker != null) {
                                        velocityTracker.recycle();
                                    }
                                    VelocityTracker obtain = VelocityTracker.obtain();
                                    ezcVar.P0 = obtain;
                                    obtain.addMovement(motionEvent);
                                    if (ezcVar.j0) {
                                        ezcVar.C0 = Float.NaN;
                                        ezcVar.F0 = Float.NaN;
                                        ezcVar.D0 = 0.0f;
                                        dzc dzcVar10 = ezcVar.h0;
                                        ezcVar.E0 = dzcVar10.i.b;
                                        ezcVar.M0 = false;
                                        long j2 = ezcVar.O0 + 1;
                                        ezcVar.O0 = j2;
                                        dzcVar10.I = j2;
                                        ezcVar.N(dzcVar10, x, y);
                                    } else {
                                        if (ezcVar.v0) {
                                            j = 450;
                                        } else {
                                            j = 500;
                                        }
                                        ezcVar.postDelayed(uycVar2, j);
                                    }
                                    if (ezcVar.v0) {
                                        boolean z8 = i2;
                                        ezcVar.q0 = z8;
                                        ezcVar.getParent().requestDisallowInterceptTouchEvent(z8);
                                        ezcVar.h0();
                                        z7 = z8;
                                    } else {
                                        ezcVar.r0 = i2;
                                        ezcVar.postDelayed(uycVar, 170L);
                                    }
                                } else {
                                    ezcVar.h0 = null;
                                }
                                z7 = false;
                            } else {
                                if (ezcVar.q0 || ezcVar.r0) {
                                    VelocityTracker velocityTracker2 = ezcVar.P0;
                                    if (velocityTracker2 != null) {
                                        velocityTracker2.addMovement(motionEvent);
                                    }
                                    int findPointerIndex = motionEvent.findPointerIndex(ezcVar.w0);
                                    if (actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == ezcVar.w0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (findPointerIndex < 0) {
                                        if (ezcVar.r0) {
                                            ezcVar.a();
                                        } else {
                                            ezcVar.x(0.0f, 0.0f, true);
                                        }
                                    } else {
                                        float x2 = motionEvent.getX(findPointerIndex);
                                        float y2 = motionEvent.getY(findPointerIndex);
                                        if (ezcVar.r0) {
                                            if (actionMasked == 2 && Utilities.t(x2, y2, ezcVar.y0, ezcVar.z0) > ViewConfiguration.get(ezcVar.getContext()).getScaledTouchSlop()) {
                                                if (ezcVar.s0 && ezcVar.h0.H == 0) {
                                                    ezcVar.r0 = false;
                                                    ezcVar.q0 = true;
                                                    ezcVar.removeCallbacks(uycVar);
                                                    ((ug6) ezcVar.d.b).Z();
                                                    ezcVar.getParent().requestDisallowInterceptTouchEvent(true);
                                                    ezcVar.X(ezcVar.h0, x2, y2);
                                                    ezcVar.q(ezcVar.h0, x2, y2);
                                                    ezcVar.h0();
                                                } else {
                                                    z3 = false;
                                                    ezcVar.a();
                                                }
                                            } else {
                                                z3 = false;
                                                if (actionMasked == 1 || actionMasked == 3 || z) {
                                                    ezcVar.a();
                                                }
                                            }
                                            z7 = z3;
                                        } else {
                                            if (actionMasked == 2 && (dzcVar = ezcVar.h0) != null) {
                                                if (!ezcVar.o0 && !ezcVar.j0) {
                                                    if (Utilities.t(x2, y2, ezcVar.y0, ezcVar.z0) > ViewConfiguration.get(ezcVar.getContext()).getScaledTouchSlop()) {
                                                        ezcVar.removeCallbacks(uycVar2);
                                                        if (!ezcVar.n0 && (ezcVar.v0 || ezcVar.h0.H == 0)) {
                                                            ezcVar.X(ezcVar.h0, x2, y2);
                                                        }
                                                        if (ezcVar.n0) {
                                                            ezcVar.q(ezcVar.h0, x2, y2);
                                                        }
                                                    }
                                                } else {
                                                    ezcVar.N(dzcVar, x2, y2);
                                                }
                                                ezcVar.h0();
                                            }
                                            if (actionMasked == 1 || actionMasked == 3 || z) {
                                                VelocityTracker velocityTracker3 = ezcVar.P0;
                                                if (velocityTracker3 != null) {
                                                    velocityTracker3.computeCurrentVelocity(1000);
                                                    f = ezcVar.P0.getXVelocity(ezcVar.w0);
                                                    f2 = ezcVar.P0.getYVelocity(ezcVar.w0);
                                                } else {
                                                    f = 0.0f;
                                                    f2 = 0.0f;
                                                }
                                                if (actionMasked == 3) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                ezcVar.x(f, f2, z2);
                                            }
                                        }
                                    }
                                    z7 = true;
                                }
                                z7 = false;
                            }
                        } else {
                            z7 = ezcVar.q0;
                        }
                    }
                    if (z7) {
                        return true;
                    }
                }
                uwc uwcVar2 = ywcVar.y0;
                if (uwcVar2 != null) {
                    uwcVar2.f(motionEvent);
                }
                boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                if (motionEvent.getActionMasked() == 1 && (uwcVar = ywcVar.y0) != null) {
                    hqc hqcVar = uwcVar.i;
                    wa waVar = uwcVar.c;
                    if (waVar != null) {
                        waVar.removeCallbacks(hqcVar);
                        uwcVar.c.post(hqcVar);
                    }
                }
                return dispatchTouchEvent;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final int getNestedScrollAxes() {
        switch (this.q0) {
            case 1:
                return this.r0.b();
            default:
                return super.getNestedScrollAxes();
        }
    }

    @Override
    public final void k(int i, View view) {
        byte b = this.q0;
        w59 w59Var = this.r0;
        switch (b) {
            case 0:
                w59Var.b = 0;
                return;
            default:
                if (i == 1) {
                    w59Var.c = 0;
                } else {
                    w59Var.b = 0;
                }
                uwc uwcVar = ((ywc) this.t0).y0;
                if (uwcVar != null) {
                    hqc hqcVar = uwcVar.i;
                    wa waVar = uwcVar.c;
                    if (waVar != null) {
                        waVar.removeCallbacks(hqcVar);
                        uwcVar.c.post(hqcVar);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        pg6 pg6Var;
        qfc r0;
        byte b = this.q0;
        e eVar = this.t0;
        switch (b) {
            case 0:
                wg6 wg6Var = (wg6) eVar;
                try {
                    if (view == wg6Var.R && (pg6Var = wg6Var.R0) != null && pg6Var.isAttachedToWindow()) {
                        mc9 currentListView = wg6Var.R0.getCurrentListView();
                        int top = wg6Var.R0.getTop();
                        if (currentListView != null && top == 0) {
                            iArr[1] = i4;
                            currentListView.scrollBy(0, i4);
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    ve4.g(th, true);
                    pl.e3(new rc6(this, (byte) 6));
                    return;
                }
            default:
                ywc ywcVar = (ywc) eVar;
                if (!this.s0 && i4 != 0 && (r0 = ywcVar.r0()) != null) {
                    if (view == ywcVar.a && ywcVar.v0()) {
                        iArr[1] = c0(r0, i4) + iArr[1];
                        return;
                    } else if (view == r0 && i4 < 0) {
                        iArr[1] = c0(ywcVar.a, i4) + iArr[1];
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
        switch (this.q0) {
            case 0:
                return;
            default:
                l(view, i, i2, i3, i4, i5, new int[2]);
                return;
        }
    }

    @Override
    public final boolean n(View view, View view2, int i, int i2) {
        switch (this.q0) {
            case 0:
                if (((wg6) this.t0).R0 == null || i != 2) {
                    return false;
                }
                return true;
            default:
                if ((i & 2) == 0) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.q0) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                wg6 wg6Var = (wg6) this.t0;
                if (z) {
                    wg6Var.n0(this.s0);
                    this.s0 = false;
                    return;
                }
                wg6Var.N0(true);
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.q0) {
            case 1:
                int size = (int) (View.MeasureSpec.getSize(i2) * 0.75f);
                ywc ywcVar = (ywc) this.t0;
                if (ywcVar.r != size) {
                    ywcVar.r = size;
                    mwc mwcVar = ywcVar.e;
                    if (mwcVar != null) {
                        mwcVar.requestLayout();
                    }
                    kwc kwcVar = ywcVar.f;
                    if (kwcVar != null) {
                        kwcVar.requestLayout();
                    }
                }
                super.onMeasure(i, i2);
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final boolean onNestedPreFling(View view, float f, float f2) {
        uwc uwcVar;
        switch (this.q0) {
            case 1:
                ywc ywcVar = (ywc) this.t0;
                if (view == ywcVar.r0() && (uwcVar = ywcVar.y0) != null) {
                    return uwcVar.a((int) f, (int) f2);
                }
                return false;
            default:
                return super.onNestedPreFling(view, f, f2);
        }
    }

    @Override
    public final void onStopNestedScroll(View view) {
        switch (this.q0) {
            case 0:
                return;
            default:
                super.onStopNestedScroll(view);
                return;
        }
    }

    @Override
    public final void q(View view, View view2, int i, int i2) {
        switch (this.q0) {
            case 0:
                this.r0.b = i;
                return;
            default:
                w59 w59Var = this.r0;
                if (i2 == 1) {
                    w59Var.c = i;
                    return;
                } else {
                    w59Var.b = i;
                    return;
                }
        }
    }

    @Override
    public final void r(android.view.View r5, int r6, int r7, int[] r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ug6.r(android.view.View, int, int, int[], int):void");
    }

    public ug6(ywc ywcVar, Context context) {
        super(context, null);
        this.t0 = ywcVar;
        this.r0 = new w59((byte) 3);
    }

    private final void b0(View view) {
    }

    private final void a0(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
