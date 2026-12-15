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
public final class mj6 extends nwa implements qr7 {
    public final byte U = 1;
    public final p99 V;
    public boolean W;
    public final e a0;

    public mj6(oj6 oj6Var, Context context) {
        super(context, null);
        this.a0 = oj6Var;
        this.W = true;
        this.V = new p99((byte) 3);
    }

    public final void R() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        g1d g1dVar = ((k1d) this.a0).y0;
        if (g1dVar != null) {
            g1dVar.f(obtain);
        }
        super.dispatchTouchEvent(obtain);
        obtain.recycle();
    }

    public final int U(yjc yjcVar, int i) {
        int[] iArr = {0};
        o8b o8bVar = new o8b(iArr, (byte) 14);
        this.W = true;
        yjcVar.k(o8bVar);
        try {
            yjcVar.scrollBy(0, i);
            yjcVar.v0(o8bVar);
            this.W = false;
            return iArr[0];
        } catch (Throwable th) {
            yjcVar.v0(o8bVar);
            this.W = false;
            throw th;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        g1d g1dVar;
        q1d q1dVar;
        boolean z;
        float f;
        float f2;
        boolean z2;
        o3d o3dVar;
        boolean z3;
        int i;
        boolean z4;
        int i2;
        o3d o3dVar2;
        float f3;
        Iterator it;
        boolean z5;
        byte b;
        long j;
        boolean z6;
        switch (this.U) {
            case 1:
                k1d k1dVar = (k1d) this.a0;
                p3d p3dVar = k1dVar.p0;
                int i3 = 1;
                if (p3dVar != null) {
                    f3d f3dVar = p3dVar.C1;
                    LinkedHashMap linkedHashMap = p3dVar.f;
                    f3d f3dVar2 = p3dVar.B1;
                    boolean z7 = false;
                    if (!p3dVar.b && ((q1dVar = p3dVar.c.E) == null || !q1dVar.a || p3dVar.q0 || p3dVar.r0)) {
                        if (!p3dVar.b1 && !p3dVar.t0 && p3dVar.B()) {
                            if (p3dVar.i1) {
                                p3dVar.h0();
                            }
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked == 0) {
                                p3dVar.removeCallbacks(f3dVar2);
                                p3dVar.removeCallbacks(f3dVar);
                                p3dVar.h0 = null;
                                p3dVar.p0 = false;
                                p3dVar.j0 = false;
                                p3dVar.o0 = false;
                                p3dVar.n0 = false;
                                p3dVar.r0 = false;
                                p3dVar.q0 = false;
                                p3dVar.w0 = motionEvent.getPointerId(0);
                                float x = motionEvent.getX();
                                float y = motionEvent.getY();
                                float[] fArr = {x, y};
                                p3dVar.s.mapPoints(fArr);
                                o3d o3dVar3 = p3dVar.i0;
                                if (o3dVar3 == null || o3dVar3.H != 2) {
                                    i = 1;
                                } else {
                                    float Q = (p3dVar.Q(o3dVar3) * 0.5f) + bm.M(9.0f);
                                    double radians = Math.toRadians(o3dVar3.i.a);
                                    int i4 = -1;
                                    while (true) {
                                        i = i3;
                                        if (i4 <= i3) {
                                            float f4 = i4 * Q;
                                            double d = radians;
                                            float[] M = p3dVar.M((((float) Math.cos(d)) * f4) + o3dVar3.e.a + o3dVar3.n.a, (f4 * ((float) Math.sin(d))) + o3dVar3.f.a + o3dVar3.o.a);
                                            if (Utilities.t(x, y, M[0], M[i]) < bm.M(22.0f)) {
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
                                p3dVar.j0 = z4;
                                if (z4) {
                                    o3dVar2 = p3dVar.i0;
                                } else {
                                    float f5 = fArr[0];
                                    float f6 = fArr[i2];
                                    Iterator it2 = linkedHashMap.values().iterator();
                                    o3d o3dVar4 = null;
                                    while (it2.hasNext()) {
                                        o3d o3dVar5 = (o3d) it2.next();
                                        if (o3dVar5.H == 2 && Utilities.t(f5, f6, o3dVar5.e.a, o3dVar5.f.a) < p3dVar.Q(o3dVar5) * 0.44f) {
                                            if (o3dVar4 != null) {
                                                f3 = f6;
                                                it = it2;
                                                if (o3dVar5.I <= o3dVar4.I) {
                                                }
                                            } else {
                                                f3 = f6;
                                                it = it2;
                                            }
                                            o3dVar4 = o3dVar5;
                                        } else {
                                            f3 = f6;
                                            it = it2;
                                        }
                                        f6 = f3;
                                        it2 = it;
                                    }
                                    o3dVar2 = o3dVar4;
                                }
                                p3dVar.h0 = o3dVar2;
                                if (!p3dVar.j0 && o3dVar2 != p3dVar.i0) {
                                    p3dVar.i0 = null;
                                    p3dVar.h0();
                                }
                                o3d o3dVar6 = p3dVar.h0;
                                if (o3dVar6 != null) {
                                    z5 = i2;
                                } else {
                                    z5 = false;
                                }
                                p3dVar.v0 = z5;
                                if (o3dVar6 == null) {
                                    Iterator it3 = linkedHashMap.values().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            o3d o3dVar7 = (o3d) it3.next();
                                            RectF b0 = p3dVar.b0(o3dVar7);
                                            if (b0 != null && b0.contains(x, y)) {
                                                if (p3d.b(o3dVar7)) {
                                                    if (Math.abs(x - b0.centerX()) < b0.width() * 0.35f && Math.abs(y - b0.centerY()) < b0.height() * 0.35f) {
                                                        z6 = i2;
                                                    } else {
                                                        z6 = false;
                                                    }
                                                    p3dVar.s0 = z6;
                                                    p3dVar.h0 = o3dVar7;
                                                }
                                            }
                                        }
                                    }
                                }
                                o3d o3dVar8 = p3dVar.h0;
                                if (o3dVar8 != null && ((b = o3dVar8.H) == 0 || b == 2)) {
                                    p3dVar.y0 = x;
                                    p3dVar.z0 = y;
                                    SystemClock.uptimeMillis();
                                    o3d o3dVar9 = p3dVar.h0;
                                    p3dVar.L0 = o3dVar9.H;
                                    p3dVar.H0 = o3dVar9.e.b;
                                    p3dVar.I0 = o3dVar9.f.b;
                                    p3dVar.K0 = o3dVar9.i.b;
                                    p3dVar.J0 = o3dVar9.h.b;
                                    VelocityTracker velocityTracker = p3dVar.P0;
                                    if (velocityTracker != null) {
                                        velocityTracker.recycle();
                                    }
                                    VelocityTracker obtain = VelocityTracker.obtain();
                                    p3dVar.P0 = obtain;
                                    obtain.addMovement(motionEvent);
                                    if (p3dVar.j0) {
                                        p3dVar.C0 = Float.NaN;
                                        p3dVar.F0 = Float.NaN;
                                        p3dVar.D0 = 0.0f;
                                        o3d o3dVar10 = p3dVar.h0;
                                        p3dVar.E0 = o3dVar10.i.b;
                                        p3dVar.M0 = false;
                                        long j2 = p3dVar.O0 + 1;
                                        p3dVar.O0 = j2;
                                        o3dVar10.I = j2;
                                        p3dVar.N(o3dVar10, x, y);
                                    } else {
                                        if (p3dVar.v0) {
                                            j = 450;
                                        } else {
                                            j = 500;
                                        }
                                        p3dVar.postDelayed(f3dVar2, j);
                                    }
                                    if (p3dVar.v0) {
                                        boolean z8 = i2;
                                        p3dVar.q0 = z8;
                                        p3dVar.getParent().requestDisallowInterceptTouchEvent(z8);
                                        p3dVar.h0();
                                        z7 = z8;
                                    } else {
                                        p3dVar.r0 = i2;
                                        p3dVar.postDelayed(f3dVar, 170L);
                                    }
                                } else {
                                    p3dVar.h0 = null;
                                }
                                z7 = false;
                            } else {
                                if (p3dVar.q0 || p3dVar.r0) {
                                    VelocityTracker velocityTracker2 = p3dVar.P0;
                                    if (velocityTracker2 != null) {
                                        velocityTracker2.addMovement(motionEvent);
                                    }
                                    int findPointerIndex = motionEvent.findPointerIndex(p3dVar.w0);
                                    if (actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == p3dVar.w0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (findPointerIndex < 0) {
                                        if (p3dVar.r0) {
                                            p3dVar.a();
                                        } else {
                                            p3dVar.x(0.0f, 0.0f, true);
                                        }
                                    } else {
                                        float x2 = motionEvent.getX(findPointerIndex);
                                        float y2 = motionEvent.getY(findPointerIndex);
                                        if (p3dVar.r0) {
                                            if (actionMasked == 2 && Utilities.t(x2, y2, p3dVar.y0, p3dVar.z0) > ViewConfiguration.get(p3dVar.getContext()).getScaledTouchSlop()) {
                                                if (p3dVar.s0 && p3dVar.h0.H == 0) {
                                                    p3dVar.r0 = false;
                                                    p3dVar.q0 = true;
                                                    p3dVar.removeCallbacks(f3dVar);
                                                    ((mj6) p3dVar.d.b).R();
                                                    p3dVar.getParent().requestDisallowInterceptTouchEvent(true);
                                                    p3dVar.X(p3dVar.h0, x2, y2);
                                                    p3dVar.q(p3dVar.h0, x2, y2);
                                                    p3dVar.h0();
                                                } else {
                                                    z3 = false;
                                                    p3dVar.a();
                                                }
                                            } else {
                                                z3 = false;
                                                if (actionMasked == 1 || actionMasked == 3 || z) {
                                                    p3dVar.a();
                                                }
                                            }
                                            z7 = z3;
                                        } else {
                                            if (actionMasked == 2 && (o3dVar = p3dVar.h0) != null) {
                                                if (!p3dVar.o0 && !p3dVar.j0) {
                                                    if (Utilities.t(x2, y2, p3dVar.y0, p3dVar.z0) > ViewConfiguration.get(p3dVar.getContext()).getScaledTouchSlop()) {
                                                        p3dVar.removeCallbacks(f3dVar2);
                                                        if (!p3dVar.n0 && (p3dVar.v0 || p3dVar.h0.H == 0)) {
                                                            p3dVar.X(p3dVar.h0, x2, y2);
                                                        }
                                                        if (p3dVar.n0) {
                                                            p3dVar.q(p3dVar.h0, x2, y2);
                                                        }
                                                    }
                                                } else {
                                                    p3dVar.N(o3dVar, x2, y2);
                                                }
                                                p3dVar.h0();
                                            }
                                            if (actionMasked == 1 || actionMasked == 3 || z) {
                                                VelocityTracker velocityTracker3 = p3dVar.P0;
                                                if (velocityTracker3 != null) {
                                                    velocityTracker3.computeCurrentVelocity(1000);
                                                    f = p3dVar.P0.getXVelocity(p3dVar.w0);
                                                    f2 = p3dVar.P0.getYVelocity(p3dVar.w0);
                                                } else {
                                                    f = 0.0f;
                                                    f2 = 0.0f;
                                                }
                                                if (actionMasked == 3) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                p3dVar.x(f, f2, z2);
                                            }
                                        }
                                    }
                                    z7 = true;
                                }
                                z7 = false;
                            }
                        } else {
                            z7 = p3dVar.q0;
                        }
                    }
                    if (z7) {
                        return true;
                    }
                }
                g1d g1dVar2 = k1dVar.y0;
                if (g1dVar2 != null) {
                    g1dVar2.f(motionEvent);
                }
                boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                if (motionEvent.getActionMasked() == 1 && (g1dVar = k1dVar.y0) != null) {
                    toc tocVar = g1dVar.i;
                    za zaVar = g1dVar.c;
                    if (zaVar != null) {
                        zaVar.removeCallbacks(tocVar);
                        g1dVar.c.post(tocVar);
                    }
                }
                return dispatchTouchEvent;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final int getNestedScrollAxes() {
        switch (this.U) {
            case 1:
                return this.V.b();
            default:
                return super.getNestedScrollAxes();
        }
    }

    @Override
    public final void k(int i, View view) {
        byte b = this.U;
        p99 p99Var = this.V;
        switch (b) {
            case 0:
                p99Var.b = 0;
                return;
            default:
                if (i == 1) {
                    p99Var.c = 0;
                } else {
                    p99Var.b = 0;
                }
                g1d g1dVar = ((k1d) this.a0).y0;
                if (g1dVar != null) {
                    toc tocVar = g1dVar.i;
                    za zaVar = g1dVar.c;
                    if (zaVar != null) {
                        zaVar.removeCallbacks(tocVar);
                        g1dVar.c.post(tocVar);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        hj6 hj6Var;
        yjc s0;
        byte b = this.U;
        e eVar = this.a0;
        switch (b) {
            case 0:
                oj6 oj6Var = (oj6) eVar;
                try {
                    if (view == oj6Var.R && (hj6Var = oj6Var.R0) != null && hj6Var.isAttachedToWindow()) {
                        eg9 currentListView = oj6Var.R0.getCurrentListView();
                        int top = oj6Var.R0.getTop();
                        if (currentListView != null && top == 0) {
                            iArr[1] = i4;
                            currentListView.scrollBy(0, i4);
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    cg4.g(th, true);
                    bm.f3(new g86(this, (byte) 9));
                    return;
                }
            default:
                k1d k1dVar = (k1d) eVar;
                if (!this.W && i4 != 0 && (s0 = k1dVar.s0()) != null) {
                    if (view == k1dVar.a && k1dVar.w0()) {
                        iArr[1] = U(s0, i4) + iArr[1];
                        return;
                    } else if (view == s0 && i4 < 0) {
                        iArr[1] = U(k1dVar.a, i4) + iArr[1];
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
        switch (this.U) {
            case 0:
                return;
            default:
                l(view, i, i2, i3, i4, i5, new int[2]);
                return;
        }
    }

    @Override
    public final boolean n(View view, View view2, int i, int i2) {
        switch (this.U) {
            case 0:
                if (((oj6) this.a0).R0 == null || i != 2) {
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
        switch (this.U) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                oj6 oj6Var = (oj6) this.a0;
                if (z) {
                    oj6Var.o0(this.W);
                    this.W = false;
                    return;
                }
                oj6Var.O0(true);
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.U) {
            case 1:
                int size = (int) (View.MeasureSpec.getSize(i2) * 0.75f);
                k1d k1dVar = (k1d) this.a0;
                if (k1dVar.r != size) {
                    k1dVar.r = size;
                    y0d y0dVar = k1dVar.e;
                    if (y0dVar != null) {
                        y0dVar.requestLayout();
                    }
                    w0d w0dVar = k1dVar.f;
                    if (w0dVar != null) {
                        w0dVar.requestLayout();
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
        g1d g1dVar;
        switch (this.U) {
            case 1:
                k1d k1dVar = (k1d) this.a0;
                if (view == k1dVar.s0() && (g1dVar = k1dVar.y0) != null) {
                    return g1dVar.a((int) f, (int) f2);
                }
                return false;
            default:
                return super.onNestedPreFling(view, f, f2);
        }
    }

    @Override
    public final void onStopNestedScroll(View view) {
        switch (this.U) {
            case 0:
                return;
            default:
                super.onStopNestedScroll(view);
                return;
        }
    }

    @Override
    public final void q(View view, View view2, int i, int i2) {
        switch (this.U) {
            case 0:
                this.V.b = i;
                return;
            default:
                p99 p99Var = this.V;
                if (i2 == 1) {
                    p99Var.c = i;
                    return;
                } else {
                    p99Var.b = i;
                    return;
                }
        }
    }

    @Override
    public final void r(android.view.View r5, int r6, int r7, int[] r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj6.r(android.view.View, int, int, int[], int):void");
    }

    public mj6(k1d k1dVar, Context context) {
        super(context, null);
        this.a0 = k1dVar;
        this.V = new p99((byte) 3);
    }

    private final void T(View view) {
    }

    private final void S(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
