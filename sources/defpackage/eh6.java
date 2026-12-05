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
public final class eh6 extends bua implements pp7 {
    public final byte q0 = 0;
    public final e79 r0;
    public boolean s0;
    public final e t0;

    public eh6(gh6 gh6Var, Context context) {
        super(context, null);
        this.t0 = gh6Var;
        this.s0 = true;
        this.r0 = new e79((byte) 3);
    }

    public final void Z() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        lyc lycVar = ((pyc) this.t0).y0;
        if (lycVar != null) {
            lycVar.f(obtain);
        }
        super.dispatchTouchEvent(obtain);
        obtain.recycle();
    }

    public final int c0(fhc fhcVar, int i) {
        int[] iArr = {0};
        p6b p6bVar = new p6b(iArr, (byte) 13);
        this.s0 = true;
        fhcVar.j(p6bVar);
        try {
            fhcVar.scrollBy(0, i);
            fhcVar.u0(p6bVar);
            this.s0 = false;
            return iArr[0];
        } catch (Throwable th) {
            fhcVar.u0(p6bVar);
            this.s0 = false;
            throw th;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        lyc lycVar;
        wyc wycVar;
        boolean z;
        float f;
        float f2;
        boolean z2;
        s0d s0dVar;
        boolean z3;
        int i;
        boolean z4;
        int i2;
        s0d s0dVar2;
        float f3;
        Iterator it;
        boolean z5;
        byte b;
        long j;
        boolean z6;
        switch (this.q0) {
            case 1:
                pyc pycVar = (pyc) this.t0;
                t0d t0dVar = pycVar.p0;
                int i3 = 1;
                if (t0dVar != null) {
                    j0d j0dVar = t0dVar.C1;
                    LinkedHashMap linkedHashMap = t0dVar.f;
                    j0d j0dVar2 = t0dVar.B1;
                    boolean z7 = false;
                    if (!t0dVar.b && ((wycVar = t0dVar.c.E) == null || !wycVar.a || t0dVar.q0 || t0dVar.r0)) {
                        if (!t0dVar.b1 && !t0dVar.t0 && t0dVar.B()) {
                            if (t0dVar.i1) {
                                t0dVar.h0();
                            }
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked == 0) {
                                t0dVar.removeCallbacks(j0dVar2);
                                t0dVar.removeCallbacks(j0dVar);
                                t0dVar.h0 = null;
                                t0dVar.p0 = false;
                                t0dVar.j0 = false;
                                t0dVar.o0 = false;
                                t0dVar.n0 = false;
                                t0dVar.r0 = false;
                                t0dVar.q0 = false;
                                t0dVar.w0 = motionEvent.getPointerId(0);
                                float x = motionEvent.getX();
                                float y = motionEvent.getY();
                                float[] fArr = {x, y};
                                t0dVar.s.mapPoints(fArr);
                                s0d s0dVar3 = t0dVar.i0;
                                if (s0dVar3 == null || s0dVar3.H != 2) {
                                    i = 1;
                                } else {
                                    float Q = (t0dVar.Q(s0dVar3) * 0.5f) + pl.M(9.0f);
                                    double radians = Math.toRadians(s0dVar3.i.a);
                                    int i4 = -1;
                                    while (true) {
                                        i = i3;
                                        if (i4 <= i3) {
                                            float f4 = i4 * Q;
                                            double d = radians;
                                            float[] M = t0dVar.M((((float) Math.cos(d)) * f4) + s0dVar3.e.a + s0dVar3.n.a, (f4 * ((float) Math.sin(d))) + s0dVar3.f.a + s0dVar3.o.a);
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
                                t0dVar.j0 = z4;
                                if (z4) {
                                    s0dVar2 = t0dVar.i0;
                                } else {
                                    float f5 = fArr[0];
                                    float f6 = fArr[i2];
                                    Iterator it2 = linkedHashMap.values().iterator();
                                    s0d s0dVar4 = null;
                                    while (it2.hasNext()) {
                                        s0d s0dVar5 = (s0d) it2.next();
                                        if (s0dVar5.H == 2 && Utilities.t(f5, f6, s0dVar5.e.a, s0dVar5.f.a) < t0dVar.Q(s0dVar5) * 0.44f) {
                                            if (s0dVar4 != null) {
                                                f3 = f6;
                                                it = it2;
                                                if (s0dVar5.I <= s0dVar4.I) {
                                                }
                                            } else {
                                                f3 = f6;
                                                it = it2;
                                            }
                                            s0dVar4 = s0dVar5;
                                        } else {
                                            f3 = f6;
                                            it = it2;
                                        }
                                        f6 = f3;
                                        it2 = it;
                                    }
                                    s0dVar2 = s0dVar4;
                                }
                                t0dVar.h0 = s0dVar2;
                                if (!t0dVar.j0 && s0dVar2 != t0dVar.i0) {
                                    t0dVar.i0 = null;
                                    t0dVar.h0();
                                }
                                s0d s0dVar6 = t0dVar.h0;
                                if (s0dVar6 != null) {
                                    z5 = i2;
                                } else {
                                    z5 = false;
                                }
                                t0dVar.v0 = z5;
                                if (s0dVar6 == null) {
                                    Iterator it3 = linkedHashMap.values().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            s0d s0dVar7 = (s0d) it3.next();
                                            RectF b0 = t0dVar.b0(s0dVar7);
                                            if (b0 != null && b0.contains(x, y)) {
                                                if (t0d.b(s0dVar7)) {
                                                    if (Math.abs(x - b0.centerX()) < b0.width() * 0.35f && Math.abs(y - b0.centerY()) < b0.height() * 0.35f) {
                                                        z6 = i2;
                                                    } else {
                                                        z6 = false;
                                                    }
                                                    t0dVar.s0 = z6;
                                                    t0dVar.h0 = s0dVar7;
                                                }
                                            }
                                        }
                                    }
                                }
                                s0d s0dVar8 = t0dVar.h0;
                                if (s0dVar8 != null && ((b = s0dVar8.H) == 0 || b == 2)) {
                                    t0dVar.y0 = x;
                                    t0dVar.z0 = y;
                                    SystemClock.uptimeMillis();
                                    s0d s0dVar9 = t0dVar.h0;
                                    t0dVar.L0 = s0dVar9.H;
                                    t0dVar.H0 = s0dVar9.e.b;
                                    t0dVar.I0 = s0dVar9.f.b;
                                    t0dVar.K0 = s0dVar9.i.b;
                                    t0dVar.J0 = s0dVar9.h.b;
                                    VelocityTracker velocityTracker = t0dVar.P0;
                                    if (velocityTracker != null) {
                                        velocityTracker.recycle();
                                    }
                                    VelocityTracker obtain = VelocityTracker.obtain();
                                    t0dVar.P0 = obtain;
                                    obtain.addMovement(motionEvent);
                                    if (t0dVar.j0) {
                                        t0dVar.C0 = Float.NaN;
                                        t0dVar.F0 = Float.NaN;
                                        t0dVar.D0 = 0.0f;
                                        s0d s0dVar10 = t0dVar.h0;
                                        t0dVar.E0 = s0dVar10.i.b;
                                        t0dVar.M0 = false;
                                        long j2 = t0dVar.O0 + 1;
                                        t0dVar.O0 = j2;
                                        s0dVar10.I = j2;
                                        t0dVar.N(s0dVar10, x, y);
                                    } else {
                                        if (t0dVar.v0) {
                                            j = 450;
                                        } else {
                                            j = 500;
                                        }
                                        t0dVar.postDelayed(j0dVar2, j);
                                    }
                                    if (t0dVar.v0) {
                                        boolean z8 = i2;
                                        t0dVar.q0 = z8;
                                        t0dVar.getParent().requestDisallowInterceptTouchEvent(z8);
                                        t0dVar.h0();
                                        z7 = z8;
                                    } else {
                                        t0dVar.r0 = i2;
                                        t0dVar.postDelayed(j0dVar, 170L);
                                    }
                                } else {
                                    t0dVar.h0 = null;
                                }
                                z7 = false;
                            } else {
                                if (t0dVar.q0 || t0dVar.r0) {
                                    VelocityTracker velocityTracker2 = t0dVar.P0;
                                    if (velocityTracker2 != null) {
                                        velocityTracker2.addMovement(motionEvent);
                                    }
                                    int findPointerIndex = motionEvent.findPointerIndex(t0dVar.w0);
                                    if (actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == t0dVar.w0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (findPointerIndex < 0) {
                                        if (t0dVar.r0) {
                                            t0dVar.a();
                                        } else {
                                            t0dVar.x(0.0f, 0.0f, true);
                                        }
                                    } else {
                                        float x2 = motionEvent.getX(findPointerIndex);
                                        float y2 = motionEvent.getY(findPointerIndex);
                                        if (t0dVar.r0) {
                                            if (actionMasked == 2 && Utilities.t(x2, y2, t0dVar.y0, t0dVar.z0) > ViewConfiguration.get(t0dVar.getContext()).getScaledTouchSlop()) {
                                                if (t0dVar.s0 && t0dVar.h0.H == 0) {
                                                    t0dVar.r0 = false;
                                                    t0dVar.q0 = true;
                                                    t0dVar.removeCallbacks(j0dVar);
                                                    ((eh6) t0dVar.d.b).Z();
                                                    t0dVar.getParent().requestDisallowInterceptTouchEvent(true);
                                                    t0dVar.X(t0dVar.h0, x2, y2);
                                                    t0dVar.q(t0dVar.h0, x2, y2);
                                                    t0dVar.h0();
                                                } else {
                                                    z3 = false;
                                                    t0dVar.a();
                                                }
                                            } else {
                                                z3 = false;
                                                if (actionMasked == 1 || actionMasked == 3 || z) {
                                                    t0dVar.a();
                                                }
                                            }
                                            z7 = z3;
                                        } else {
                                            if (actionMasked == 2 && (s0dVar = t0dVar.h0) != null) {
                                                if (!t0dVar.o0 && !t0dVar.j0) {
                                                    if (Utilities.t(x2, y2, t0dVar.y0, t0dVar.z0) > ViewConfiguration.get(t0dVar.getContext()).getScaledTouchSlop()) {
                                                        t0dVar.removeCallbacks(j0dVar2);
                                                        if (!t0dVar.n0 && (t0dVar.v0 || t0dVar.h0.H == 0)) {
                                                            t0dVar.X(t0dVar.h0, x2, y2);
                                                        }
                                                        if (t0dVar.n0) {
                                                            t0dVar.q(t0dVar.h0, x2, y2);
                                                        }
                                                    }
                                                } else {
                                                    t0dVar.N(s0dVar, x2, y2);
                                                }
                                                t0dVar.h0();
                                            }
                                            if (actionMasked == 1 || actionMasked == 3 || z) {
                                                VelocityTracker velocityTracker3 = t0dVar.P0;
                                                if (velocityTracker3 != null) {
                                                    velocityTracker3.computeCurrentVelocity(1000);
                                                    f = t0dVar.P0.getXVelocity(t0dVar.w0);
                                                    f2 = t0dVar.P0.getYVelocity(t0dVar.w0);
                                                } else {
                                                    f = 0.0f;
                                                    f2 = 0.0f;
                                                }
                                                if (actionMasked == 3) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                t0dVar.x(f, f2, z2);
                                            }
                                        }
                                    }
                                    z7 = true;
                                }
                                z7 = false;
                            }
                        } else {
                            z7 = t0dVar.q0;
                        }
                    }
                    if (z7) {
                        return true;
                    }
                }
                lyc lycVar2 = pycVar.y0;
                if (lycVar2 != null) {
                    lycVar2.f(motionEvent);
                }
                boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                if (motionEvent.getActionMasked() == 1 && (lycVar = pycVar.y0) != null) {
                    nnc nncVar = lycVar.i;
                    wa waVar = lycVar.c;
                    if (waVar != null) {
                        waVar.removeCallbacks(nncVar);
                        lycVar.c.post(nncVar);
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
        e79 e79Var = this.r0;
        switch (b) {
            case 0:
                e79Var.b = 0;
                return;
            default:
                if (i == 1) {
                    e79Var.c = 0;
                } else {
                    e79Var.b = 0;
                }
                lyc lycVar = ((pyc) this.t0).y0;
                if (lycVar != null) {
                    nnc nncVar = lycVar.i;
                    wa waVar = lycVar.c;
                    if (waVar != null) {
                        waVar.removeCallbacks(nncVar);
                        lycVar.c.post(nncVar);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        zg6 zg6Var;
        fhc r0;
        byte b = this.q0;
        e eVar = this.t0;
        switch (b) {
            case 0:
                gh6 gh6Var = (gh6) eVar;
                try {
                    if (view == gh6Var.R && (zg6Var = gh6Var.R0) != null && zg6Var.isAttachedToWindow()) {
                        td9 currentListView = gh6Var.R0.getCurrentListView();
                        int top = gh6Var.R0.getTop();
                        if (currentListView != null && top == 0) {
                            iArr[1] = i4;
                            currentListView.scrollBy(0, i4);
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    ef4.g(th, true);
                    pl.e3(new ka6(this, (byte) 7));
                    return;
                }
            default:
                pyc pycVar = (pyc) eVar;
                if (!this.s0 && i4 != 0 && (r0 = pycVar.r0()) != null) {
                    if (view == pycVar.a && pycVar.v0()) {
                        iArr[1] = c0(r0, i4) + iArr[1];
                        return;
                    } else if (view == r0 && i4 < 0) {
                        iArr[1] = c0(pycVar.a, i4) + iArr[1];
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
                if (((gh6) this.t0).R0 == null || i != 2) {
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
                gh6 gh6Var = (gh6) this.t0;
                if (z) {
                    gh6Var.n0(this.s0);
                    this.s0 = false;
                    return;
                }
                gh6Var.N0(true);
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
                pyc pycVar = (pyc) this.t0;
                if (pycVar.r != size) {
                    pycVar.r = size;
                    dyc dycVar = pycVar.e;
                    if (dycVar != null) {
                        dycVar.requestLayout();
                    }
                    byc bycVar = pycVar.f;
                    if (bycVar != null) {
                        bycVar.requestLayout();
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
        lyc lycVar;
        switch (this.q0) {
            case 1:
                pyc pycVar = (pyc) this.t0;
                if (view == pycVar.r0() && (lycVar = pycVar.y0) != null) {
                    return lycVar.a((int) f, (int) f2);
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
                e79 e79Var = this.r0;
                if (i2 == 1) {
                    e79Var.c = i;
                    return;
                } else {
                    e79Var.b = i;
                    return;
                }
        }
    }

    @Override
    public final void r(android.view.View r5, int r6, int r7, int[] r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eh6.r(android.view.View, int, int, int[], int):void");
    }

    public eh6(pyc pycVar, Context context) {
        super(context, null);
        this.t0 = pycVar;
        this.r0 = new e79((byte) 3);
    }

    private final void b0(View view) {
    }

    private final void a0(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
