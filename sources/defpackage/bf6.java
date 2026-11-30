package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
public final class bf6 extends rqa implements on7 {
    public final byte m0 = 0;
    public final a49 n0;
    public boolean o0;
    public final e p0;

    public bf6(df6 df6Var, Context context) {
        super(context, null);
        this.p0 = df6Var;
        this.o0 = true;
        this.n0 = new a49((byte) 3);
    }

    public final void X() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        vuc vucVar = ((zuc) this.p0).y0;
        if (vucVar != null) {
            vucVar.f(obtain);
        }
        super.dispatchTouchEvent(obtain);
        obtain.recycle();
    }

    public final int a0(odc odcVar, int i) {
        int[] iArr = {0};
        c8b c8bVar = new c8b(iArr, (byte) 11);
        this.o0 = true;
        odcVar.j(c8bVar);
        try {
            odcVar.scrollBy(0, i);
            ArrayList arrayList = odcVar.x0;
            if (arrayList != null) {
                arrayList.remove(c8bVar);
            }
            this.o0 = false;
            return iArr[0];
        } catch (Throwable th) {
            ArrayList arrayList2 = odcVar.x0;
            if (arrayList2 != null) {
                arrayList2.remove(c8bVar);
            }
            this.o0 = false;
            throw th;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        vuc vucVar;
        fvc fvcVar;
        boolean z;
        float f;
        float f2;
        boolean z2;
        cxc cxcVar;
        boolean z3;
        int i;
        boolean z4;
        int i2;
        cxc cxcVar2;
        float f3;
        Iterator it;
        boolean z5;
        byte b;
        long j;
        boolean z6;
        switch (this.m0) {
            case 1:
                zuc zucVar = (zuc) this.p0;
                dxc dxcVar = zucVar.p0;
                int i3 = 1;
                if (dxcVar != null) {
                    twc twcVar = dxcVar.C1;
                    LinkedHashMap linkedHashMap = dxcVar.f;
                    twc twcVar2 = dxcVar.B1;
                    boolean z7 = false;
                    if (!dxcVar.b && ((fvcVar = dxcVar.c.E) == null || !fvcVar.a || dxcVar.q0 || dxcVar.r0)) {
                        if (!dxcVar.b1 && !dxcVar.t0 && dxcVar.B()) {
                            if (dxcVar.i1) {
                                dxcVar.h0();
                            }
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked == 0) {
                                dxcVar.removeCallbacks(twcVar2);
                                dxcVar.removeCallbacks(twcVar);
                                dxcVar.h0 = null;
                                dxcVar.p0 = false;
                                dxcVar.j0 = false;
                                dxcVar.o0 = false;
                                dxcVar.n0 = false;
                                dxcVar.r0 = false;
                                dxcVar.q0 = false;
                                dxcVar.w0 = motionEvent.getPointerId(0);
                                float x = motionEvent.getX();
                                float y = motionEvent.getY();
                                float[] fArr = {x, y};
                                dxcVar.s.mapPoints(fArr);
                                cxc cxcVar3 = dxcVar.i0;
                                if (cxcVar3 == null || cxcVar3.H != 2) {
                                    i = 1;
                                } else {
                                    float Q = (dxcVar.Q(cxcVar3) * 0.5f) + hl.M(9.0f);
                                    double radians = Math.toRadians(cxcVar3.i.a);
                                    int i4 = -1;
                                    while (true) {
                                        i = i3;
                                        if (i4 <= i3) {
                                            float f4 = i4 * Q;
                                            double d = radians;
                                            float[] M = dxcVar.M((((float) Math.cos(d)) * f4) + cxcVar3.e.a + cxcVar3.n.a, (f4 * ((float) Math.sin(d))) + cxcVar3.f.a + cxcVar3.o.a);
                                            if (Utilities.t(x, y, M[0], M[i]) < hl.M(22.0f)) {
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
                                dxcVar.j0 = z4;
                                if (z4) {
                                    cxcVar2 = dxcVar.i0;
                                } else {
                                    float f5 = fArr[0];
                                    float f6 = fArr[i2];
                                    Iterator it2 = linkedHashMap.values().iterator();
                                    cxc cxcVar4 = null;
                                    while (it2.hasNext()) {
                                        cxc cxcVar5 = (cxc) it2.next();
                                        if (cxcVar5.H == 2 && Utilities.t(f5, f6, cxcVar5.e.a, cxcVar5.f.a) < dxcVar.Q(cxcVar5) * 0.44f) {
                                            if (cxcVar4 != null) {
                                                f3 = f6;
                                                it = it2;
                                                if (cxcVar5.I <= cxcVar4.I) {
                                                }
                                            } else {
                                                f3 = f6;
                                                it = it2;
                                            }
                                            cxcVar4 = cxcVar5;
                                        } else {
                                            f3 = f6;
                                            it = it2;
                                        }
                                        f6 = f3;
                                        it2 = it;
                                    }
                                    cxcVar2 = cxcVar4;
                                }
                                dxcVar.h0 = cxcVar2;
                                if (!dxcVar.j0 && cxcVar2 != dxcVar.i0) {
                                    dxcVar.i0 = null;
                                    dxcVar.h0();
                                }
                                cxc cxcVar6 = dxcVar.h0;
                                if (cxcVar6 != null) {
                                    z5 = i2;
                                } else {
                                    z5 = false;
                                }
                                dxcVar.v0 = z5;
                                if (cxcVar6 == null) {
                                    Iterator it3 = linkedHashMap.values().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            cxc cxcVar7 = (cxc) it3.next();
                                            RectF b0 = dxcVar.b0(cxcVar7);
                                            if (b0 != null && b0.contains(x, y)) {
                                                if (dxc.b(cxcVar7)) {
                                                    if (Math.abs(x - b0.centerX()) < b0.width() * 0.35f && Math.abs(y - b0.centerY()) < b0.height() * 0.35f) {
                                                        z6 = i2;
                                                    } else {
                                                        z6 = false;
                                                    }
                                                    dxcVar.s0 = z6;
                                                    dxcVar.h0 = cxcVar7;
                                                }
                                            }
                                        }
                                    }
                                }
                                cxc cxcVar8 = dxcVar.h0;
                                if (cxcVar8 != null && ((b = cxcVar8.H) == 0 || b == 2)) {
                                    dxcVar.y0 = x;
                                    dxcVar.z0 = y;
                                    SystemClock.uptimeMillis();
                                    cxc cxcVar9 = dxcVar.h0;
                                    dxcVar.L0 = cxcVar9.H;
                                    dxcVar.H0 = cxcVar9.e.b;
                                    dxcVar.I0 = cxcVar9.f.b;
                                    dxcVar.K0 = cxcVar9.i.b;
                                    dxcVar.J0 = cxcVar9.h.b;
                                    VelocityTracker velocityTracker = dxcVar.P0;
                                    if (velocityTracker != null) {
                                        velocityTracker.recycle();
                                    }
                                    VelocityTracker obtain = VelocityTracker.obtain();
                                    dxcVar.P0 = obtain;
                                    obtain.addMovement(motionEvent);
                                    if (dxcVar.j0) {
                                        dxcVar.C0 = Float.NaN;
                                        dxcVar.F0 = Float.NaN;
                                        dxcVar.D0 = 0.0f;
                                        cxc cxcVar10 = dxcVar.h0;
                                        dxcVar.E0 = cxcVar10.i.b;
                                        dxcVar.M0 = false;
                                        long j2 = dxcVar.O0 + 1;
                                        dxcVar.O0 = j2;
                                        cxcVar10.I = j2;
                                        dxcVar.N(cxcVar10, x, y);
                                    } else {
                                        if (dxcVar.v0) {
                                            j = 450;
                                        } else {
                                            j = 500;
                                        }
                                        dxcVar.postDelayed(twcVar2, j);
                                    }
                                    if (dxcVar.v0) {
                                        boolean z8 = i2;
                                        dxcVar.q0 = z8;
                                        dxcVar.getParent().requestDisallowInterceptTouchEvent(z8);
                                        dxcVar.h0();
                                        z7 = z8;
                                    } else {
                                        dxcVar.r0 = i2;
                                        dxcVar.postDelayed(twcVar, 170L);
                                    }
                                } else {
                                    dxcVar.h0 = null;
                                }
                                z7 = false;
                            } else {
                                if (dxcVar.q0 || dxcVar.r0) {
                                    VelocityTracker velocityTracker2 = dxcVar.P0;
                                    if (velocityTracker2 != null) {
                                        velocityTracker2.addMovement(motionEvent);
                                    }
                                    int findPointerIndex = motionEvent.findPointerIndex(dxcVar.w0);
                                    if (actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == dxcVar.w0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (findPointerIndex < 0) {
                                        if (dxcVar.r0) {
                                            dxcVar.a();
                                        } else {
                                            dxcVar.x(0.0f, 0.0f, true);
                                        }
                                    } else {
                                        float x2 = motionEvent.getX(findPointerIndex);
                                        float y2 = motionEvent.getY(findPointerIndex);
                                        if (dxcVar.r0) {
                                            if (actionMasked == 2 && Utilities.t(x2, y2, dxcVar.y0, dxcVar.z0) > ViewConfiguration.get(dxcVar.getContext()).getScaledTouchSlop()) {
                                                if (dxcVar.s0 && dxcVar.h0.H == 0) {
                                                    dxcVar.r0 = false;
                                                    dxcVar.q0 = true;
                                                    dxcVar.removeCallbacks(twcVar);
                                                    ((bf6) dxcVar.d.b).X();
                                                    dxcVar.getParent().requestDisallowInterceptTouchEvent(true);
                                                    dxcVar.X(dxcVar.h0, x2, y2);
                                                    dxcVar.q(dxcVar.h0, x2, y2);
                                                    dxcVar.h0();
                                                } else {
                                                    z3 = false;
                                                    dxcVar.a();
                                                }
                                            } else {
                                                z3 = false;
                                                if (actionMasked == 1 || actionMasked == 3 || z) {
                                                    dxcVar.a();
                                                }
                                            }
                                            z7 = z3;
                                        } else {
                                            if (actionMasked == 2 && (cxcVar = dxcVar.h0) != null) {
                                                if (!dxcVar.o0 && !dxcVar.j0) {
                                                    if (Utilities.t(x2, y2, dxcVar.y0, dxcVar.z0) > ViewConfiguration.get(dxcVar.getContext()).getScaledTouchSlop()) {
                                                        dxcVar.removeCallbacks(twcVar2);
                                                        if (!dxcVar.n0 && (dxcVar.v0 || dxcVar.h0.H == 0)) {
                                                            dxcVar.X(dxcVar.h0, x2, y2);
                                                        }
                                                        if (dxcVar.n0) {
                                                            dxcVar.q(dxcVar.h0, x2, y2);
                                                        }
                                                    }
                                                } else {
                                                    dxcVar.N(cxcVar, x2, y2);
                                                }
                                                dxcVar.h0();
                                            }
                                            if (actionMasked == 1 || actionMasked == 3 || z) {
                                                VelocityTracker velocityTracker3 = dxcVar.P0;
                                                if (velocityTracker3 != null) {
                                                    velocityTracker3.computeCurrentVelocity(1000);
                                                    f = dxcVar.P0.getXVelocity(dxcVar.w0);
                                                    f2 = dxcVar.P0.getYVelocity(dxcVar.w0);
                                                } else {
                                                    f = 0.0f;
                                                    f2 = 0.0f;
                                                }
                                                if (actionMasked == 3) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                dxcVar.x(f, f2, z2);
                                            }
                                        }
                                    }
                                    z7 = true;
                                }
                                z7 = false;
                            }
                        } else {
                            z7 = dxcVar.q0;
                        }
                    }
                    if (z7) {
                        return true;
                    }
                }
                vuc vucVar2 = zucVar.y0;
                if (vucVar2 != null) {
                    vucVar2.f(motionEvent);
                }
                boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                if (motionEvent.getActionMasked() == 1 && (vucVar = zucVar.y0) != null) {
                    zoc zocVar = vucVar.i;
                    wa waVar = vucVar.c;
                    if (waVar != null) {
                        waVar.removeCallbacks(zocVar);
                        vucVar.c.post(zocVar);
                    }
                }
                return dispatchTouchEvent;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final int getNestedScrollAxes() {
        switch (this.m0) {
            case 1:
                return this.n0.b();
            default:
                return super.getNestedScrollAxes();
        }
    }

    @Override
    public final void k(int i, View view) {
        byte b = this.m0;
        a49 a49Var = this.n0;
        switch (b) {
            case 0:
                a49Var.b = 0;
                return;
            default:
                if (i == 1) {
                    a49Var.c = 0;
                } else {
                    a49Var.b = 0;
                }
                vuc vucVar = ((zuc) this.p0).y0;
                if (vucVar != null) {
                    zoc zocVar = vucVar.i;
                    wa waVar = vucVar.c;
                    if (waVar != null) {
                        waVar.removeCallbacks(zocVar);
                        vucVar.c.post(zocVar);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        we6 we6Var;
        odc q0;
        byte b = this.m0;
        e eVar = this.p0;
        switch (b) {
            case 0:
                df6 df6Var = (df6) eVar;
                try {
                    if (view == df6Var.R && (we6Var = df6Var.R0) != null && we6Var.isAttachedToWindow()) {
                        ra9 currentListView = df6Var.R0.getCurrentListView();
                        int top = df6Var.R0.getTop();
                        if (currentListView != null && top == 0) {
                            iArr[1] = i4;
                            currentListView.scrollBy(0, i4);
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    ed4.g(th, true);
                    hl.d3(new hb6(this, (byte) 4));
                    return;
                }
            default:
                zuc zucVar = (zuc) eVar;
                if (!this.o0 && i4 != 0 && (q0 = zucVar.q0()) != null) {
                    if (view == zucVar.a && zucVar.u0()) {
                        iArr[1] = a0(q0, i4) + iArr[1];
                        return;
                    } else if (view == q0 && i4 < 0) {
                        iArr[1] = a0(zucVar.a, i4) + iArr[1];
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
        switch (this.m0) {
            case 0:
                return;
            default:
                l(view, i, i2, i3, i4, i5, new int[2]);
                return;
        }
    }

    @Override
    public final boolean n(View view, View view2, int i, int i2) {
        switch (this.m0) {
            case 0:
                if (((df6) this.p0).R0 == null || i != 2) {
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
        switch (this.m0) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                df6 df6Var = (df6) this.p0;
                if (z) {
                    df6Var.m0(this.o0);
                    this.o0 = false;
                    return;
                }
                df6Var.M0(true);
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.m0) {
            case 1:
                int size = (int) (View.MeasureSpec.getSize(i2) * 0.75f);
                zuc zucVar = (zuc) this.p0;
                if (zucVar.r != size) {
                    zucVar.r = size;
                    nuc nucVar = zucVar.e;
                    if (nucVar != null) {
                        nucVar.requestLayout();
                    }
                    luc lucVar = zucVar.f;
                    if (lucVar != null) {
                        lucVar.requestLayout();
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
        vuc vucVar;
        switch (this.m0) {
            case 1:
                zuc zucVar = (zuc) this.p0;
                if (view == zucVar.q0() && (vucVar = zucVar.y0) != null) {
                    return vucVar.a((int) f, (int) f2);
                }
                return false;
            default:
                return super.onNestedPreFling(view, f, f2);
        }
    }

    @Override
    public final void onStopNestedScroll(View view) {
        switch (this.m0) {
            case 0:
                return;
            default:
                super.onStopNestedScroll(view);
                return;
        }
    }

    @Override
    public final void q(View view, View view2, int i, int i2) {
        switch (this.m0) {
            case 0:
                this.n0.b = i;
                return;
            default:
                a49 a49Var = this.n0;
                if (i2 == 1) {
                    a49Var.c = i;
                    return;
                } else {
                    a49Var.b = i;
                    return;
                }
        }
    }

    @Override
    public final void r(android.view.View r5, int r6, int r7, int[] r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bf6.r(android.view.View, int, int, int[], int):void");
    }

    public bf6(zuc zucVar, Context context) {
        super(context, null);
        this.p0 = zucVar;
        this.n0 = new a49((byte) 3);
    }

    private final void Z(View view) {
    }

    private final void Y(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
