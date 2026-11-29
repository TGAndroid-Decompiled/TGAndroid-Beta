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
public final class re6 extends rpa implements hn7 {
    public final byte m0 = 0;
    public final b39 n0;
    public boolean o0;
    public final e p0;

    public re6(te6 te6Var, Context context) {
        super(context, null);
        this.p0 = te6Var;
        this.o0 = true;
        this.n0 = new b39((byte) 3);
    }

    public final void X() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        utc utcVar = ((ytc) this.p0).t0;
        if (utcVar != null) {
            utcVar.e(obtain);
        }
        super.dispatchTouchEvent(obtain);
        obtain.recycle();
    }

    public final int a0(scc sccVar, int i) {
        int[] iArr = {0};
        c7b c7bVar = new c7b(iArr, (byte) 11);
        this.o0 = true;
        sccVar.j(c7bVar);
        try {
            sccVar.scrollBy(0, i);
            ArrayList arrayList = sccVar.x0;
            if (arrayList != null) {
                arrayList.remove(c7bVar);
            }
            this.o0 = false;
            return iArr[0];
        } catch (Throwable th) {
            ArrayList arrayList2 = sccVar.x0;
            if (arrayList2 != null) {
                arrayList2.remove(c7bVar);
            }
            this.o0 = false;
            throw th;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        utc utcVar;
        euc eucVar;
        boolean z;
        float f;
        float f2;
        boolean z2;
        bwc bwcVar;
        boolean z3;
        int i;
        boolean z4;
        int i2;
        bwc bwcVar2;
        float f3;
        Iterator it;
        boolean z5;
        byte b;
        long j;
        boolean z6;
        switch (this.m0) {
            case 1:
                ytc ytcVar = (ytc) this.p0;
                cwc cwcVar = ytcVar.k0;
                int i3 = 1;
                if (cwcVar != null) {
                    svc svcVar = cwcVar.C1;
                    LinkedHashMap linkedHashMap = cwcVar.f;
                    svc svcVar2 = cwcVar.B1;
                    boolean z7 = false;
                    if (!cwcVar.b && ((eucVar = cwcVar.c.E) == null || !eucVar.a || cwcVar.q0 || cwcVar.r0)) {
                        if (!cwcVar.b1 && !cwcVar.t0 && cwcVar.B()) {
                            if (cwcVar.i1) {
                                cwcVar.h0();
                            }
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked == 0) {
                                cwcVar.removeCallbacks(svcVar2);
                                cwcVar.removeCallbacks(svcVar);
                                cwcVar.h0 = null;
                                cwcVar.p0 = false;
                                cwcVar.j0 = false;
                                cwcVar.o0 = false;
                                cwcVar.n0 = false;
                                cwcVar.r0 = false;
                                cwcVar.q0 = false;
                                cwcVar.w0 = motionEvent.getPointerId(0);
                                float x = motionEvent.getX();
                                float y = motionEvent.getY();
                                float[] fArr = {x, y};
                                cwcVar.s.mapPoints(fArr);
                                bwc bwcVar3 = cwcVar.i0;
                                if (bwcVar3 == null || bwcVar3.H != 2) {
                                    i = 1;
                                } else {
                                    float Q = (cwcVar.Q(bwcVar3) * 0.5f) + hm.L(9.0f);
                                    double radians = Math.toRadians(bwcVar3.i.a);
                                    int i4 = -1;
                                    while (true) {
                                        i = i3;
                                        if (i4 <= i3) {
                                            float f4 = i4 * Q;
                                            double d = radians;
                                            float[] M = cwcVar.M((((float) Math.cos(d)) * f4) + bwcVar3.e.a + bwcVar3.n.a, (f4 * ((float) Math.sin(d))) + bwcVar3.f.a + bwcVar3.o.a);
                                            if (Utilities.t(x, y, M[0], M[i]) < hm.L(22.0f)) {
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
                                cwcVar.j0 = z4;
                                if (z4) {
                                    bwcVar2 = cwcVar.i0;
                                } else {
                                    float f5 = fArr[0];
                                    float f6 = fArr[i2];
                                    Iterator it2 = linkedHashMap.values().iterator();
                                    bwc bwcVar4 = null;
                                    while (it2.hasNext()) {
                                        bwc bwcVar5 = (bwc) it2.next();
                                        if (bwcVar5.H == 2 && Utilities.t(f5, f6, bwcVar5.e.a, bwcVar5.f.a) < cwcVar.Q(bwcVar5) * 0.44f) {
                                            if (bwcVar4 != null) {
                                                f3 = f6;
                                                it = it2;
                                                if (bwcVar5.I <= bwcVar4.I) {
                                                }
                                            } else {
                                                f3 = f6;
                                                it = it2;
                                            }
                                            bwcVar4 = bwcVar5;
                                        } else {
                                            f3 = f6;
                                            it = it2;
                                        }
                                        f6 = f3;
                                        it2 = it;
                                    }
                                    bwcVar2 = bwcVar4;
                                }
                                cwcVar.h0 = bwcVar2;
                                if (!cwcVar.j0 && bwcVar2 != cwcVar.i0) {
                                    cwcVar.i0 = null;
                                    cwcVar.h0();
                                }
                                bwc bwcVar6 = cwcVar.h0;
                                if (bwcVar6 != null) {
                                    z5 = i2;
                                } else {
                                    z5 = false;
                                }
                                cwcVar.v0 = z5;
                                if (bwcVar6 == null) {
                                    Iterator it3 = linkedHashMap.values().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            bwc bwcVar7 = (bwc) it3.next();
                                            RectF b0 = cwcVar.b0(bwcVar7);
                                            if (b0 != null && b0.contains(x, y)) {
                                                if (cwc.b(bwcVar7)) {
                                                    if (Math.abs(x - b0.centerX()) < b0.width() * 0.35f && Math.abs(y - b0.centerY()) < b0.height() * 0.35f) {
                                                        z6 = i2;
                                                    } else {
                                                        z6 = false;
                                                    }
                                                    cwcVar.s0 = z6;
                                                    cwcVar.h0 = bwcVar7;
                                                }
                                            }
                                        }
                                    }
                                }
                                bwc bwcVar8 = cwcVar.h0;
                                if (bwcVar8 != null && ((b = bwcVar8.H) == 0 || b == 2)) {
                                    cwcVar.y0 = x;
                                    cwcVar.z0 = y;
                                    SystemClock.uptimeMillis();
                                    bwc bwcVar9 = cwcVar.h0;
                                    cwcVar.L0 = bwcVar9.H;
                                    cwcVar.H0 = bwcVar9.e.b;
                                    cwcVar.I0 = bwcVar9.f.b;
                                    cwcVar.K0 = bwcVar9.i.b;
                                    cwcVar.J0 = bwcVar9.h.b;
                                    VelocityTracker velocityTracker = cwcVar.P0;
                                    if (velocityTracker != null) {
                                        velocityTracker.recycle();
                                    }
                                    VelocityTracker obtain = VelocityTracker.obtain();
                                    cwcVar.P0 = obtain;
                                    obtain.addMovement(motionEvent);
                                    if (cwcVar.j0) {
                                        cwcVar.C0 = Float.NaN;
                                        cwcVar.F0 = Float.NaN;
                                        cwcVar.D0 = 0.0f;
                                        bwc bwcVar10 = cwcVar.h0;
                                        cwcVar.E0 = bwcVar10.i.b;
                                        cwcVar.M0 = false;
                                        long j2 = cwcVar.O0 + 1;
                                        cwcVar.O0 = j2;
                                        bwcVar10.I = j2;
                                        cwcVar.N(bwcVar10, x, y);
                                    } else {
                                        if (cwcVar.v0) {
                                            j = 450;
                                        } else {
                                            j = 500;
                                        }
                                        cwcVar.postDelayed(svcVar2, j);
                                    }
                                    if (cwcVar.v0) {
                                        boolean z8 = i2;
                                        cwcVar.q0 = z8;
                                        cwcVar.getParent().requestDisallowInterceptTouchEvent(z8);
                                        cwcVar.h0();
                                        z7 = z8;
                                    } else {
                                        cwcVar.r0 = i2;
                                        cwcVar.postDelayed(svcVar, 170L);
                                    }
                                } else {
                                    cwcVar.h0 = null;
                                }
                                z7 = false;
                            } else {
                                if (cwcVar.q0 || cwcVar.r0) {
                                    VelocityTracker velocityTracker2 = cwcVar.P0;
                                    if (velocityTracker2 != null) {
                                        velocityTracker2.addMovement(motionEvent);
                                    }
                                    int findPointerIndex = motionEvent.findPointerIndex(cwcVar.w0);
                                    if (actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == cwcVar.w0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (findPointerIndex < 0) {
                                        if (cwcVar.r0) {
                                            cwcVar.a();
                                        } else {
                                            cwcVar.x(0.0f, 0.0f, true);
                                        }
                                    } else {
                                        float x2 = motionEvent.getX(findPointerIndex);
                                        float y2 = motionEvent.getY(findPointerIndex);
                                        if (cwcVar.r0) {
                                            if (actionMasked == 2 && Utilities.t(x2, y2, cwcVar.y0, cwcVar.z0) > ViewConfiguration.get(cwcVar.getContext()).getScaledTouchSlop()) {
                                                if (cwcVar.s0 && cwcVar.h0.H == 0) {
                                                    cwcVar.r0 = false;
                                                    cwcVar.q0 = true;
                                                    cwcVar.removeCallbacks(svcVar);
                                                    ((re6) cwcVar.d.b).X();
                                                    cwcVar.getParent().requestDisallowInterceptTouchEvent(true);
                                                    cwcVar.X(cwcVar.h0, x2, y2);
                                                    cwcVar.q(cwcVar.h0, x2, y2);
                                                    cwcVar.h0();
                                                } else {
                                                    z3 = false;
                                                    cwcVar.a();
                                                }
                                            } else {
                                                z3 = false;
                                                if (actionMasked == 1 || actionMasked == 3 || z) {
                                                    cwcVar.a();
                                                }
                                            }
                                            z7 = z3;
                                        } else {
                                            if (actionMasked == 2 && (bwcVar = cwcVar.h0) != null) {
                                                if (!cwcVar.o0 && !cwcVar.j0) {
                                                    if (Utilities.t(x2, y2, cwcVar.y0, cwcVar.z0) > ViewConfiguration.get(cwcVar.getContext()).getScaledTouchSlop()) {
                                                        cwcVar.removeCallbacks(svcVar2);
                                                        if (!cwcVar.n0 && (cwcVar.v0 || cwcVar.h0.H == 0)) {
                                                            cwcVar.X(cwcVar.h0, x2, y2);
                                                        }
                                                        if (cwcVar.n0) {
                                                            cwcVar.q(cwcVar.h0, x2, y2);
                                                        }
                                                    }
                                                } else {
                                                    cwcVar.N(bwcVar, x2, y2);
                                                }
                                                cwcVar.h0();
                                            }
                                            if (actionMasked == 1 || actionMasked == 3 || z) {
                                                VelocityTracker velocityTracker3 = cwcVar.P0;
                                                if (velocityTracker3 != null) {
                                                    velocityTracker3.computeCurrentVelocity(1000);
                                                    f = cwcVar.P0.getXVelocity(cwcVar.w0);
                                                    f2 = cwcVar.P0.getYVelocity(cwcVar.w0);
                                                } else {
                                                    f = 0.0f;
                                                    f2 = 0.0f;
                                                }
                                                if (actionMasked == 3) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                cwcVar.x(f, f2, z2);
                                            }
                                        }
                                    }
                                    z7 = true;
                                }
                                z7 = false;
                            }
                        } else {
                            z7 = cwcVar.q0;
                        }
                    }
                    if (z7) {
                        return true;
                    }
                }
                utc utcVar2 = ytcVar.t0;
                if (utcVar2 != null) {
                    utcVar2.e(motionEvent);
                }
                boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                if (motionEvent.getActionMasked() == 1 && (utcVar = ytcVar.t0) != null) {
                    boc bocVar = utcVar.i;
                    wa waVar = utcVar.c;
                    if (waVar != null) {
                        waVar.removeCallbacks(bocVar);
                        utcVar.c.post(bocVar);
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
        b39 b39Var = this.n0;
        switch (b) {
            case 0:
                b39Var.b = 0;
                return;
            default:
                if (i == 1) {
                    b39Var.c = 0;
                } else {
                    b39Var.b = 0;
                }
                utc utcVar = ((ytc) this.p0).t0;
                if (utcVar != null) {
                    boc bocVar = utcVar.i;
                    wa waVar = utcVar.c;
                    if (waVar != null) {
                        waVar.removeCallbacks(bocVar);
                        utcVar.c.post(bocVar);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        me6 me6Var;
        scc r0;
        byte b = this.m0;
        e eVar = this.p0;
        switch (b) {
            case 0:
                te6 te6Var = (te6) eVar;
                try {
                    if (view == te6Var.R && (me6Var = te6Var.R0) != null && me6Var.isAttachedToWindow()) {
                        u99 currentListView = te6Var.R0.getCurrentListView();
                        int top = te6Var.R0.getTop();
                        if (currentListView != null && top == 0) {
                            iArr[1] = i4;
                            currentListView.scrollBy(0, i4);
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    fd4.g(th, true);
                    hm.c3(new z76(this, (byte) 7));
                    return;
                }
            default:
                ytc ytcVar = (ytc) eVar;
                if (!this.o0 && i4 != 0 && (r0 = ytcVar.r0()) != null) {
                    if (view == ytcVar.a && ytcVar.v0()) {
                        iArr[1] = a0(r0, i4) + iArr[1];
                        return;
                    } else if (view == r0 && i4 < 0) {
                        iArr[1] = a0(ytcVar.a, i4) + iArr[1];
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
                if (((te6) this.p0).R0 == null || i != 2) {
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
                te6 te6Var = (te6) this.p0;
                if (z) {
                    te6Var.n0(this.o0);
                    this.o0 = false;
                    return;
                }
                te6Var.N0(true);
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
                ytc ytcVar = (ytc) this.p0;
                if (ytcVar.r != size) {
                    ytcVar.r = size;
                    mtc mtcVar = ytcVar.e;
                    if (mtcVar != null) {
                        mtcVar.requestLayout();
                    }
                    ktc ktcVar = ytcVar.f;
                    if (ktcVar != null) {
                        ktcVar.requestLayout();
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
        utc utcVar;
        switch (this.m0) {
            case 1:
                ytc ytcVar = (ytc) this.p0;
                if (view == ytcVar.r0() && (utcVar = ytcVar.t0) != null) {
                    return utcVar.a((int) f, (int) f2);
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
                b39 b39Var = this.n0;
                if (i2 == 1) {
                    b39Var.c = i;
                    return;
                } else {
                    b39Var.b = i;
                    return;
                }
        }
    }

    @Override
    public final void r(android.view.View r5, int r6, int r7, int[] r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.re6.r(android.view.View, int, int, int[], int):void");
    }

    public re6(ytc ytcVar, Context context) {
        super(context, null);
        this.p0 = ytcVar;
        this.n0 = new b39((byte) 3);
    }

    private final void Z(View view) {
    }

    private final void Y(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
