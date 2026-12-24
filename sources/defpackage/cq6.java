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
public final class cq6 extends i6b implements gz7 {
    public final byte a0 = 0;
    public final gi9 b0;
    public boolean c0;
    public final e d0;

    public cq6(eq6 eq6Var, Context context) {
        super(context, null);
        this.d0 = eq6Var;
        this.c0 = true;
        this.b0 = new gi9((byte) 3);
    }

    public final void R() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        eed eedVar = ((ied) this.d0).B0;
        if (eedVar != null) {
            eedVar.f(obtain);
        }
        super.dispatchTouchEvent(obtain);
        obtain.recycle();
    }

    public final int U(yuc yucVar, int i) {
        int[] iArr = {0};
        ucb ucbVar = new ucb(iArr, (byte) 17);
        this.c0 = true;
        yucVar.l(ucbVar);
        try {
            yucVar.scrollBy(0, i);
            yucVar.w0(ucbVar);
            this.c0 = false;
            return iArr[0];
        } catch (Throwable th) {
            yucVar.w0(ucbVar);
            this.c0 = false;
            throw th;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        eed eedVar;
        oed oedVar;
        boolean z;
        float f;
        float f2;
        boolean z2;
        lgd lgdVar;
        boolean z3;
        int i;
        boolean z4;
        int i2;
        lgd lgdVar2;
        float f3;
        Iterator it;
        boolean z5;
        byte b;
        long j;
        boolean z6;
        switch (this.a0) {
            case 1:
                ied iedVar = (ied) this.d0;
                mgd mgdVar = iedVar.s0;
                int i3 = 1;
                if (mgdVar != null) {
                    cgd cgdVar = mgdVar.F1;
                    LinkedHashMap linkedHashMap = mgdVar.f;
                    cgd cgdVar2 = mgdVar.E1;
                    boolean z7 = false;
                    if (!mgdVar.b && ((oedVar = mgdVar.c.H) == null || !oedVar.a || mgdVar.t0 || mgdVar.u0)) {
                        if (!mgdVar.e1 && !mgdVar.w0 && mgdVar.B()) {
                            if (mgdVar.l1) {
                                mgdVar.h0();
                            }
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked == 0) {
                                mgdVar.removeCallbacks(cgdVar2);
                                mgdVar.removeCallbacks(cgdVar);
                                mgdVar.k0 = null;
                                mgdVar.s0 = false;
                                mgdVar.m0 = false;
                                mgdVar.r0 = false;
                                mgdVar.q0 = false;
                                mgdVar.u0 = false;
                                mgdVar.t0 = false;
                                mgdVar.z0 = motionEvent.getPointerId(0);
                                float x = motionEvent.getX();
                                float y = motionEvent.getY();
                                float[] fArr = {x, y};
                                mgdVar.s.mapPoints(fArr);
                                lgd lgdVar3 = mgdVar.l0;
                                if (lgdVar3 == null || lgdVar3.H != 2) {
                                    i = 1;
                                } else {
                                    float Q = (mgdVar.Q(lgdVar3) * 0.5f) + cn.M(9.0f);
                                    double radians = Math.toRadians(lgdVar3.i.a);
                                    int i4 = -1;
                                    while (true) {
                                        i = i3;
                                        if (i4 <= i3) {
                                            float f4 = i4 * Q;
                                            double d = radians;
                                            float[] M = mgdVar.M((((float) Math.cos(d)) * f4) + lgdVar3.e.a + lgdVar3.n.a, (f4 * ((float) Math.sin(d))) + lgdVar3.f.a + lgdVar3.o.a);
                                            if (Utilities.t(x, y, M[0], M[i]) < cn.M(22.0f)) {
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
                                mgdVar.m0 = z4;
                                if (z4) {
                                    lgdVar2 = mgdVar.l0;
                                } else {
                                    float f5 = fArr[0];
                                    float f6 = fArr[i2];
                                    Iterator it2 = linkedHashMap.values().iterator();
                                    lgd lgdVar4 = null;
                                    while (it2.hasNext()) {
                                        lgd lgdVar5 = (lgd) it2.next();
                                        if (lgdVar5.H == 2 && Utilities.t(f5, f6, lgdVar5.e.a, lgdVar5.f.a) < mgdVar.Q(lgdVar5) * 0.44f) {
                                            if (lgdVar4 != null) {
                                                f3 = f6;
                                                it = it2;
                                                if (lgdVar5.I <= lgdVar4.I) {
                                                }
                                            } else {
                                                f3 = f6;
                                                it = it2;
                                            }
                                            lgdVar4 = lgdVar5;
                                        } else {
                                            f3 = f6;
                                            it = it2;
                                        }
                                        f6 = f3;
                                        it2 = it;
                                    }
                                    lgdVar2 = lgdVar4;
                                }
                                mgdVar.k0 = lgdVar2;
                                if (!mgdVar.m0 && lgdVar2 != mgdVar.l0) {
                                    mgdVar.l0 = null;
                                    mgdVar.h0();
                                }
                                lgd lgdVar6 = mgdVar.k0;
                                if (lgdVar6 != null) {
                                    z5 = i2;
                                } else {
                                    z5 = false;
                                }
                                mgdVar.y0 = z5;
                                if (lgdVar6 == null) {
                                    Iterator it3 = linkedHashMap.values().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            lgd lgdVar7 = (lgd) it3.next();
                                            RectF b0 = mgdVar.b0(lgdVar7);
                                            if (b0 != null && b0.contains(x, y)) {
                                                if (mgd.b(lgdVar7)) {
                                                    if (Math.abs(x - b0.centerX()) < b0.width() * 0.35f && Math.abs(y - b0.centerY()) < b0.height() * 0.35f) {
                                                        z6 = i2;
                                                    } else {
                                                        z6 = false;
                                                    }
                                                    mgdVar.v0 = z6;
                                                    mgdVar.k0 = lgdVar7;
                                                }
                                            }
                                        }
                                    }
                                }
                                lgd lgdVar8 = mgdVar.k0;
                                if (lgdVar8 != null && ((b = lgdVar8.H) == 0 || b == 2)) {
                                    mgdVar.B0 = x;
                                    mgdVar.C0 = y;
                                    SystemClock.uptimeMillis();
                                    lgd lgdVar9 = mgdVar.k0;
                                    mgdVar.O0 = lgdVar9.H;
                                    mgdVar.K0 = lgdVar9.e.b;
                                    mgdVar.L0 = lgdVar9.f.b;
                                    mgdVar.N0 = lgdVar9.i.b;
                                    mgdVar.M0 = lgdVar9.h.b;
                                    VelocityTracker velocityTracker = mgdVar.S0;
                                    if (velocityTracker != null) {
                                        velocityTracker.recycle();
                                    }
                                    VelocityTracker obtain = VelocityTracker.obtain();
                                    mgdVar.S0 = obtain;
                                    obtain.addMovement(motionEvent);
                                    if (mgdVar.m0) {
                                        mgdVar.F0 = Float.NaN;
                                        mgdVar.I0 = Float.NaN;
                                        mgdVar.G0 = 0.0f;
                                        lgd lgdVar10 = mgdVar.k0;
                                        mgdVar.H0 = lgdVar10.i.b;
                                        mgdVar.P0 = false;
                                        long j2 = mgdVar.R0 + 1;
                                        mgdVar.R0 = j2;
                                        lgdVar10.I = j2;
                                        mgdVar.N(lgdVar10, x, y);
                                    } else {
                                        if (mgdVar.y0) {
                                            j = 450;
                                        } else {
                                            j = 500;
                                        }
                                        mgdVar.postDelayed(cgdVar2, j);
                                    }
                                    if (mgdVar.y0) {
                                        boolean z8 = i2;
                                        mgdVar.t0 = z8;
                                        mgdVar.getParent().requestDisallowInterceptTouchEvent(z8);
                                        mgdVar.h0();
                                        z7 = z8;
                                    } else {
                                        mgdVar.u0 = i2;
                                        mgdVar.postDelayed(cgdVar, 170L);
                                    }
                                } else {
                                    mgdVar.k0 = null;
                                }
                                z7 = false;
                            } else {
                                if (mgdVar.t0 || mgdVar.u0) {
                                    VelocityTracker velocityTracker2 = mgdVar.S0;
                                    if (velocityTracker2 != null) {
                                        velocityTracker2.addMovement(motionEvent);
                                    }
                                    int findPointerIndex = motionEvent.findPointerIndex(mgdVar.z0);
                                    if (actionMasked == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == mgdVar.z0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (findPointerIndex < 0) {
                                        if (mgdVar.u0) {
                                            mgdVar.a();
                                        } else {
                                            mgdVar.x(0.0f, 0.0f, true);
                                        }
                                    } else {
                                        float x2 = motionEvent.getX(findPointerIndex);
                                        float y2 = motionEvent.getY(findPointerIndex);
                                        if (mgdVar.u0) {
                                            if (actionMasked == 2 && Utilities.t(x2, y2, mgdVar.B0, mgdVar.C0) > ViewConfiguration.get(mgdVar.getContext()).getScaledTouchSlop()) {
                                                if (mgdVar.v0 && mgdVar.k0.H == 0) {
                                                    mgdVar.u0 = false;
                                                    mgdVar.t0 = true;
                                                    mgdVar.removeCallbacks(cgdVar);
                                                    ((cq6) mgdVar.d.b).R();
                                                    mgdVar.getParent().requestDisallowInterceptTouchEvent(true);
                                                    mgdVar.X(mgdVar.k0, x2, y2);
                                                    mgdVar.q(mgdVar.k0, x2, y2);
                                                    mgdVar.h0();
                                                } else {
                                                    z3 = false;
                                                    mgdVar.a();
                                                }
                                            } else {
                                                z3 = false;
                                                if (actionMasked == 1 || actionMasked == 3 || z) {
                                                    mgdVar.a();
                                                }
                                            }
                                            z7 = z3;
                                        } else {
                                            if (actionMasked == 2 && (lgdVar = mgdVar.k0) != null) {
                                                if (!mgdVar.r0 && !mgdVar.m0) {
                                                    if (Utilities.t(x2, y2, mgdVar.B0, mgdVar.C0) > ViewConfiguration.get(mgdVar.getContext()).getScaledTouchSlop()) {
                                                        mgdVar.removeCallbacks(cgdVar2);
                                                        if (!mgdVar.q0 && (mgdVar.y0 || mgdVar.k0.H == 0)) {
                                                            mgdVar.X(mgdVar.k0, x2, y2);
                                                        }
                                                        if (mgdVar.q0) {
                                                            mgdVar.q(mgdVar.k0, x2, y2);
                                                        }
                                                    }
                                                } else {
                                                    mgdVar.N(lgdVar, x2, y2);
                                                }
                                                mgdVar.h0();
                                            }
                                            if (actionMasked == 1 || actionMasked == 3 || z) {
                                                VelocityTracker velocityTracker3 = mgdVar.S0;
                                                if (velocityTracker3 != null) {
                                                    velocityTracker3.computeCurrentVelocity(1000);
                                                    f = mgdVar.S0.getXVelocity(mgdVar.z0);
                                                    f2 = mgdVar.S0.getYVelocity(mgdVar.z0);
                                                } else {
                                                    f = 0.0f;
                                                    f2 = 0.0f;
                                                }
                                                if (actionMasked == 3) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                mgdVar.x(f, f2, z2);
                                            }
                                        }
                                    }
                                    z7 = true;
                                }
                                z7 = false;
                            }
                        } else {
                            z7 = mgdVar.t0;
                        }
                    }
                    if (z7) {
                        return true;
                    }
                }
                eed eedVar2 = iedVar.B0;
                if (eedVar2 != null) {
                    eedVar2.f(motionEvent);
                }
                boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                if (motionEvent.getActionMasked() == 1 && (eedVar = iedVar.B0) != null) {
                    g8d g8dVar = eedVar.i;
                    za zaVar = eedVar.c;
                    if (zaVar != null) {
                        zaVar.removeCallbacks(g8dVar);
                        eedVar.c.post(g8dVar);
                    }
                }
                return dispatchTouchEvent;
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final int getNestedScrollAxes() {
        switch (this.a0) {
            case 1:
                return this.b0.b();
            default:
                return super.getNestedScrollAxes();
        }
    }

    @Override
    public final void k(int i, View view) {
        byte b = this.a0;
        gi9 gi9Var = this.b0;
        switch (b) {
            case 0:
                gi9Var.b = 0;
                return;
            default:
                if (i == 1) {
                    gi9Var.c = 0;
                } else {
                    gi9Var.b = 0;
                }
                eed eedVar = ((ied) this.d0).B0;
                if (eedVar != null) {
                    g8d g8dVar = eedVar.i;
                    za zaVar = eedVar.c;
                    if (zaVar != null) {
                        zaVar.removeCallbacks(g8dVar);
                        eedVar.c.post(g8dVar);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        xp6 xp6Var;
        yuc z0;
        byte b = this.a0;
        e eVar = this.d0;
        switch (b) {
            case 0:
                eq6 eq6Var = (eq6) eVar;
                try {
                    if (view == eq6Var.U && (xp6Var = eq6Var.U0) != null && xp6Var.isAttachedToWindow()) {
                        uo9 currentListView = eq6Var.U0.getCurrentListView();
                        int top = eq6Var.U0.getTop();
                        if (currentListView != null && top == 0) {
                            iArr[1] = i4;
                            currentListView.scrollBy(0, i4);
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    tk4.g(th, true);
                    cn.g3(new u46(this, (byte) 15));
                    return;
                }
            default:
                ied iedVar = (ied) eVar;
                if (!this.c0 && i4 != 0 && (z0 = iedVar.z0()) != null) {
                    if (view == iedVar.a && iedVar.D0()) {
                        iArr[1] = U(z0, i4) + iArr[1];
                        return;
                    } else if (view == z0 && i4 < 0) {
                        iArr[1] = U(iedVar.a, i4) + iArr[1];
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
        switch (this.a0) {
            case 0:
                return;
            default:
                l(view, i, i2, i3, i4, i5, new int[2]);
                return;
        }
    }

    @Override
    public final boolean n(View view, View view2, int i, int i2) {
        switch (this.a0) {
            case 0:
                if (((eq6) this.d0).U0 == null || i != 2) {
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
        switch (this.a0) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                eq6 eq6Var = (eq6) this.d0;
                if (z) {
                    eq6Var.u0(this.c0);
                    this.c0 = false;
                    return;
                }
                eq6Var.V0(true);
                return;
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a0) {
            case 1:
                int size = (int) (View.MeasureSpec.getSize(i2) * 0.75f);
                ied iedVar = (ied) this.d0;
                if (iedVar.r != size) {
                    iedVar.r = size;
                    wdd wddVar = iedVar.e;
                    if (wddVar != null) {
                        wddVar.requestLayout();
                    }
                    udd uddVar = iedVar.f;
                    if (uddVar != null) {
                        uddVar.requestLayout();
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
        eed eedVar;
        switch (this.a0) {
            case 1:
                ied iedVar = (ied) this.d0;
                if (view == iedVar.z0() && (eedVar = iedVar.B0) != null) {
                    return eedVar.a((int) f, (int) f2);
                }
                return false;
            default:
                return super.onNestedPreFling(view, f, f2);
        }
    }

    @Override
    public final void onStopNestedScroll(View view) {
        switch (this.a0) {
            case 0:
                return;
            default:
                super.onStopNestedScroll(view);
                return;
        }
    }

    @Override
    public final void q(View view, View view2, int i, int i2) {
        switch (this.a0) {
            case 0:
                this.b0.b = i;
                return;
            default:
                gi9 gi9Var = this.b0;
                if (i2 == 1) {
                    gi9Var.c = i;
                    return;
                } else {
                    gi9Var.b = i;
                    return;
                }
        }
    }

    @Override
    public final void r(android.view.View r5, int r6, int r7, int[] r8, int r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq6.r(android.view.View, int, int, int[], int):void");
    }

    public cq6(ied iedVar, Context context) {
        super(context, null);
        this.d0 = iedVar;
        this.b0 = new gi9((byte) 3);
    }

    private final void T(View view) {
    }

    private final void S(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
