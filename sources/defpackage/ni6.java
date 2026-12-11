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
public final class ni6 extends bva implements qq7 {
    public final byte T = 1;
    public final k89 U;
    public boolean V;
    public final e W;

    public ni6(pi6 pi6Var, Context context) {
        super(context, null);
        this.W = pi6Var;
        this.V = true;
        this.U = new k89((byte) 3);
    }

    public final void R() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        dzc dzcVar = ((hzc) this.W).y0;
        if (dzcVar != null) {
            dzcVar.f(obtain);
        }
        super.dispatchTouchEvent(obtain);
        obtain.recycle();
    }

    public final int U(whc whcVar, int i) {
        int[] iArr = {0};
        y6b y6bVar = new y6b(iArr, (byte) 14);
        this.V = true;
        whcVar.j(y6bVar);
        try {
            whcVar.scrollBy(0, i);
            whcVar.u0(y6bVar);
            this.V = false;
            return iArr[0];
        } catch (Throwable th) {
            whcVar.u0(y6bVar);
            this.V = false;
            throw th;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        dzc dzcVar;
        nzc nzcVar;
        boolean z;
        float f;
        float f2;
        boolean z2;
        j1d j1dVar;
        boolean z3;
        int i;
        boolean z4;
        int i2;
        j1d j1dVar2;
        float f3;
        Iterator it;
        boolean z5;
        byte b;
        long j;
        boolean z6;
        switch (this.T) {
            case 1:
                hzc hzcVar = (hzc) this.W;
                k1d k1dVar = hzcVar.p0;
                int i3 = 1;
                if (k1dVar != null) {
                    a1d a1dVar = k1dVar.C1;
                    LinkedHashMap linkedHashMap = k1dVar.f;
                    a1d a1dVar2 = k1dVar.B1;
                    boolean z7 = false;
                    if (!k1dVar.b && ((nzcVar = k1dVar.c.E) == null || !nzcVar.a || k1dVar.q0 || k1dVar.r0)) {
                        if (!k1dVar.b1 && !k1dVar.t0 && k1dVar.B()) {
                            if (k1dVar.i1) {
                                k1dVar.h0();
                            }
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked == 0) {
                                k1dVar.removeCallbacks(a1dVar2);
                                k1dVar.removeCallbacks(a1dVar);
                                k1dVar.h0 = null;
                                k1dVar.p0 = false;
                                k1dVar.j0 = false;
                                k1dVar.o0 = false;
                                k1dVar.n0 = false;
                                k1dVar.r0 = false;
                                k1dVar.q0 = false;
                                k1dVar.w0 = motionEvent.getPointerId(0);
                                float x = motionEvent.getX();
                                float y = motionEvent.getY();
                                float[] fArr = {x, y};
                                k1dVar.s.mapPoints(fArr);
                                j1d j1dVar3 = k1dVar.i0;
                                if (j1dVar3 == null || j1dVar3.H != 2) {
                                    i = 1;
                                } else {
                                    float Q = (k1dVar.Q(j1dVar3) * 0.5f) + am.M(9.0f);
                                    double radians = Math.toRadians(j1dVar3.i.a);
                                    int i4 = -1;
                                    while (true) {
                                        i = i3;
                                        if (i4 <= i3) {
                                            float f4 = i4 * Q;
                                            double d = radians;
                                            float[] M = k1dVar.M((((float) Math.cos(d)) * f4) + j1dVar3.e.a + j1dVar3.n.a, (f4 * ((float) Math.sin(d))) + j1dVar3.f.a + j1dVar3.o.a);
                                            if (Utilities.t(x, y, M[0], M[i]) < am.M(22.0f)) {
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
                                k1dVar.j0 = z4;
                                if (z4) {
                                    j1dVar2 = k1dVar.i0;
                                } else {
                                    float f5 = fArr[0];
                                    float f6 = fArr[i2];
                                    Iterator it2 = linkedHashMap.values().iterator();
                                    j1d j1dVar4 = null;
                                    while (it2.hasNext()) {
                                        j1d j1dVar5 = (j1d) it2.next();
                                        if (j1dVar5.H == 2 && Utilities.t(f5, f6, j1dVar5.e.a, j1dVar5.f.a) < k1dVar.Q(j1dVar5) * 0.44f) {
                                            if (j1dVar4 != null) {
                                                f3 = f6;
                                                it = it2;
                                                if (j1dVar5.I <= j1dVar4.I) {
                                                }
                                            } else {
                                                f3 = f6;
                                                it = it2;
                                            }
                                            j1dVar4 = j1dVar5;
                                        } else {
                                            f3 = f6;
                                            it = it2;
                                        }
                                        f6 = f3;
                                        it2 = it;
                                    }
                                    j1dVar2 = j1dVar4;
                                }
                                k1dVar.h0 = j1dVar2;
                                if (!k1dVar.j0 && j1dVar2 != k1dVar.i0) {
                                    k1dVar.i0 = null;
                                    k1dVar.h0();
                                }
                                j1d j1dVar6 = k1dVar.h0;
                                if (j1dVar6 != null) {
                                    z5 = i2;
                                } else {
                                    z5 = false;
                                }
                                k1dVar.v0 = z5;
                                if (j1dVar6 == null) {
                                    Iterator it3 = linkedHashMap.values().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            j1d j1dVar7 = (j1d) it3.next();
                                            RectF b0 = k1dVar.b0(j1dVar7);
                                            if (b0 != null && b0.contains(x, y)) {
                                                if (k1d.b(j1dVar7)) {
                                                    if (Math.abs(x - b0.centerX()) < b0.width() * 0.35f && Math.abs(y - b0.centerY()) < b0.height() * 0.35f) {
                                                        z6 = i2;
                                                    } else {
                                                        z6 = false;
                                                    }
                                                    k1dVar.s0 = z6;
                                                    k1dVar.h0 = j1dVar7;
                                                }
                                            }
                                        }
                                    }
                                }
                                j1d j1dVar8 = k1dVar.h0;
                                if (j1dVar8 != null && ((b = j1dVar8.H) == 0 || b == 2)) {
                                    k1dVar.y0 = x;
                                    k1dVar.z0 = y;
                                    SystemClock.uptimeMillis();
                                    j1d j1dVar9 = k1dVar.h0;
                                    k1dVar.L0 = j1dVar9.H;
                                    k1dVar.H0 = j1dVar9.e.b;
                                    k1dVar.I0 = j1dVar9.f.b;
                                    k1dVar.K0 = j1dVar9.i.b;
                                    k1dVar.J0 = j1dVar9.h.b;
                                    VelocityTracker velocityTracker = k1dVar.P0;
                                    if (velocityTracker != null) {
                                        velocityTracker.recycle();
                                    }
                                    VelocityTracker obtain = VelocityTracker.obtain();
                                    k1dVar.P0 = obtain;
                                    obtain.addMovement(motionEvent);
                                    if (k1dVar.j0) {
                                        k1dVar.C0 = Float.NaN;
                                        k1dVar.F0 = Float.NaN;
                                        k1dVar.D0 = 0.0f;
                                        j1d j1dVar10 = k1dVar.h0;
                                        k1dVar.E0 = j1dVar10.i.b;
                                        k1dVar.M0 = false;
                                        long j2 = k1dVar.O0 + 1;
                                        k1dVar.O0 = j2;
                                        j1dVar10.I = j2;
                                        k1dVar.N(j1dVar10, x, y);
                                    } else {
                                        if (k1dVar.v0) {
                                            j = 450;
                                        } else {
                                            j = 500;
                                        }
                                        k1dVar.postDelayed(a1dVar2, j);
                                    }
                                    if (k1dVar.v0) {
                                        boolean z8 = i2;
                                        k1dVar.q0 = z8;
                                        k1dVar.getParent().requestDisallowInterceptTouchEvent(z8);
                                        k1dVar.h0();
                                        z7 = z8;
                                    } else {
                                        k1dVar.r0 = i2;
                                        k1dVar.postDelayed(a1dVar, 170L);
                                    }
                                } else {
                                    k1dVar.h0 = null;
                                }
                                z7 = false;
                            } else {
                                if (k1dVar.q0 || k1dVar.r0) {
                                    VelocityTracker velocityTracker2 = k1dVar.P0;
                                    if (velocityTracker2 != null) {
                                        velocityTracker2.addMovement(motionEvent);
                                    }
                                    int findPointerIndex = motionEvent.findPointerIndex(k1dVar.w0);
                                    if (actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == k1dVar.w0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (findPointerIndex < 0) {
                                        if (k1dVar.r0) {
                                            k1dVar.a();
                                        } else {
                                            k1dVar.x(0.0f, 0.0f, true);
                                        }
                                    } else {
                                        float x2 = motionEvent.getX(findPointerIndex);
                                        float y2 = motionEvent.getY(findPointerIndex);
                                        if (k1dVar.r0) {
                                            if (actionMasked == 2 && Utilities.t(x2, y2, k1dVar.y0, k1dVar.z0) > ViewConfiguration.get(k1dVar.getContext()).getScaledTouchSlop()) {
                                                if (k1dVar.s0 && k1dVar.h0.H == 0) {
                                                    k1dVar.r0 = false;
                                                    k1dVar.q0 = true;
                                                    k1dVar.removeCallbacks(a1dVar);
                                                    ((ni6) k1dVar.d.b).R();
                                                    k1dVar.getParent().requestDisallowInterceptTouchEvent(true);
                                                    k1dVar.X(k1dVar.h0, x2, y2);
                                                    k1dVar.q(k1dVar.h0, x2, y2);
                                                    k1dVar.h0();
                                                } else {
                                                    z3 = false;
                                                    k1dVar.a();
                                                }
                                            } else {
                                                z3 = false;
                                                if (actionMasked == 1 || actionMasked == 3 || z) {
                                                    k1dVar.a();
                                                }
                                            }
                                            z7 = z3;
                                        } else {
                                            if (actionMasked == 2 && (j1dVar = k1dVar.h0) != null) {
                                                if (!k1dVar.o0 && !k1dVar.j0) {
                                                    if (Utilities.t(x2, y2, k1dVar.y0, k1dVar.z0) > ViewConfiguration.get(k1dVar.getContext()).getScaledTouchSlop()) {
                                                        k1dVar.removeCallbacks(a1dVar2);
                                                        if (!k1dVar.n0 && (k1dVar.v0 || k1dVar.h0.H == 0)) {
                                                            k1dVar.X(k1dVar.h0, x2, y2);
                                                        }
                                                        if (k1dVar.n0) {
                                                            k1dVar.q(k1dVar.h0, x2, y2);
                                                        }
                                                    }
                                                } else {
                                                    k1dVar.N(j1dVar, x2, y2);
                                                }
                                                k1dVar.h0();
                                            }
                                            if (actionMasked == 1 || actionMasked == 3 || z) {
                                                VelocityTracker velocityTracker3 = k1dVar.P0;
                                                if (velocityTracker3 != null) {
                                                    velocityTracker3.computeCurrentVelocity(1000);
                                                    f = k1dVar.P0.getXVelocity(k1dVar.w0);
                                                    f2 = k1dVar.P0.getYVelocity(k1dVar.w0);
                                                } else {
                                                    f = 0.0f;
                                                    f2 = 0.0f;
                                                }
                                                if (actionMasked == 3) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                k1dVar.x(f, f2, z2);
                                            }
                                        }
                                    }
                                    z7 = true;
                                }
                                z7 = false;
                            }
                        } else {
                            z7 = k1dVar.q0;
                        }
                    }
                    if (z7) {
                        return true;
                    }
                }
                dzc dzcVar2 = hzcVar.y0;
                if (dzcVar2 != null) {
                    dzcVar2.f(motionEvent);
                }
                boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                if (motionEvent.getActionMasked() == 1 && (dzcVar = hzcVar.y0) != null) {
                    jnc jncVar = dzcVar.i;
                    ya yaVar = dzcVar.c;
                    if (yaVar != null) {
                        yaVar.removeCallbacks(jncVar);
                        dzcVar.c.post(jncVar);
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
        k89 k89Var = this.U;
        switch (b) {
            case 0:
                k89Var.b = 0;
                return;
            default:
                if (i == 1) {
                    k89Var.c = 0;
                } else {
                    k89Var.b = 0;
                }
                dzc dzcVar = ((hzc) this.W).y0;
                if (dzcVar != null) {
                    jnc jncVar = dzcVar.i;
                    ya yaVar = dzcVar.c;
                    if (yaVar != null) {
                        yaVar.removeCallbacks(jncVar);
                        dzcVar.c.post(jncVar);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        ii6 ii6Var;
        whc s0;
        byte b = this.T;
        e eVar = this.W;
        switch (b) {
            case 0:
                pi6 pi6Var = (pi6) eVar;
                try {
                    if (view == pi6Var.R && (ii6Var = pi6Var.R0) != null && ii6Var.isAttachedToWindow()) {
                        ye9 currentListView = pi6Var.R0.getCurrentListView();
                        int top = pi6Var.R0.getTop();
                        if (currentListView != null && top == 0) {
                            iArr[1] = i4;
                            currentListView.scrollBy(0, i4);
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    lf4.g(th, true);
                    am.f3(new s76(this, (byte) 9));
                    return;
                }
            default:
                hzc hzcVar = (hzc) eVar;
                if (!this.V && i4 != 0 && (s0 = hzcVar.s0()) != null) {
                    if (view == hzcVar.a && hzcVar.w0()) {
                        iArr[1] = U(s0, i4) + iArr[1];
                        return;
                    } else if (view == s0 && i4 < 0) {
                        iArr[1] = U(hzcVar.a, i4) + iArr[1];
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
                if (((pi6) this.W).R0 == null || i != 2) {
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
                pi6 pi6Var = (pi6) this.W;
                if (z) {
                    pi6Var.o0(this.V);
                    this.V = false;
                    return;
                }
                pi6Var.O0(true);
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
                hzc hzcVar = (hzc) this.W;
                if (hzcVar.r != size) {
                    hzcVar.r = size;
                    vyc vycVar = hzcVar.e;
                    if (vycVar != null) {
                        vycVar.requestLayout();
                    }
                    tyc tycVar = hzcVar.f;
                    if (tycVar != null) {
                        tycVar.requestLayout();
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
        dzc dzcVar;
        switch (this.T) {
            case 1:
                hzc hzcVar = (hzc) this.W;
                if (view == hzcVar.s0() && (dzcVar = hzcVar.y0) != null) {
                    return dzcVar.a((int) f, (int) f2);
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
                k89 k89Var = this.U;
                if (i2 == 1) {
                    k89Var.c = i;
                    return;
                } else {
                    k89Var.b = i;
                    return;
                }
        }
    }

    @Override
    public final void r(android.view.View r5, int r6, int r7, int[] r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ni6.r(android.view.View, int, int, int[], int):void");
    }

    public ni6(hzc hzcVar, Context context) {
        super(context, null);
        this.W = hzcVar;
        this.U = new k89((byte) 3);
    }

    private final void T(View view) {
    }

    private final void S(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
