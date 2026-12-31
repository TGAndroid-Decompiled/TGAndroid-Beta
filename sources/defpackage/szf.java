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
public final class szf extends cqa implements wo7 {
    public final n59 a0;
    public boolean b0;
    public wx5 c0;
    public boolean d0;
    public float e0;
    public float f0;
    public final wzf g0;

    public szf(wzf wzfVar, Context context) {
        super(context, null);
        this.g0 = wzfVar;
        this.a0 = new n59((byte) 3);
    }

    public final void R() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        rzf rzfVar = this.g0.B0;
        if (rzfVar != null) {
            rzfVar.f(obtain);
        }
        super.dispatchTouchEvent(obtain);
        obtain.recycle();
    }

    public final int S(pgf pgfVar, int i) {
        int[] iArr = {0};
        pma pmaVar = new pma(iArr, (byte) 24);
        this.b0 = true;
        pgfVar.l(pmaVar);
        try {
            pgfVar.scrollBy(0, i);
            pgfVar.w0(pmaVar);
            this.b0 = false;
            return iArr[0];
        } catch (Throwable th) {
            pgfVar.w0(pmaVar);
            this.b0 = false;
            throw th;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        rzf rzfVar;
        c0g c0gVar;
        boolean z2;
        float f;
        float f2;
        boolean z3;
        x1g x1gVar;
        int i;
        boolean z4;
        int i2;
        x1g x1gVar2;
        x1g x1gVar3;
        boolean z5;
        byte b;
        long j;
        boolean z6;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.c0 = null;
            this.e0 = motionEvent.getRawX();
            this.f0 = motionEvent.getRawY();
        }
        boolean z7 = false;
        int i3 = 1;
        if (this.c0 == null) {
            wzf wzfVar = this.g0;
            if (wzfVar.s0 != null && !wzfVar.closeOpenMenuOverlay(false)) {
                y1g y1gVar = wzfVar.s0;
                LinkedHashMap linkedHashMap = y1gVar.f;
                q1g q1gVar = y1gVar.F1;
                q1g q1gVar2 = y1gVar.E1;
                if (!y1gVar.b && ((c0gVar = y1gVar.c.H) == null || !c0gVar.a || y1gVar.t0 || y1gVar.u0)) {
                    if (!y1gVar.e1 && !y1gVar.w0 && y1gVar.B()) {
                        if (y1gVar.l1) {
                            y1gVar.h0();
                        }
                        int actionMasked2 = motionEvent.getActionMasked();
                        if (actionMasked2 == 0) {
                            y1gVar.removeCallbacks(q1gVar2);
                            y1gVar.removeCallbacks(q1gVar);
                            y1gVar.k0 = null;
                            y1gVar.s0 = false;
                            y1gVar.m0 = false;
                            y1gVar.r0 = false;
                            y1gVar.q0 = false;
                            y1gVar.u0 = false;
                            y1gVar.t0 = false;
                            y1gVar.z0 = motionEvent.getPointerId(0);
                            float x = motionEvent.getX();
                            float y = motionEvent.getY();
                            float[] fArr = {x, y};
                            y1gVar.s.mapPoints(fArr);
                            x1g x1gVar4 = y1gVar.l0;
                            if (x1gVar4 == null || x1gVar4.H != 2) {
                                i = 1;
                            } else {
                                float Q = (y1gVar.Q(x1gVar4) * 0.5f) + pm.M(9.0f);
                                float f3 = x;
                                double radians = Math.toRadians(x1gVar4.i.a);
                                int i4 = -1;
                                while (true) {
                                    i = i3;
                                    if (i4 <= i3) {
                                        float f4 = i4 * Q;
                                        double d = radians;
                                        float f5 = Q;
                                        float[] M = y1gVar.M((((float) Math.cos(d)) * f4) + x1gVar4.e.a + x1gVar4.n.a, (f4 * ((float) Math.sin(d))) + x1gVar4.f.a + x1gVar4.o.a);
                                        x = f3;
                                        if (Utilities.u(x, y, M[0], M[i]) < pm.M(22.0f)) {
                                            z4 = i;
                                            i2 = i;
                                            break;
                                        }
                                        i4 += 2;
                                        f3 = x;
                                        Q = f5;
                                        i3 = i;
                                        radians = d;
                                    } else {
                                        x = f3;
                                        break;
                                    }
                                }
                            }
                            z4 = false;
                            i2 = i;
                            y1gVar.m0 = z4;
                            if (z4) {
                                x1gVar2 = y1gVar.l0;
                            } else {
                                float f6 = fArr[0];
                                float f7 = fArr[i2];
                                x1g x1gVar5 = null;
                                for (x1g x1gVar6 : linkedHashMap.values()) {
                                    if (x1gVar6.H == 2 && Utilities.u(f6, f7, x1gVar6.e.a, x1gVar6.f.a) < y1gVar.Q(x1gVar6) * 0.44f) {
                                        if (x1gVar5 != null) {
                                            x1gVar3 = x1gVar6;
                                            if (x1gVar6.I > x1gVar5.I) {
                                            }
                                        } else {
                                            x1gVar3 = x1gVar6;
                                        }
                                        x1gVar5 = x1gVar3;
                                    }
                                }
                                x1gVar2 = x1gVar5;
                            }
                            y1gVar.k0 = x1gVar2;
                            if (!y1gVar.m0 && x1gVar2 != y1gVar.l0) {
                                y1gVar.l0 = null;
                                y1gVar.h0();
                            }
                            x1g x1gVar7 = y1gVar.k0;
                            if (x1gVar7 != null) {
                                z5 = i2;
                            } else {
                                z5 = false;
                            }
                            y1gVar.y0 = z5;
                            if (x1gVar7 == null) {
                                Iterator it = linkedHashMap.values().iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    x1g x1gVar8 = (x1g) it.next();
                                    RectF b0 = y1gVar.b0(x1gVar8);
                                    if (b0 != null && b0.contains(x, y)) {
                                        if (y1g.b(x1gVar8)) {
                                            if (Math.abs(x - b0.centerX()) < b0.width() * 0.35f && Math.abs(y - b0.centerY()) < b0.height() * 0.35f) {
                                                z6 = i2;
                                            } else {
                                                z6 = false;
                                            }
                                            y1gVar.v0 = z6;
                                            y1gVar.k0 = x1gVar8;
                                        }
                                    }
                                }
                            }
                            x1g x1gVar9 = y1gVar.k0;
                            if (x1gVar9 != null && ((b = x1gVar9.H) == 0 || b == 2)) {
                                y1gVar.B0 = x;
                                y1gVar.C0 = y;
                                SystemClock.uptimeMillis();
                                x1g x1gVar10 = y1gVar.k0;
                                y1gVar.O0 = x1gVar10.H;
                                y1gVar.K0 = x1gVar10.e.b;
                                y1gVar.L0 = x1gVar10.f.b;
                                y1gVar.N0 = x1gVar10.i.b;
                                y1gVar.M0 = x1gVar10.h.b;
                                VelocityTracker velocityTracker = y1gVar.S0;
                                if (velocityTracker != null) {
                                    velocityTracker.recycle();
                                }
                                VelocityTracker obtain = VelocityTracker.obtain();
                                y1gVar.S0 = obtain;
                                obtain.addMovement(motionEvent);
                                if (y1gVar.m0) {
                                    y1gVar.F0 = Float.NaN;
                                    y1gVar.I0 = Float.NaN;
                                    y1gVar.G0 = 0.0f;
                                    x1g x1gVar11 = y1gVar.k0;
                                    y1gVar.H0 = x1gVar11.i.b;
                                    y1gVar.P0 = false;
                                    long j2 = y1gVar.R0 + 1;
                                    y1gVar.R0 = j2;
                                    x1gVar11.I = j2;
                                    y1gVar.N(x1gVar11, x, y);
                                } else {
                                    if (y1gVar.y0) {
                                        j = 450;
                                    } else {
                                        j = 500;
                                    }
                                    y1gVar.postDelayed(q1gVar2, j);
                                }
                                if (y1gVar.y0) {
                                    boolean z8 = i2;
                                    y1gVar.t0 = z8;
                                    y1gVar.getParent().requestDisallowInterceptTouchEvent(z8);
                                    y1gVar.h0();
                                    z7 = z8;
                                } else {
                                    y1gVar.u0 = i2;
                                    y1gVar.postDelayed(q1gVar, 170L);
                                }
                            } else {
                                y1gVar.k0 = null;
                            }
                            z7 = false;
                        } else {
                            if (y1gVar.t0 || y1gVar.u0) {
                                VelocityTracker velocityTracker2 = y1gVar.S0;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.addMovement(motionEvent);
                                }
                                int findPointerIndex = motionEvent.findPointerIndex(y1gVar.z0);
                                if (actionMasked2 == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == y1gVar.z0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (findPointerIndex < 0) {
                                    if (y1gVar.u0) {
                                        y1gVar.a();
                                    } else {
                                        y1gVar.x(0.0f, 0.0f, true);
                                    }
                                } else {
                                    float x2 = motionEvent.getX(findPointerIndex);
                                    float y2 = motionEvent.getY(findPointerIndex);
                                    if (y1gVar.u0) {
                                        if (actionMasked2 == 2 && Utilities.u(x2, y2, y1gVar.B0, y1gVar.C0) > ViewConfiguration.get(y1gVar.getContext()).getScaledTouchSlop()) {
                                            if (y1gVar.v0 && y1gVar.k0.H == 0) {
                                                y1gVar.u0 = false;
                                                y1gVar.t0 = true;
                                                y1gVar.removeCallbacks(q1gVar);
                                                ((szf) y1gVar.d.b).R();
                                                y1gVar.getParent().requestDisallowInterceptTouchEvent(true);
                                                y1gVar.X(y1gVar.k0, x2, y2);
                                                y1gVar.q(y1gVar.k0, x2, y2);
                                                y1gVar.h0();
                                            } else {
                                                y1gVar.a();
                                            }
                                        } else if (actionMasked2 == 1 || actionMasked2 == 3 || z2) {
                                            y1gVar.a();
                                        }
                                    } else {
                                        if (actionMasked2 == 2 && (x1gVar = y1gVar.k0) != null) {
                                            if (!y1gVar.r0 && !y1gVar.m0) {
                                                if (Utilities.u(x2, y2, y1gVar.B0, y1gVar.C0) > ViewConfiguration.get(y1gVar.getContext()).getScaledTouchSlop()) {
                                                    y1gVar.removeCallbacks(q1gVar2);
                                                    if (!y1gVar.q0 && (y1gVar.y0 || y1gVar.k0.H == 0)) {
                                                        y1gVar.X(y1gVar.k0, x2, y2);
                                                    }
                                                    if (y1gVar.q0) {
                                                        y1gVar.q(y1gVar.k0, x2, y2);
                                                    }
                                                }
                                            } else {
                                                y1gVar.N(x1gVar, x2, y2);
                                            }
                                            y1gVar.h0();
                                        }
                                        if (actionMasked2 == 1 || actionMasked2 == 3 || z2) {
                                            VelocityTracker velocityTracker3 = y1gVar.S0;
                                            if (velocityTracker3 != null) {
                                                velocityTracker3.computeCurrentVelocity(1000);
                                                f2 = y1gVar.S0.getXVelocity(y1gVar.z0);
                                                f = y1gVar.S0.getYVelocity(y1gVar.z0);
                                            } else {
                                                f = 0.0f;
                                                f2 = 0.0f;
                                            }
                                            if (actionMasked2 == 3) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            y1gVar.x(f2, f, z3);
                                        }
                                    }
                                }
                                z7 = true;
                            }
                            z7 = false;
                        }
                    } else {
                        z7 = y1gVar.t0;
                    }
                }
                if (z7) {
                    return true;
                }
            }
            rzf rzfVar2 = wzfVar.B0;
            if (rzfVar2 != null) {
                rzfVar2.f(motionEvent);
            }
            boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
            if (motionEvent.getActionMasked() == 1 && (rzfVar = wzfVar.B0) != null) {
                tof tofVar = rzfVar.i;
                za zaVar = rzfVar.c;
                if (zaVar != null) {
                    zaVar.removeCallbacks(tofVar);
                    rzfVar.c.post(tofVar);
                }
            }
            return dispatchTouchEvent;
        }
        boolean z9 = this.d0;
        if (Math.hypot(motionEvent.getRawX() - this.e0, motionEvent.getRawY() - this.f0) > pm.e) {
            z = true;
        } else {
            z = false;
        }
        boolean z10 = z9 | z;
        this.d0 = z10;
        if (z10) {
            wx5 wx5Var = this.c0;
            wx5Var.getClass();
            int actionMasked3 = motionEvent.getActionMasked();
            if (wx5Var.G() && actionMasked3 != 3) {
                if (actionMasked3 == 2) {
                    wx5Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                } else if (actionMasked3 == 1) {
                    wx5Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                    View view = wx5Var.L0;
                    if (view != null) {
                        wx5Var.L0 = null;
                        view.setPressed(false);
                        view.performClick();
                    }
                }
            } else {
                View view2 = wx5Var.L0;
                if (view2 != null) {
                    view2.setPressed(false);
                    wx5Var.L0 = null;
                }
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.c0 = null;
        return true;
    }

    @Override
    public final int getNestedScrollAxes() {
        return this.a0.b();
    }

    @Override
    public final void k(int i, View view) {
        n59 n59Var = this.a0;
        if (i == 1) {
            n59Var.c = 0;
        } else {
            n59Var.b = 0;
        }
        rzf rzfVar = this.g0.B0;
        if (rzfVar != null) {
            tof tofVar = rzfVar.i;
            za zaVar = rzfVar.c;
            if (zaVar != null) {
                zaVar.removeCallbacks(tofVar);
                rzfVar.c.post(tofVar);
            }
        }
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        wzf wzfVar;
        pgf y0;
        if (!this.b0 && i4 != 0 && (y0 = (wzfVar = this.g0).y0()) != null) {
            if (view == wzfVar.a && wzfVar.C0()) {
                iArr[1] = S(y0, i4) + iArr[1];
            } else if (view == y0 && i4 < 0) {
                iArr[1] = S(wzfVar.a, i4) + iArr[1];
            }
        }
    }

    @Override
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
        l(view, i, i2, i3, i4, i5, new int[2]);
    }

    @Override
    public final boolean n(View view, View view2, int i, int i2) {
        if ((i & 2) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = (int) (View.MeasureSpec.getSize(i2) * 0.75f);
        wzf wzfVar = this.g0;
        if (wzfVar.r != size) {
            wzfVar.r = size;
            jzf jzfVar = wzfVar.e;
            if (jzfVar != null) {
                jzfVar.requestLayout();
            }
            hzf hzfVar = wzfVar.f;
            if (hzfVar != null) {
                hzfVar.requestLayout();
            }
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onNestedPreFling(View view, float f, float f2) {
        rzf rzfVar;
        wzf wzfVar = this.g0;
        if (view == wzfVar.y0() && (rzfVar = wzfVar.B0) != null) {
            return rzfVar.a((int) f, (int) f2);
        }
        return false;
    }

    @Override
    public final void q(View view, View view2, int i, int i2) {
        n59 n59Var = this.a0;
        if (i2 == 1) {
            n59Var.c = i;
        } else {
            n59Var.b = i;
        }
    }

    @Override
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        wzf wzfVar;
        pgf y0;
        rzf rzfVar;
        if (!this.b0 && (y0 = (wzfVar = this.g0).y0()) != null) {
            if (i2 != 0 && i3 == 0 && ((view == wzfVar.a || view == y0) && (rzfVar = wzfVar.B0) != null && rzfVar.f)) {
                rzfVar.d = true;
            }
            if (view == wzfVar.a && i2 < 0 && wzfVar.C0()) {
                iArr[1] = S(y0, i2) + iArr[1];
            } else if (view == y0 && i2 > 0) {
                iArr[1] = S(wzfVar.a, i2) + iArr[1];
            }
        }
    }
}
