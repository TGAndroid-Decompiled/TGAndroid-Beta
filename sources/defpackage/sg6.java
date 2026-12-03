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
public final class sg6 extends osa implements dp7 {
    public final byte q0 = 0;
    public final v59 r0;
    public boolean s0;
    public final e t0;

    public sg6(ug6 ug6Var, Context context) {
        super(context, null);
        this.t0 = ug6Var;
        this.s0 = true;
        this.r0 = new v59((byte) 3);
    }

    public final void Z() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        twc twcVar = ((xwc) this.t0).y0;
        if (twcVar != null) {
            twcVar.f(obtain);
        }
        super.dispatchTouchEvent(obtain);
        obtain.recycle();
    }

    public final int c0(pfc pfcVar, int i) {
        int[] iArr = {0};
        p6b p6bVar = new p6b(iArr, (byte) 12);
        this.s0 = true;
        pfcVar.j(p6bVar);
        try {
            pfcVar.scrollBy(0, i);
            pfcVar.u0(p6bVar);
            this.s0 = false;
            return iArr[0];
        } catch (Throwable th) {
            pfcVar.u0(p6bVar);
            this.s0 = false;
            throw th;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        twc twcVar;
        exc excVar;
        boolean z;
        float f;
        float f2;
        boolean z2;
        czc czcVar;
        boolean z3;
        int i;
        boolean z4;
        int i2;
        czc czcVar2;
        float f3;
        Iterator it;
        boolean z5;
        byte b;
        long j;
        boolean z6;
        switch (this.q0) {
            case 1:
                xwc xwcVar = (xwc) this.t0;
                dzc dzcVar = xwcVar.p0;
                int i3 = 1;
                if (dzcVar != null) {
                    tyc tycVar = dzcVar.C1;
                    LinkedHashMap linkedHashMap = dzcVar.f;
                    tyc tycVar2 = dzcVar.B1;
                    boolean z7 = false;
                    if (!dzcVar.b && ((excVar = dzcVar.c.E) == null || !excVar.a || dzcVar.q0 || dzcVar.r0)) {
                        if (!dzcVar.b1 && !dzcVar.t0 && dzcVar.B()) {
                            if (dzcVar.i1) {
                                dzcVar.h0();
                            }
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked == 0) {
                                dzcVar.removeCallbacks(tycVar2);
                                dzcVar.removeCallbacks(tycVar);
                                dzcVar.h0 = null;
                                dzcVar.p0 = false;
                                dzcVar.j0 = false;
                                dzcVar.o0 = false;
                                dzcVar.n0 = false;
                                dzcVar.r0 = false;
                                dzcVar.q0 = false;
                                dzcVar.w0 = motionEvent.getPointerId(0);
                                float x = motionEvent.getX();
                                float y = motionEvent.getY();
                                float[] fArr = {x, y};
                                dzcVar.s.mapPoints(fArr);
                                czc czcVar3 = dzcVar.i0;
                                if (czcVar3 == null || czcVar3.H != 2) {
                                    i = 1;
                                } else {
                                    float Q = (dzcVar.Q(czcVar3) * 0.5f) + ol.M(9.0f);
                                    double radians = Math.toRadians(czcVar3.i.a);
                                    int i4 = -1;
                                    while (true) {
                                        i = i3;
                                        if (i4 <= i3) {
                                            float f4 = i4 * Q;
                                            double d = radians;
                                            float[] M = dzcVar.M((((float) Math.cos(d)) * f4) + czcVar3.e.a + czcVar3.n.a, (f4 * ((float) Math.sin(d))) + czcVar3.f.a + czcVar3.o.a);
                                            if (Utilities.t(x, y, M[0], M[i]) < ol.M(22.0f)) {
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
                                dzcVar.j0 = z4;
                                if (z4) {
                                    czcVar2 = dzcVar.i0;
                                } else {
                                    float f5 = fArr[0];
                                    float f6 = fArr[i2];
                                    Iterator it2 = linkedHashMap.values().iterator();
                                    czc czcVar4 = null;
                                    while (it2.hasNext()) {
                                        czc czcVar5 = (czc) it2.next();
                                        if (czcVar5.H == 2 && Utilities.t(f5, f6, czcVar5.e.a, czcVar5.f.a) < dzcVar.Q(czcVar5) * 0.44f) {
                                            if (czcVar4 != null) {
                                                f3 = f6;
                                                it = it2;
                                                if (czcVar5.I <= czcVar4.I) {
                                                }
                                            } else {
                                                f3 = f6;
                                                it = it2;
                                            }
                                            czcVar4 = czcVar5;
                                        } else {
                                            f3 = f6;
                                            it = it2;
                                        }
                                        f6 = f3;
                                        it2 = it;
                                    }
                                    czcVar2 = czcVar4;
                                }
                                dzcVar.h0 = czcVar2;
                                if (!dzcVar.j0 && czcVar2 != dzcVar.i0) {
                                    dzcVar.i0 = null;
                                    dzcVar.h0();
                                }
                                czc czcVar6 = dzcVar.h0;
                                if (czcVar6 != null) {
                                    z5 = i2;
                                } else {
                                    z5 = false;
                                }
                                dzcVar.v0 = z5;
                                if (czcVar6 == null) {
                                    Iterator it3 = linkedHashMap.values().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            czc czcVar7 = (czc) it3.next();
                                            RectF b0 = dzcVar.b0(czcVar7);
                                            if (b0 != null && b0.contains(x, y)) {
                                                if (dzc.b(czcVar7)) {
                                                    if (Math.abs(x - b0.centerX()) < b0.width() * 0.35f && Math.abs(y - b0.centerY()) < b0.height() * 0.35f) {
                                                        z6 = i2;
                                                    } else {
                                                        z6 = false;
                                                    }
                                                    dzcVar.s0 = z6;
                                                    dzcVar.h0 = czcVar7;
                                                }
                                            }
                                        }
                                    }
                                }
                                czc czcVar8 = dzcVar.h0;
                                if (czcVar8 != null && ((b = czcVar8.H) == 0 || b == 2)) {
                                    dzcVar.y0 = x;
                                    dzcVar.z0 = y;
                                    SystemClock.uptimeMillis();
                                    czc czcVar9 = dzcVar.h0;
                                    dzcVar.L0 = czcVar9.H;
                                    dzcVar.H0 = czcVar9.e.b;
                                    dzcVar.I0 = czcVar9.f.b;
                                    dzcVar.K0 = czcVar9.i.b;
                                    dzcVar.J0 = czcVar9.h.b;
                                    VelocityTracker velocityTracker = dzcVar.P0;
                                    if (velocityTracker != null) {
                                        velocityTracker.recycle();
                                    }
                                    VelocityTracker obtain = VelocityTracker.obtain();
                                    dzcVar.P0 = obtain;
                                    obtain.addMovement(motionEvent);
                                    if (dzcVar.j0) {
                                        dzcVar.C0 = Float.NaN;
                                        dzcVar.F0 = Float.NaN;
                                        dzcVar.D0 = 0.0f;
                                        czc czcVar10 = dzcVar.h0;
                                        dzcVar.E0 = czcVar10.i.b;
                                        dzcVar.M0 = false;
                                        long j2 = dzcVar.O0 + 1;
                                        dzcVar.O0 = j2;
                                        czcVar10.I = j2;
                                        dzcVar.N(czcVar10, x, y);
                                    } else {
                                        if (dzcVar.v0) {
                                            j = 450;
                                        } else {
                                            j = 500;
                                        }
                                        dzcVar.postDelayed(tycVar2, j);
                                    }
                                    if (dzcVar.v0) {
                                        boolean z8 = i2;
                                        dzcVar.q0 = z8;
                                        dzcVar.getParent().requestDisallowInterceptTouchEvent(z8);
                                        dzcVar.h0();
                                        z7 = z8;
                                    } else {
                                        dzcVar.r0 = i2;
                                        dzcVar.postDelayed(tycVar, 170L);
                                    }
                                } else {
                                    dzcVar.h0 = null;
                                }
                                z7 = false;
                            } else {
                                if (dzcVar.q0 || dzcVar.r0) {
                                    VelocityTracker velocityTracker2 = dzcVar.P0;
                                    if (velocityTracker2 != null) {
                                        velocityTracker2.addMovement(motionEvent);
                                    }
                                    int findPointerIndex = motionEvent.findPointerIndex(dzcVar.w0);
                                    if (actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == dzcVar.w0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (findPointerIndex < 0) {
                                        if (dzcVar.r0) {
                                            dzcVar.a();
                                        } else {
                                            dzcVar.x(0.0f, 0.0f, true);
                                        }
                                    } else {
                                        float x2 = motionEvent.getX(findPointerIndex);
                                        float y2 = motionEvent.getY(findPointerIndex);
                                        if (dzcVar.r0) {
                                            if (actionMasked == 2 && Utilities.t(x2, y2, dzcVar.y0, dzcVar.z0) > ViewConfiguration.get(dzcVar.getContext()).getScaledTouchSlop()) {
                                                if (dzcVar.s0 && dzcVar.h0.H == 0) {
                                                    dzcVar.r0 = false;
                                                    dzcVar.q0 = true;
                                                    dzcVar.removeCallbacks(tycVar);
                                                    ((sg6) dzcVar.d.b).Z();
                                                    dzcVar.getParent().requestDisallowInterceptTouchEvent(true);
                                                    dzcVar.X(dzcVar.h0, x2, y2);
                                                    dzcVar.q(dzcVar.h0, x2, y2);
                                                    dzcVar.h0();
                                                } else {
                                                    z3 = false;
                                                    dzcVar.a();
                                                }
                                            } else {
                                                z3 = false;
                                                if (actionMasked == 1 || actionMasked == 3 || z) {
                                                    dzcVar.a();
                                                }
                                            }
                                            z7 = z3;
                                        } else {
                                            if (actionMasked == 2 && (czcVar = dzcVar.h0) != null) {
                                                if (!dzcVar.o0 && !dzcVar.j0) {
                                                    if (Utilities.t(x2, y2, dzcVar.y0, dzcVar.z0) > ViewConfiguration.get(dzcVar.getContext()).getScaledTouchSlop()) {
                                                        dzcVar.removeCallbacks(tycVar2);
                                                        if (!dzcVar.n0 && (dzcVar.v0 || dzcVar.h0.H == 0)) {
                                                            dzcVar.X(dzcVar.h0, x2, y2);
                                                        }
                                                        if (dzcVar.n0) {
                                                            dzcVar.q(dzcVar.h0, x2, y2);
                                                        }
                                                    }
                                                } else {
                                                    dzcVar.N(czcVar, x2, y2);
                                                }
                                                dzcVar.h0();
                                            }
                                            if (actionMasked == 1 || actionMasked == 3 || z) {
                                                VelocityTracker velocityTracker3 = dzcVar.P0;
                                                if (velocityTracker3 != null) {
                                                    velocityTracker3.computeCurrentVelocity(1000);
                                                    f = dzcVar.P0.getXVelocity(dzcVar.w0);
                                                    f2 = dzcVar.P0.getYVelocity(dzcVar.w0);
                                                } else {
                                                    f = 0.0f;
                                                    f2 = 0.0f;
                                                }
                                                if (actionMasked == 3) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                dzcVar.x(f, f2, z2);
                                            }
                                        }
                                    }
                                    z7 = true;
                                }
                                z7 = false;
                            }
                        } else {
                            z7 = dzcVar.q0;
                        }
                    }
                    if (z7) {
                        return true;
                    }
                }
                twc twcVar2 = xwcVar.y0;
                if (twcVar2 != null) {
                    twcVar2.f(motionEvent);
                }
                boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                if (motionEvent.getActionMasked() == 1 && (twcVar = xwcVar.y0) != null) {
                    hqc hqcVar = twcVar.i;
                    wa waVar = twcVar.c;
                    if (waVar != null) {
                        waVar.removeCallbacks(hqcVar);
                        twcVar.c.post(hqcVar);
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
        v59 v59Var = this.r0;
        switch (b) {
            case 0:
                v59Var.b = 0;
                return;
            default:
                if (i == 1) {
                    v59Var.c = 0;
                } else {
                    v59Var.b = 0;
                }
                twc twcVar = ((xwc) this.t0).y0;
                if (twcVar != null) {
                    hqc hqcVar = twcVar.i;
                    wa waVar = twcVar.c;
                    if (waVar != null) {
                        waVar.removeCallbacks(hqcVar);
                        twcVar.c.post(hqcVar);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        ng6 ng6Var;
        pfc r0;
        byte b = this.q0;
        e eVar = this.t0;
        switch (b) {
            case 0:
                ug6 ug6Var = (ug6) eVar;
                try {
                    if (view == ug6Var.R && (ng6Var = ug6Var.R0) != null && ng6Var.isAttachedToWindow()) {
                        lc9 currentListView = ug6Var.R0.getCurrentListView();
                        int top = ug6Var.R0.getTop();
                        if (currentListView != null && top == 0) {
                            iArr[1] = i4;
                            currentListView.scrollBy(0, i4);
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    ue4.g(th, true);
                    ol.d3(new pc6(this, (byte) 6));
                    return;
                }
            default:
                xwc xwcVar = (xwc) eVar;
                if (!this.s0 && i4 != 0 && (r0 = xwcVar.r0()) != null) {
                    if (view == xwcVar.a && xwcVar.v0()) {
                        iArr[1] = c0(r0, i4) + iArr[1];
                        return;
                    } else if (view == r0 && i4 < 0) {
                        iArr[1] = c0(xwcVar.a, i4) + iArr[1];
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
                if (((ug6) this.t0).R0 == null || i != 2) {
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
                ug6 ug6Var = (ug6) this.t0;
                if (z) {
                    ug6Var.n0(this.s0);
                    this.s0 = false;
                    return;
                }
                ug6Var.N0(true);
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
                xwc xwcVar = (xwc) this.t0;
                if (xwcVar.r != size) {
                    xwcVar.r = size;
                    lwc lwcVar = xwcVar.e;
                    if (lwcVar != null) {
                        lwcVar.requestLayout();
                    }
                    jwc jwcVar = xwcVar.f;
                    if (jwcVar != null) {
                        jwcVar.requestLayout();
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
        twc twcVar;
        switch (this.q0) {
            case 1:
                xwc xwcVar = (xwc) this.t0;
                if (view == xwcVar.r0() && (twcVar = xwcVar.y0) != null) {
                    return twcVar.a((int) f, (int) f2);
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
                v59 v59Var = this.r0;
                if (i2 == 1) {
                    v59Var.c = i;
                    return;
                } else {
                    v59Var.b = i;
                    return;
                }
        }
    }

    @Override
    public final void r(android.view.View r5, int r6, int r7, int[] r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sg6.r(android.view.View, int, int, int[], int):void");
    }

    public sg6(xwc xwcVar, Context context) {
        super(context, null);
        this.t0 = xwcVar;
        this.r0 = new v59((byte) 3);
    }

    private final void b0(View view) {
    }

    private final void a0(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
