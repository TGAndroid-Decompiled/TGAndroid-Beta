package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
public final class rub extends p45 {
    public final tub a;

    public rub(tub tubVar) {
        this.a = tubVar;
    }

    @Override
    public final boolean a() {
        ztb ztbVar;
        uub uubVar = this.a.i0;
        if (uubVar.j0 == 0 && (ztbVar = uubVar.F0) != null && !uubVar.W1 && ztbVar.isInited() && !uubVar.T1 && !uubVar.S0.B0) {
            hba hbaVar = uubVar.H0;
            if ((hbaVar == null || (!hbaVar.y.i && !hbaVar.P)) && !uubVar.I() && uubVar.t2 == null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        uub uubVar = this.a.i0;
        ztb ztbVar = uubVar.F0;
        if (ztbVar != null && !uubVar.W1 && !uubVar.T1 && ztbVar.isInited() && uubVar.j0 == 0 && uubVar.S1 != -1) {
            uubVar.F0.switchCamera();
            uubVar.S0.d(180.0f);
            cq7.g1().edit().putBoolean("stories_camera", uubVar.F0.isFrontface()).apply();
            if (uubVar.q0()) {
                uubVar.s.c(null);
                return true;
            }
            uubVar.s.d();
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        ztb ztbVar = this.a.i0.F0;
        if (ztbVar != null) {
            ztbVar.R = null;
            ztbVar.O = -1L;
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        tub tubVar = this.a;
        tubVar.g0 = 0.0f;
        tubVar.h0 = 0.0f;
        return false;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        hba hbaVar;
        ztb ztbVar;
        lqd lqdVar;
        iub iubVar;
        boolean z;
        boolean z2;
        tub tubVar = this.a;
        uub uubVar = tubVar.i0;
        ValueAnimator valueAnimator = uubVar.I;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((hbaVar = uubVar.H0) != null && (hbaVar.y.i || hbaVar.P)) || uubVar.S0.B0 || (((ztbVar = uubVar.F0) != null && ztbVar.s) || tubVar.e0 || (((lqdVar = uubVar.Z0) != null && (lqdVar.J || lqdVar.K)) || uubVar.H())))) {
            return false;
        }
        boolean z3 = true;
        tubVar.c0 = true;
        if (uubVar.a0) {
            if (Math.abs(uubVar.r.a) >= cn.M(1.0f)) {
                if ((f2 > 0.0f && Math.abs(f2) > 2000.0f && Math.abs(f2) > Math.abs(f)) || uubVar.O > 0.4f) {
                    uubVar.p(true);
                } else {
                    uubVar.c();
                }
            } else if (uubVar.Q0 != null && !uubVar.P0 && uubVar.S1 != -1) {
                if (Math.abs(f2) > 200.0f && (!uubVar.Q0.d.canScrollVertically(-1) || !uubVar.O0)) {
                    if (!uubVar.U1 && f2 < 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    uubVar.d(z2);
                } else {
                    if (!uubVar.U1 && uubVar.Q0.getTranslationY() < uubVar.Q0.getPadding()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    uubVar.d(z);
                }
            }
            uubVar.P0 = false;
            uubVar.a0 = false;
            uubVar.b0 = false;
            if (z3 && (iubVar = uubVar.E0) != null) {
                iubVar.a();
            }
            return z3;
        }
        z3 = false;
        uubVar.P0 = false;
        uubVar.a0 = false;
        uubVar.b0 = false;
        if (z3) {
            iubVar.a();
        }
        return z3;
    }

    @Override
    public final boolean onScroll(android.view.MotionEvent r6, android.view.MotionEvent r7, float r8, float r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rub.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        ztb ztbVar = this.a.i0.F0;
        if (ztbVar != null) {
            ty3 ty3Var = ztbVar.R;
            if (ty3Var != null) {
                ty3Var.run();
                ztbVar.R = null;
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        uub uubVar = this.a.i0;
        uubVar.a0 = false;
        uubVar.b0 = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!uubVar.I() || motionEvent.getY() >= uubVar.Q0.h()) {
            return false;
        }
        uubVar.d(false);
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
