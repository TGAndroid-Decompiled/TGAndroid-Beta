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
public final class ucd extends j5b implements sy7 {
    public final gh9 a0;
    public boolean b0;
    public d76 c0;
    public boolean d0;
    public float e0;
    public float f0;
    public final ycd g0;

    public ucd(ycd ycdVar, Context context) {
        super(context, null);
        this.g0 = ycdVar;
        this.a0 = new gh9((byte) 3);
    }

    public final void R() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        tcd tcdVar = this.g0.B0;
        if (tcdVar != null) {
            tcdVar.f(obtain);
        }
        super.dispatchTouchEvent(obtain);
        obtain.recycle();
    }

    public final int S(ptc ptcVar, int i) {
        int[] iArr = {0};
        wbb wbbVar = new wbb(iArr, (byte) 17);
        this.b0 = true;
        ptcVar.l(wbbVar);
        try {
            ptcVar.scrollBy(0, i);
            ptcVar.w0(wbbVar);
            this.b0 = false;
            return iArr[0];
        } catch (Throwable th) {
            ptcVar.w0(wbbVar);
            this.b0 = false;
            throw th;
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        tcd tcdVar;
        edd eddVar;
        boolean z2;
        float f;
        float f2;
        boolean z3;
        cfd cfdVar;
        int i;
        boolean z4;
        int i2;
        cfd cfdVar2;
        cfd cfdVar3;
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
            ycd ycdVar = this.g0;
            if (ycdVar.s0 != null && !ycdVar.closeOpenMenuOverlay(false)) {
                dfd dfdVar = ycdVar.s0;
                LinkedHashMap linkedHashMap = dfdVar.f;
                sed sedVar = dfdVar.F1;
                sed sedVar2 = dfdVar.E1;
                if (!dfdVar.b && ((eddVar = dfdVar.c.H) == null || !eddVar.a || dfdVar.t0 || dfdVar.u0)) {
                    if (!dfdVar.e1 && !dfdVar.w0 && dfdVar.B()) {
                        if (dfdVar.l1) {
                            dfdVar.h0();
                        }
                        int actionMasked2 = motionEvent.getActionMasked();
                        if (actionMasked2 == 0) {
                            dfdVar.removeCallbacks(sedVar2);
                            dfdVar.removeCallbacks(sedVar);
                            dfdVar.k0 = null;
                            dfdVar.s0 = false;
                            dfdVar.m0 = false;
                            dfdVar.r0 = false;
                            dfdVar.q0 = false;
                            dfdVar.u0 = false;
                            dfdVar.t0 = false;
                            dfdVar.z0 = motionEvent.getPointerId(0);
                            float x = motionEvent.getX();
                            float y = motionEvent.getY();
                            float[] fArr = {x, y};
                            dfdVar.s.mapPoints(fArr);
                            cfd cfdVar4 = dfdVar.l0;
                            if (cfdVar4 == null || cfdVar4.H != 2) {
                                i = 1;
                            } else {
                                float Q = (dfdVar.Q(cfdVar4) * 0.5f) + cn.M(9.0f);
                                float f3 = x;
                                double radians = Math.toRadians(cfdVar4.i.a);
                                int i4 = -1;
                                while (true) {
                                    i = i3;
                                    if (i4 <= i3) {
                                        float f4 = i4 * Q;
                                        double d = radians;
                                        float f5 = Q;
                                        float[] M = dfdVar.M((((float) Math.cos(d)) * f4) + cfdVar4.e.a + cfdVar4.n.a, (f4 * ((float) Math.sin(d))) + cfdVar4.f.a + cfdVar4.o.a);
                                        x = f3;
                                        if (Utilities.t(x, y, M[0], M[i]) < cn.M(22.0f)) {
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
                            dfdVar.m0 = z4;
                            if (z4) {
                                cfdVar2 = dfdVar.l0;
                            } else {
                                float f6 = fArr[0];
                                float f7 = fArr[i2];
                                cfd cfdVar5 = null;
                                for (cfd cfdVar6 : linkedHashMap.values()) {
                                    if (cfdVar6.H == 2 && Utilities.t(f6, f7, cfdVar6.e.a, cfdVar6.f.a) < dfdVar.Q(cfdVar6) * 0.44f) {
                                        if (cfdVar5 != null) {
                                            cfdVar3 = cfdVar6;
                                            if (cfdVar6.I > cfdVar5.I) {
                                            }
                                        } else {
                                            cfdVar3 = cfdVar6;
                                        }
                                        cfdVar5 = cfdVar3;
                                    }
                                }
                                cfdVar2 = cfdVar5;
                            }
                            dfdVar.k0 = cfdVar2;
                            if (!dfdVar.m0 && cfdVar2 != dfdVar.l0) {
                                dfdVar.l0 = null;
                                dfdVar.h0();
                            }
                            cfd cfdVar7 = dfdVar.k0;
                            if (cfdVar7 != null) {
                                z5 = i2;
                            } else {
                                z5 = false;
                            }
                            dfdVar.y0 = z5;
                            if (cfdVar7 == null) {
                                Iterator it = linkedHashMap.values().iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    cfd cfdVar8 = (cfd) it.next();
                                    RectF b0 = dfdVar.b0(cfdVar8);
                                    if (b0 != null && b0.contains(x, y)) {
                                        if (dfd.b(cfdVar8)) {
                                            if (Math.abs(x - b0.centerX()) < b0.width() * 0.35f && Math.abs(y - b0.centerY()) < b0.height() * 0.35f) {
                                                z6 = i2;
                                            } else {
                                                z6 = false;
                                            }
                                            dfdVar.v0 = z6;
                                            dfdVar.k0 = cfdVar8;
                                        }
                                    }
                                }
                            }
                            cfd cfdVar9 = dfdVar.k0;
                            if (cfdVar9 != null && ((b = cfdVar9.H) == 0 || b == 2)) {
                                dfdVar.B0 = x;
                                dfdVar.C0 = y;
                                SystemClock.uptimeMillis();
                                cfd cfdVar10 = dfdVar.k0;
                                dfdVar.O0 = cfdVar10.H;
                                dfdVar.K0 = cfdVar10.e.b;
                                dfdVar.L0 = cfdVar10.f.b;
                                dfdVar.N0 = cfdVar10.i.b;
                                dfdVar.M0 = cfdVar10.h.b;
                                VelocityTracker velocityTracker = dfdVar.S0;
                                if (velocityTracker != null) {
                                    velocityTracker.recycle();
                                }
                                VelocityTracker obtain = VelocityTracker.obtain();
                                dfdVar.S0 = obtain;
                                obtain.addMovement(motionEvent);
                                if (dfdVar.m0) {
                                    dfdVar.F0 = Float.NaN;
                                    dfdVar.I0 = Float.NaN;
                                    dfdVar.G0 = 0.0f;
                                    cfd cfdVar11 = dfdVar.k0;
                                    dfdVar.H0 = cfdVar11.i.b;
                                    dfdVar.P0 = false;
                                    long j2 = dfdVar.R0 + 1;
                                    dfdVar.R0 = j2;
                                    cfdVar11.I = j2;
                                    dfdVar.N(cfdVar11, x, y);
                                } else {
                                    if (dfdVar.y0) {
                                        j = 450;
                                    } else {
                                        j = 500;
                                    }
                                    dfdVar.postDelayed(sedVar2, j);
                                }
                                if (dfdVar.y0) {
                                    boolean z8 = i2;
                                    dfdVar.t0 = z8;
                                    dfdVar.getParent().requestDisallowInterceptTouchEvent(z8);
                                    dfdVar.h0();
                                    z7 = z8;
                                } else {
                                    dfdVar.u0 = i2;
                                    dfdVar.postDelayed(sedVar, 170L);
                                }
                            } else {
                                dfdVar.k0 = null;
                            }
                            z7 = false;
                        } else {
                            if (dfdVar.t0 || dfdVar.u0) {
                                VelocityTracker velocityTracker2 = dfdVar.S0;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.addMovement(motionEvent);
                                }
                                int findPointerIndex = motionEvent.findPointerIndex(dfdVar.z0);
                                if (actionMasked2 == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == dfdVar.z0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (findPointerIndex < 0) {
                                    if (dfdVar.u0) {
                                        dfdVar.a();
                                    } else {
                                        dfdVar.x(0.0f, 0.0f, true);
                                    }
                                } else {
                                    float x2 = motionEvent.getX(findPointerIndex);
                                    float y2 = motionEvent.getY(findPointerIndex);
                                    if (dfdVar.u0) {
                                        if (actionMasked2 == 2 && Utilities.t(x2, y2, dfdVar.B0, dfdVar.C0) > ViewConfiguration.get(dfdVar.getContext()).getScaledTouchSlop()) {
                                            if (dfdVar.v0 && dfdVar.k0.H == 0) {
                                                dfdVar.u0 = false;
                                                dfdVar.t0 = true;
                                                dfdVar.removeCallbacks(sedVar);
                                                ((ucd) dfdVar.d.b).R();
                                                dfdVar.getParent().requestDisallowInterceptTouchEvent(true);
                                                dfdVar.X(dfdVar.k0, x2, y2);
                                                dfdVar.q(dfdVar.k0, x2, y2);
                                                dfdVar.h0();
                                            } else {
                                                dfdVar.a();
                                            }
                                        } else if (actionMasked2 == 1 || actionMasked2 == 3 || z2) {
                                            dfdVar.a();
                                        }
                                    } else {
                                        if (actionMasked2 == 2 && (cfdVar = dfdVar.k0) != null) {
                                            if (!dfdVar.r0 && !dfdVar.m0) {
                                                if (Utilities.t(x2, y2, dfdVar.B0, dfdVar.C0) > ViewConfiguration.get(dfdVar.getContext()).getScaledTouchSlop()) {
                                                    dfdVar.removeCallbacks(sedVar2);
                                                    if (!dfdVar.q0 && (dfdVar.y0 || dfdVar.k0.H == 0)) {
                                                        dfdVar.X(dfdVar.k0, x2, y2);
                                                    }
                                                    if (dfdVar.q0) {
                                                        dfdVar.q(dfdVar.k0, x2, y2);
                                                    }
                                                }
                                            } else {
                                                dfdVar.N(cfdVar, x2, y2);
                                            }
                                            dfdVar.h0();
                                        }
                                        if (actionMasked2 == 1 || actionMasked2 == 3 || z2) {
                                            VelocityTracker velocityTracker3 = dfdVar.S0;
                                            if (velocityTracker3 != null) {
                                                velocityTracker3.computeCurrentVelocity(1000);
                                                f2 = dfdVar.S0.getXVelocity(dfdVar.z0);
                                                f = dfdVar.S0.getYVelocity(dfdVar.z0);
                                            } else {
                                                f = 0.0f;
                                                f2 = 0.0f;
                                            }
                                            if (actionMasked2 == 3) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            dfdVar.x(f2, f, z3);
                                        }
                                    }
                                }
                                z7 = true;
                            }
                            z7 = false;
                        }
                    } else {
                        z7 = dfdVar.t0;
                    }
                }
                if (z7) {
                    return true;
                }
            }
            tcd tcdVar2 = ycdVar.B0;
            if (tcdVar2 != null) {
                tcdVar2.f(motionEvent);
            }
            boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
            if (motionEvent.getActionMasked() == 1 && (tcdVar = ycdVar.B0) != null) {
                z5d z5dVar = tcdVar.i;
                za zaVar = tcdVar.c;
                if (zaVar != null) {
                    zaVar.removeCallbacks(z5dVar);
                    tcdVar.c.post(z5dVar);
                }
            }
            return dispatchTouchEvent;
        }
        boolean z9 = this.d0;
        if (Math.hypot(motionEvent.getRawX() - this.e0, motionEvent.getRawY() - this.f0) > cn.e) {
            z = true;
        } else {
            z = false;
        }
        boolean z10 = z9 | z;
        this.d0 = z10;
        if (z10) {
            d76 d76Var = this.c0;
            d76Var.getClass();
            int actionMasked3 = motionEvent.getActionMasked();
            if (d76Var.G() && actionMasked3 != 3) {
                if (actionMasked3 == 2) {
                    d76Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                } else if (actionMasked3 == 1) {
                    d76Var.e0((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                    View view = d76Var.L0;
                    if (view != null) {
                        d76Var.L0 = null;
                        view.setPressed(false);
                        view.performClick();
                    }
                }
            } else {
                View view2 = d76Var.L0;
                if (view2 != null) {
                    view2.setPressed(false);
                    d76Var.L0 = null;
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
        gh9 gh9Var = this.a0;
        if (i == 1) {
            gh9Var.c = 0;
        } else {
            gh9Var.b = 0;
        }
        tcd tcdVar = this.g0.B0;
        if (tcdVar != null) {
            z5d z5dVar = tcdVar.i;
            za zaVar = tcdVar.c;
            if (zaVar != null) {
                zaVar.removeCallbacks(z5dVar);
                tcdVar.c.post(z5dVar);
            }
        }
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        ycd ycdVar;
        ptc z0;
        if (!this.b0 && i4 != 0 && (z0 = (ycdVar = this.g0).z0()) != null) {
            if (view == ycdVar.a && ycdVar.D0()) {
                iArr[1] = S(z0, i4) + iArr[1];
            } else if (view == z0 && i4 < 0) {
                iArr[1] = S(ycdVar.a, i4) + iArr[1];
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
        ycd ycdVar = this.g0;
        if (ycdVar.r != size) {
            ycdVar.r = size;
            lcd lcdVar = ycdVar.e;
            if (lcdVar != null) {
                lcdVar.requestLayout();
            }
            jcd jcdVar = ycdVar.f;
            if (jcdVar != null) {
                jcdVar.requestLayout();
            }
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onNestedPreFling(View view, float f, float f2) {
        tcd tcdVar;
        ycd ycdVar = this.g0;
        if (view == ycdVar.z0() && (tcdVar = ycdVar.B0) != null) {
            return tcdVar.a((int) f, (int) f2);
        }
        return false;
    }

    @Override
    public final void q(View view, View view2, int i, int i2) {
        gh9 gh9Var = this.a0;
        if (i2 == 1) {
            gh9Var.c = i;
        } else {
            gh9Var.b = i;
        }
    }

    @Override
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        ycd ycdVar;
        ptc z0;
        tcd tcdVar;
        if (!this.b0 && (z0 = (ycdVar = this.g0).z0()) != null) {
            if (i2 != 0 && i3 == 0 && ((view == ycdVar.a || view == z0) && (tcdVar = ycdVar.B0) != null && tcdVar.f)) {
                tcdVar.d = true;
            }
            if (view == ycdVar.a && i2 < 0 && ycdVar.D0()) {
                iArr[1] = S(z0, i2) + iArr[1];
            } else if (view == z0 && i2 > 0) {
                iArr[1] = S(ycdVar.a, i2) + iArr[1];
            }
        }
    }
}
