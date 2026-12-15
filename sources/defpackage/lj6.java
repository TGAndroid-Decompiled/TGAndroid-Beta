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
public final class lj6 extends mwa implements pr7 {
    public final byte U = 1;
    public final o99 V;
    public boolean W;
    public final e a0;

    public lj6(nj6 nj6Var, Context context) {
        super(context, null);
        this.a0 = nj6Var;
        this.W = true;
        this.V = new o99((byte) 3);
    }

    public final void R() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        e1d e1dVar = ((i1d) this.a0).y0;
        if (e1dVar != null) {
            e1dVar.f(obtain);
        }
        super.dispatchTouchEvent(obtain);
        obtain.recycle();
    }

    public final int U(wjc wjcVar, int i) {
        int[] iArr = {0};
        n8b n8bVar = new n8b(iArr, (byte) 14);
        this.W = true;
        wjcVar.k(n8bVar);
        try {
            wjcVar.scrollBy(0, i);
            wjcVar.v0(n8bVar);
            this.W = false;
            return iArr[0];
        } catch (Throwable th) {
            wjcVar.v0(n8bVar);
            this.W = false;
            throw th;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        e1d e1dVar;
        o1d o1dVar;
        boolean z;
        float f;
        float f2;
        boolean z2;
        m3d m3dVar;
        boolean z3;
        int i;
        boolean z4;
        int i2;
        m3d m3dVar2;
        float f3;
        Iterator it;
        boolean z5;
        byte b;
        long j;
        boolean z6;
        switch (this.U) {
            case 1:
                i1d i1dVar = (i1d) this.a0;
                n3d n3dVar = i1dVar.p0;
                int i3 = 1;
                if (n3dVar != null) {
                    d3d d3dVar = n3dVar.C1;
                    LinkedHashMap linkedHashMap = n3dVar.f;
                    d3d d3dVar2 = n3dVar.B1;
                    boolean z7 = false;
                    if (!n3dVar.b && ((o1dVar = n3dVar.c.E) == null || !o1dVar.a || n3dVar.q0 || n3dVar.r0)) {
                        if (!n3dVar.b1 && !n3dVar.t0 && n3dVar.B()) {
                            if (n3dVar.i1) {
                                n3dVar.h0();
                            }
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked == 0) {
                                n3dVar.removeCallbacks(d3dVar2);
                                n3dVar.removeCallbacks(d3dVar);
                                n3dVar.h0 = null;
                                n3dVar.p0 = false;
                                n3dVar.j0 = false;
                                n3dVar.o0 = false;
                                n3dVar.n0 = false;
                                n3dVar.r0 = false;
                                n3dVar.q0 = false;
                                n3dVar.w0 = motionEvent.getPointerId(0);
                                float x = motionEvent.getX();
                                float y = motionEvent.getY();
                                float[] fArr = {x, y};
                                n3dVar.s.mapPoints(fArr);
                                m3d m3dVar3 = n3dVar.i0;
                                if (m3dVar3 == null || m3dVar3.H != 2) {
                                    i = 1;
                                } else {
                                    float Q = (n3dVar.Q(m3dVar3) * 0.5f) + bm.M(9.0f);
                                    double radians = Math.toRadians(m3dVar3.i.a);
                                    int i4 = -1;
                                    while (true) {
                                        i = i3;
                                        if (i4 <= i3) {
                                            float f4 = i4 * Q;
                                            double d = radians;
                                            float[] M = n3dVar.M((((float) Math.cos(d)) * f4) + m3dVar3.e.a + m3dVar3.n.a, (f4 * ((float) Math.sin(d))) + m3dVar3.f.a + m3dVar3.o.a);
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
                                n3dVar.j0 = z4;
                                if (z4) {
                                    m3dVar2 = n3dVar.i0;
                                } else {
                                    float f5 = fArr[0];
                                    float f6 = fArr[i2];
                                    Iterator it2 = linkedHashMap.values().iterator();
                                    m3d m3dVar4 = null;
                                    while (it2.hasNext()) {
                                        m3d m3dVar5 = (m3d) it2.next();
                                        if (m3dVar5.H == 2 && Utilities.t(f5, f6, m3dVar5.e.a, m3dVar5.f.a) < n3dVar.Q(m3dVar5) * 0.44f) {
                                            if (m3dVar4 != null) {
                                                f3 = f6;
                                                it = it2;
                                                if (m3dVar5.I <= m3dVar4.I) {
                                                }
                                            } else {
                                                f3 = f6;
                                                it = it2;
                                            }
                                            m3dVar4 = m3dVar5;
                                        } else {
                                            f3 = f6;
                                            it = it2;
                                        }
                                        f6 = f3;
                                        it2 = it;
                                    }
                                    m3dVar2 = m3dVar4;
                                }
                                n3dVar.h0 = m3dVar2;
                                if (!n3dVar.j0 && m3dVar2 != n3dVar.i0) {
                                    n3dVar.i0 = null;
                                    n3dVar.h0();
                                }
                                m3d m3dVar6 = n3dVar.h0;
                                if (m3dVar6 != null) {
                                    z5 = i2;
                                } else {
                                    z5 = false;
                                }
                                n3dVar.v0 = z5;
                                if (m3dVar6 == null) {
                                    Iterator it3 = linkedHashMap.values().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            m3d m3dVar7 = (m3d) it3.next();
                                            RectF b0 = n3dVar.b0(m3dVar7);
                                            if (b0 != null && b0.contains(x, y)) {
                                                if (n3d.b(m3dVar7)) {
                                                    if (Math.abs(x - b0.centerX()) < b0.width() * 0.35f && Math.abs(y - b0.centerY()) < b0.height() * 0.35f) {
                                                        z6 = i2;
                                                    } else {
                                                        z6 = false;
                                                    }
                                                    n3dVar.s0 = z6;
                                                    n3dVar.h0 = m3dVar7;
                                                }
                                            }
                                        }
                                    }
                                }
                                m3d m3dVar8 = n3dVar.h0;
                                if (m3dVar8 != null && ((b = m3dVar8.H) == 0 || b == 2)) {
                                    n3dVar.y0 = x;
                                    n3dVar.z0 = y;
                                    SystemClock.uptimeMillis();
                                    m3d m3dVar9 = n3dVar.h0;
                                    n3dVar.L0 = m3dVar9.H;
                                    n3dVar.H0 = m3dVar9.e.b;
                                    n3dVar.I0 = m3dVar9.f.b;
                                    n3dVar.K0 = m3dVar9.i.b;
                                    n3dVar.J0 = m3dVar9.h.b;
                                    VelocityTracker velocityTracker = n3dVar.P0;
                                    if (velocityTracker != null) {
                                        velocityTracker.recycle();
                                    }
                                    VelocityTracker obtain = VelocityTracker.obtain();
                                    n3dVar.P0 = obtain;
                                    obtain.addMovement(motionEvent);
                                    if (n3dVar.j0) {
                                        n3dVar.C0 = Float.NaN;
                                        n3dVar.F0 = Float.NaN;
                                        n3dVar.D0 = 0.0f;
                                        m3d m3dVar10 = n3dVar.h0;
                                        n3dVar.E0 = m3dVar10.i.b;
                                        n3dVar.M0 = false;
                                        long j2 = n3dVar.O0 + 1;
                                        n3dVar.O0 = j2;
                                        m3dVar10.I = j2;
                                        n3dVar.N(m3dVar10, x, y);
                                    } else {
                                        if (n3dVar.v0) {
                                            j = 450;
                                        } else {
                                            j = 500;
                                        }
                                        n3dVar.postDelayed(d3dVar2, j);
                                    }
                                    if (n3dVar.v0) {
                                        boolean z8 = i2;
                                        n3dVar.q0 = z8;
                                        n3dVar.getParent().requestDisallowInterceptTouchEvent(z8);
                                        n3dVar.h0();
                                        z7 = z8;
                                    } else {
                                        n3dVar.r0 = i2;
                                        n3dVar.postDelayed(d3dVar, 170L);
                                    }
                                } else {
                                    n3dVar.h0 = null;
                                }
                                z7 = false;
                            } else {
                                if (n3dVar.q0 || n3dVar.r0) {
                                    VelocityTracker velocityTracker2 = n3dVar.P0;
                                    if (velocityTracker2 != null) {
                                        velocityTracker2.addMovement(motionEvent);
                                    }
                                    int findPointerIndex = motionEvent.findPointerIndex(n3dVar.w0);
                                    if (actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == n3dVar.w0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (findPointerIndex < 0) {
                                        if (n3dVar.r0) {
                                            n3dVar.a();
                                        } else {
                                            n3dVar.x(0.0f, 0.0f, true);
                                        }
                                    } else {
                                        float x2 = motionEvent.getX(findPointerIndex);
                                        float y2 = motionEvent.getY(findPointerIndex);
                                        if (n3dVar.r0) {
                                            if (actionMasked == 2 && Utilities.t(x2, y2, n3dVar.y0, n3dVar.z0) > ViewConfiguration.get(n3dVar.getContext()).getScaledTouchSlop()) {
                                                if (n3dVar.s0 && n3dVar.h0.H == 0) {
                                                    n3dVar.r0 = false;
                                                    n3dVar.q0 = true;
                                                    n3dVar.removeCallbacks(d3dVar);
                                                    ((lj6) n3dVar.d.b).R();
                                                    n3dVar.getParent().requestDisallowInterceptTouchEvent(true);
                                                    n3dVar.X(n3dVar.h0, x2, y2);
                                                    n3dVar.q(n3dVar.h0, x2, y2);
                                                    n3dVar.h0();
                                                } else {
                                                    z3 = false;
                                                    n3dVar.a();
                                                }
                                            } else {
                                                z3 = false;
                                                if (actionMasked == 1 || actionMasked == 3 || z) {
                                                    n3dVar.a();
                                                }
                                            }
                                            z7 = z3;
                                        } else {
                                            if (actionMasked == 2 && (m3dVar = n3dVar.h0) != null) {
                                                if (!n3dVar.o0 && !n3dVar.j0) {
                                                    if (Utilities.t(x2, y2, n3dVar.y0, n3dVar.z0) > ViewConfiguration.get(n3dVar.getContext()).getScaledTouchSlop()) {
                                                        n3dVar.removeCallbacks(d3dVar2);
                                                        if (!n3dVar.n0 && (n3dVar.v0 || n3dVar.h0.H == 0)) {
                                                            n3dVar.X(n3dVar.h0, x2, y2);
                                                        }
                                                        if (n3dVar.n0) {
                                                            n3dVar.q(n3dVar.h0, x2, y2);
                                                        }
                                                    }
                                                } else {
                                                    n3dVar.N(m3dVar, x2, y2);
                                                }
                                                n3dVar.h0();
                                            }
                                            if (actionMasked == 1 || actionMasked == 3 || z) {
                                                VelocityTracker velocityTracker3 = n3dVar.P0;
                                                if (velocityTracker3 != null) {
                                                    velocityTracker3.computeCurrentVelocity(1000);
                                                    f = n3dVar.P0.getXVelocity(n3dVar.w0);
                                                    f2 = n3dVar.P0.getYVelocity(n3dVar.w0);
                                                } else {
                                                    f = 0.0f;
                                                    f2 = 0.0f;
                                                }
                                                if (actionMasked == 3) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                n3dVar.x(f, f2, z2);
                                            }
                                        }
                                    }
                                    z7 = true;
                                }
                                z7 = false;
                            }
                        } else {
                            z7 = n3dVar.q0;
                        }
                    }
                    if (z7) {
                        return true;
                    }
                }
                e1d e1dVar2 = i1dVar.y0;
                if (e1dVar2 != null) {
                    e1dVar2.f(motionEvent);
                }
                boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                if (motionEvent.getActionMasked() == 1 && (e1dVar = i1dVar.y0) != null) {
                    roc rocVar = e1dVar.i;
                    za zaVar = e1dVar.c;
                    if (zaVar != null) {
                        zaVar.removeCallbacks(rocVar);
                        e1dVar.c.post(rocVar);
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
        o99 o99Var = this.V;
        switch (b) {
            case 0:
                o99Var.b = 0;
                return;
            default:
                if (i == 1) {
                    o99Var.c = 0;
                } else {
                    o99Var.b = 0;
                }
                e1d e1dVar = ((i1d) this.a0).y0;
                if (e1dVar != null) {
                    roc rocVar = e1dVar.i;
                    za zaVar = e1dVar.c;
                    if (zaVar != null) {
                        zaVar.removeCallbacks(rocVar);
                        e1dVar.c.post(rocVar);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        gj6 gj6Var;
        wjc s0;
        byte b = this.U;
        e eVar = this.a0;
        switch (b) {
            case 0:
                nj6 nj6Var = (nj6) eVar;
                try {
                    if (view == nj6Var.R && (gj6Var = nj6Var.R0) != null && gj6Var.isAttachedToWindow()) {
                        dg9 currentListView = nj6Var.R0.getCurrentListView();
                        int top = nj6Var.R0.getTop();
                        if (currentListView != null && top == 0) {
                            iArr[1] = i4;
                            currentListView.scrollBy(0, i4);
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    bg4.g(th, true);
                    bm.f3(new f86(this, (byte) 9));
                    return;
                }
            default:
                i1d i1dVar = (i1d) eVar;
                if (!this.W && i4 != 0 && (s0 = i1dVar.s0()) != null) {
                    if (view == i1dVar.a && i1dVar.w0()) {
                        iArr[1] = U(s0, i4) + iArr[1];
                        return;
                    } else if (view == s0 && i4 < 0) {
                        iArr[1] = U(i1dVar.a, i4) + iArr[1];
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
                if (((nj6) this.a0).R0 == null || i != 2) {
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
                nj6 nj6Var = (nj6) this.a0;
                if (z) {
                    nj6Var.o0(this.W);
                    this.W = false;
                    return;
                }
                nj6Var.O0(true);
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
                i1d i1dVar = (i1d) this.a0;
                if (i1dVar.r != size) {
                    i1dVar.r = size;
                    w0d w0dVar = i1dVar.e;
                    if (w0dVar != null) {
                        w0dVar.requestLayout();
                    }
                    u0d u0dVar = i1dVar.f;
                    if (u0dVar != null) {
                        u0dVar.requestLayout();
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
        e1d e1dVar;
        switch (this.U) {
            case 1:
                i1d i1dVar = (i1d) this.a0;
                if (view == i1dVar.s0() && (e1dVar = i1dVar.y0) != null) {
                    return e1dVar.a((int) f, (int) f2);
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
                o99 o99Var = this.V;
                if (i2 == 1) {
                    o99Var.c = i;
                    return;
                } else {
                    o99Var.b = i;
                    return;
                }
        }
    }

    @Override
    public final void r(android.view.View r5, int r6, int r7, int[] r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lj6.r(android.view.View, int, int, int[], int):void");
    }

    public lj6(i1d i1dVar, Context context) {
        super(context, null);
        this.a0 = i1dVar;
        this.V = new o99((byte) 3);
    }

    private final void T(View view) {
    }

    private final void S(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
