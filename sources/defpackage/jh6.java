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
public final class jh6 extends kua implements vp7 {
    public final byte T = 0;
    public final n79 U;
    public boolean V;
    public final e W;

    public jh6(lh6 lh6Var, Context context) {
        super(context, null);
        this.W = lh6Var;
        this.V = true;
        this.U = new n79((byte) 3);
    }

    public final void R() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        syc sycVar = ((wyc) this.W).y0;
        if (sycVar != null) {
            sycVar.f(obtain);
        }
        super.dispatchTouchEvent(obtain);
        obtain.recycle();
    }

    public final int U(mhc mhcVar, int i) {
        int[] iArr = {0};
        y6b y6bVar = new y6b(iArr, (byte) 13);
        this.V = true;
        mhcVar.j(y6bVar);
        try {
            mhcVar.scrollBy(0, i);
            mhcVar.u0(y6bVar);
            this.V = false;
            return iArr[0];
        } catch (Throwable th) {
            mhcVar.u0(y6bVar);
            this.V = false;
            throw th;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        syc sycVar;
        dzc dzcVar;
        boolean z;
        float f;
        float f2;
        boolean z2;
        z0d z0dVar;
        boolean z3;
        int i;
        boolean z4;
        int i2;
        z0d z0dVar2;
        float f3;
        Iterator it;
        boolean z5;
        byte b;
        long j;
        boolean z6;
        switch (this.T) {
            case 1:
                wyc wycVar = (wyc) this.W;
                a1d a1dVar = wycVar.p0;
                int i3 = 1;
                if (a1dVar != null) {
                    q0d q0dVar = a1dVar.C1;
                    LinkedHashMap linkedHashMap = a1dVar.f;
                    q0d q0dVar2 = a1dVar.B1;
                    boolean z7 = false;
                    if (!a1dVar.b && ((dzcVar = a1dVar.c.E) == null || !dzcVar.a || a1dVar.q0 || a1dVar.r0)) {
                        if (!a1dVar.b1 && !a1dVar.t0 && a1dVar.B()) {
                            if (a1dVar.i1) {
                                a1dVar.h0();
                            }
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked == 0) {
                                a1dVar.removeCallbacks(q0dVar2);
                                a1dVar.removeCallbacks(q0dVar);
                                a1dVar.h0 = null;
                                a1dVar.p0 = false;
                                a1dVar.j0 = false;
                                a1dVar.o0 = false;
                                a1dVar.n0 = false;
                                a1dVar.r0 = false;
                                a1dVar.q0 = false;
                                a1dVar.w0 = motionEvent.getPointerId(0);
                                float x = motionEvent.getX();
                                float y = motionEvent.getY();
                                float[] fArr = {x, y};
                                a1dVar.s.mapPoints(fArr);
                                z0d z0dVar3 = a1dVar.i0;
                                if (z0dVar3 == null || z0dVar3.H != 2) {
                                    i = 1;
                                } else {
                                    float Q = (a1dVar.Q(z0dVar3) * 0.5f) + ul.M(9.0f);
                                    double radians = Math.toRadians(z0dVar3.i.a);
                                    int i4 = -1;
                                    while (true) {
                                        i = i3;
                                        if (i4 <= i3) {
                                            float f4 = i4 * Q;
                                            double d = radians;
                                            float[] M = a1dVar.M((((float) Math.cos(d)) * f4) + z0dVar3.e.a + z0dVar3.n.a, (f4 * ((float) Math.sin(d))) + z0dVar3.f.a + z0dVar3.o.a);
                                            if (Utilities.t(x, y, M[0], M[i]) < ul.M(22.0f)) {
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
                                a1dVar.j0 = z4;
                                if (z4) {
                                    z0dVar2 = a1dVar.i0;
                                } else {
                                    float f5 = fArr[0];
                                    float f6 = fArr[i2];
                                    Iterator it2 = linkedHashMap.values().iterator();
                                    z0d z0dVar4 = null;
                                    while (it2.hasNext()) {
                                        z0d z0dVar5 = (z0d) it2.next();
                                        if (z0dVar5.H == 2 && Utilities.t(f5, f6, z0dVar5.e.a, z0dVar5.f.a) < a1dVar.Q(z0dVar5) * 0.44f) {
                                            if (z0dVar4 != null) {
                                                f3 = f6;
                                                it = it2;
                                                if (z0dVar5.I <= z0dVar4.I) {
                                                }
                                            } else {
                                                f3 = f6;
                                                it = it2;
                                            }
                                            z0dVar4 = z0dVar5;
                                        } else {
                                            f3 = f6;
                                            it = it2;
                                        }
                                        f6 = f3;
                                        it2 = it;
                                    }
                                    z0dVar2 = z0dVar4;
                                }
                                a1dVar.h0 = z0dVar2;
                                if (!a1dVar.j0 && z0dVar2 != a1dVar.i0) {
                                    a1dVar.i0 = null;
                                    a1dVar.h0();
                                }
                                z0d z0dVar6 = a1dVar.h0;
                                if (z0dVar6 != null) {
                                    z5 = i2;
                                } else {
                                    z5 = false;
                                }
                                a1dVar.v0 = z5;
                                if (z0dVar6 == null) {
                                    Iterator it3 = linkedHashMap.values().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            z0d z0dVar7 = (z0d) it3.next();
                                            RectF b0 = a1dVar.b0(z0dVar7);
                                            if (b0 != null && b0.contains(x, y)) {
                                                if (a1d.b(z0dVar7)) {
                                                    if (Math.abs(x - b0.centerX()) < b0.width() * 0.35f && Math.abs(y - b0.centerY()) < b0.height() * 0.35f) {
                                                        z6 = i2;
                                                    } else {
                                                        z6 = false;
                                                    }
                                                    a1dVar.s0 = z6;
                                                    a1dVar.h0 = z0dVar7;
                                                }
                                            }
                                        }
                                    }
                                }
                                z0d z0dVar8 = a1dVar.h0;
                                if (z0dVar8 != null && ((b = z0dVar8.H) == 0 || b == 2)) {
                                    a1dVar.y0 = x;
                                    a1dVar.z0 = y;
                                    SystemClock.uptimeMillis();
                                    z0d z0dVar9 = a1dVar.h0;
                                    a1dVar.L0 = z0dVar9.H;
                                    a1dVar.H0 = z0dVar9.e.b;
                                    a1dVar.I0 = z0dVar9.f.b;
                                    a1dVar.K0 = z0dVar9.i.b;
                                    a1dVar.J0 = z0dVar9.h.b;
                                    VelocityTracker velocityTracker = a1dVar.P0;
                                    if (velocityTracker != null) {
                                        velocityTracker.recycle();
                                    }
                                    VelocityTracker obtain = VelocityTracker.obtain();
                                    a1dVar.P0 = obtain;
                                    obtain.addMovement(motionEvent);
                                    if (a1dVar.j0) {
                                        a1dVar.C0 = Float.NaN;
                                        a1dVar.F0 = Float.NaN;
                                        a1dVar.D0 = 0.0f;
                                        z0d z0dVar10 = a1dVar.h0;
                                        a1dVar.E0 = z0dVar10.i.b;
                                        a1dVar.M0 = false;
                                        long j2 = a1dVar.O0 + 1;
                                        a1dVar.O0 = j2;
                                        z0dVar10.I = j2;
                                        a1dVar.N(z0dVar10, x, y);
                                    } else {
                                        if (a1dVar.v0) {
                                            j = 450;
                                        } else {
                                            j = 500;
                                        }
                                        a1dVar.postDelayed(q0dVar2, j);
                                    }
                                    if (a1dVar.v0) {
                                        boolean z8 = i2;
                                        a1dVar.q0 = z8;
                                        a1dVar.getParent().requestDisallowInterceptTouchEvent(z8);
                                        a1dVar.h0();
                                        z7 = z8;
                                    } else {
                                        a1dVar.r0 = i2;
                                        a1dVar.postDelayed(q0dVar, 170L);
                                    }
                                } else {
                                    a1dVar.h0 = null;
                                }
                                z7 = false;
                            } else {
                                if (a1dVar.q0 || a1dVar.r0) {
                                    VelocityTracker velocityTracker2 = a1dVar.P0;
                                    if (velocityTracker2 != null) {
                                        velocityTracker2.addMovement(motionEvent);
                                    }
                                    int findPointerIndex = motionEvent.findPointerIndex(a1dVar.w0);
                                    if (actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == a1dVar.w0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (findPointerIndex < 0) {
                                        if (a1dVar.r0) {
                                            a1dVar.a();
                                        } else {
                                            a1dVar.x(0.0f, 0.0f, true);
                                        }
                                    } else {
                                        float x2 = motionEvent.getX(findPointerIndex);
                                        float y2 = motionEvent.getY(findPointerIndex);
                                        if (a1dVar.r0) {
                                            if (actionMasked == 2 && Utilities.t(x2, y2, a1dVar.y0, a1dVar.z0) > ViewConfiguration.get(a1dVar.getContext()).getScaledTouchSlop()) {
                                                if (a1dVar.s0 && a1dVar.h0.H == 0) {
                                                    a1dVar.r0 = false;
                                                    a1dVar.q0 = true;
                                                    a1dVar.removeCallbacks(q0dVar);
                                                    ((jh6) a1dVar.d.b).R();
                                                    a1dVar.getParent().requestDisallowInterceptTouchEvent(true);
                                                    a1dVar.X(a1dVar.h0, x2, y2);
                                                    a1dVar.q(a1dVar.h0, x2, y2);
                                                    a1dVar.h0();
                                                } else {
                                                    z3 = false;
                                                    a1dVar.a();
                                                }
                                            } else {
                                                z3 = false;
                                                if (actionMasked == 1 || actionMasked == 3 || z) {
                                                    a1dVar.a();
                                                }
                                            }
                                            z7 = z3;
                                        } else {
                                            if (actionMasked == 2 && (z0dVar = a1dVar.h0) != null) {
                                                if (!a1dVar.o0 && !a1dVar.j0) {
                                                    if (Utilities.t(x2, y2, a1dVar.y0, a1dVar.z0) > ViewConfiguration.get(a1dVar.getContext()).getScaledTouchSlop()) {
                                                        a1dVar.removeCallbacks(q0dVar2);
                                                        if (!a1dVar.n0 && (a1dVar.v0 || a1dVar.h0.H == 0)) {
                                                            a1dVar.X(a1dVar.h0, x2, y2);
                                                        }
                                                        if (a1dVar.n0) {
                                                            a1dVar.q(a1dVar.h0, x2, y2);
                                                        }
                                                    }
                                                } else {
                                                    a1dVar.N(z0dVar, x2, y2);
                                                }
                                                a1dVar.h0();
                                            }
                                            if (actionMasked == 1 || actionMasked == 3 || z) {
                                                VelocityTracker velocityTracker3 = a1dVar.P0;
                                                if (velocityTracker3 != null) {
                                                    velocityTracker3.computeCurrentVelocity(1000);
                                                    f = a1dVar.P0.getXVelocity(a1dVar.w0);
                                                    f2 = a1dVar.P0.getYVelocity(a1dVar.w0);
                                                } else {
                                                    f = 0.0f;
                                                    f2 = 0.0f;
                                                }
                                                if (actionMasked == 3) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                a1dVar.x(f, f2, z2);
                                            }
                                        }
                                    }
                                    z7 = true;
                                }
                                z7 = false;
                            }
                        } else {
                            z7 = a1dVar.q0;
                        }
                    }
                    if (z7) {
                        return true;
                    }
                }
                syc sycVar2 = wycVar.y0;
                if (sycVar2 != null) {
                    sycVar2.f(motionEvent);
                }
                boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                if (motionEvent.getActionMasked() == 1 && (sycVar = wycVar.y0) != null) {
                    unc uncVar = sycVar.i;
                    ya yaVar = sycVar.c;
                    if (yaVar != null) {
                        yaVar.removeCallbacks(uncVar);
                        sycVar.c.post(uncVar);
                    }
                }
                return dispatchTouchEvent;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final int getNestedScrollAxes() {
        switch (this.T) {
            case 1:
                return this.U.b();
            default:
                return super.getNestedScrollAxes();
        }
    }

    @Override
    public final void k(int i, View view) {
        byte b = this.T;
        n79 n79Var = this.U;
        switch (b) {
            case 0:
                n79Var.b = 0;
                return;
            default:
                if (i == 1) {
                    n79Var.c = 0;
                } else {
                    n79Var.b = 0;
                }
                syc sycVar = ((wyc) this.W).y0;
                if (sycVar != null) {
                    unc uncVar = sycVar.i;
                    ya yaVar = sycVar.c;
                    if (yaVar != null) {
                        yaVar.removeCallbacks(uncVar);
                        sycVar.c.post(uncVar);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        eh6 eh6Var;
        mhc r0;
        byte b = this.T;
        e eVar = this.W;
        switch (b) {
            case 0:
                lh6 lh6Var = (lh6) eVar;
                try {
                    if (view == lh6Var.R && (eh6Var = lh6Var.R0) != null && eh6Var.isAttachedToWindow()) {
                        ce9 currentListView = lh6Var.R0.getCurrentListView();
                        int top = lh6Var.R0.getTop();
                        if (currentListView != null && top == 0) {
                            iArr[1] = i4;
                            currentListView.scrollBy(0, i4);
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    if4.g(th, true);
                    ul.e3(new pa6(this, (byte) 7));
                    return;
                }
            default:
                wyc wycVar = (wyc) eVar;
                if (!this.V && i4 != 0 && (r0 = wycVar.r0()) != null) {
                    if (view == wycVar.a && wycVar.v0()) {
                        iArr[1] = U(r0, i4) + iArr[1];
                        return;
                    } else if (view == r0 && i4 < 0) {
                        iArr[1] = U(wycVar.a, i4) + iArr[1];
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
        switch (this.T) {
            case 0:
                return;
            default:
                l(view, i, i2, i3, i4, i5, new int[2]);
                return;
        }
    }

    @Override
    public final boolean n(View view, View view2, int i, int i2) {
        switch (this.T) {
            case 0:
                if (((lh6) this.W).R0 == null || i != 2) {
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
        switch (this.T) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                lh6 lh6Var = (lh6) this.W;
                if (z) {
                    lh6Var.n0(this.V);
                    this.V = false;
                    return;
                }
                lh6Var.N0(true);
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.T) {
            case 1:
                int size = (int) (View.MeasureSpec.getSize(i2) * 0.75f);
                wyc wycVar = (wyc) this.W;
                if (wycVar.r != size) {
                    wycVar.r = size;
                    kyc kycVar = wycVar.e;
                    if (kycVar != null) {
                        kycVar.requestLayout();
                    }
                    iyc iycVar = wycVar.f;
                    if (iycVar != null) {
                        iycVar.requestLayout();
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
        syc sycVar;
        switch (this.T) {
            case 1:
                wyc wycVar = (wyc) this.W;
                if (view == wycVar.r0() && (sycVar = wycVar.y0) != null) {
                    return sycVar.a((int) f, (int) f2);
                }
                return false;
            default:
                return super.onNestedPreFling(view, f, f2);
        }
    }

    @Override
    public final void onStopNestedScroll(View view) {
        switch (this.T) {
            case 0:
                return;
            default:
                super.onStopNestedScroll(view);
                return;
        }
    }

    @Override
    public final void q(View view, View view2, int i, int i2) {
        switch (this.T) {
            case 0:
                this.U.b = i;
                return;
            default:
                n79 n79Var = this.U;
                if (i2 == 1) {
                    n79Var.c = i;
                    return;
                } else {
                    n79Var.b = i;
                    return;
                }
        }
    }

    @Override
    public final void r(android.view.View r5, int r6, int r7, int[] r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jh6.r(android.view.View, int, int, int[], int):void");
    }

    public jh6(wyc wycVar, Context context) {
        super(context, null);
        this.W = wycVar;
        this.U = new n79((byte) 3);
    }

    private final void T(View view) {
    }

    private final void S(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
