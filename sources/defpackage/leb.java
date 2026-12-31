package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
public final class leb extends wx4 {
    public final meb a;

    public leb(meb mebVar) {
        this.a = mebVar;
    }

    @Override
    public final boolean a() {
        tdb tdbVar;
        neb nebVar = this.a.i0;
        if (nebVar.j0 == 0 && (tdbVar = nebVar.F0) != null && !nebVar.W1 && tdbVar.isInited() && !nebVar.T1 && !nebVar.S0.B0) {
            ey9 ey9Var = nebVar.H0;
            if ((ey9Var == null || (!ey9Var.y.i && !ey9Var.P)) && !nebVar.I() && nebVar.t2 == null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        neb nebVar = this.a.i0;
        tdb tdbVar = nebVar.F0;
        if (tdbVar != null && !nebVar.W1 && !nebVar.T1 && tdbVar.isInited() && nebVar.j0 == 0 && nebVar.S1 != -1) {
            nebVar.F0.switchCamera();
            nebVar.S0.d(180.0f);
            gg7.g1().edit().putBoolean("stories_camera", nebVar.F0.isFrontface()).apply();
            if (nebVar.q0()) {
                nebVar.s.c(null);
                return true;
            }
            nebVar.s.d();
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        tdb tdbVar = this.a.i0.F0;
        if (tdbVar != null) {
            tdbVar.R = null;
            tdbVar.O = -1L;
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        meb mebVar = this.a;
        mebVar.g0 = 0.0f;
        mebVar.h0 = 0.0f;
        return false;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        ey9 ey9Var;
        tdb tdbVar;
        ucg ucgVar;
        ceb cebVar;
        boolean z;
        boolean z2;
        meb mebVar = this.a;
        neb nebVar = mebVar.i0;
        ValueAnimator valueAnimator = nebVar.I;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((ey9Var = nebVar.H0) != null && (ey9Var.y.i || ey9Var.P)) || nebVar.S0.B0 || (((tdbVar = nebVar.F0) != null && tdbVar.s) || mebVar.e0 || (((ucgVar = nebVar.Z0) != null && (ucgVar.J || ucgVar.K)) || nebVar.H())))) {
            return false;
        }
        boolean z3 = true;
        mebVar.c0 = true;
        if (nebVar.a0) {
            if (Math.abs(nebVar.r.a) >= pm.M(1.0f)) {
                if ((f2 > 0.0f && Math.abs(f2) > 2000.0f && Math.abs(f2) > Math.abs(f)) || nebVar.O > 0.4f) {
                    nebVar.p(true);
                } else {
                    nebVar.c();
                }
            } else if (nebVar.Q0 != null && !nebVar.P0 && nebVar.S1 != -1) {
                if (Math.abs(f2) > 200.0f && (!nebVar.Q0.d.canScrollVertically(-1) || !nebVar.O0)) {
                    if (!nebVar.U1 && f2 < 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    nebVar.d(z2);
                } else {
                    if (!nebVar.U1 && nebVar.Q0.getTranslationY() < nebVar.Q0.getPadding()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    nebVar.d(z);
                }
            }
            nebVar.P0 = false;
            nebVar.a0 = false;
            nebVar.b0 = false;
            if (z3 && (cebVar = nebVar.E0) != null) {
                cebVar.a();
            }
            return z3;
        }
        z3 = false;
        nebVar.P0 = false;
        nebVar.a0 = false;
        nebVar.b0 = false;
        if (z3) {
            cebVar.a();
        }
        return z3;
    }

    @Override
    public final boolean onScroll(android.view.MotionEvent r6, android.view.MotionEvent r7, float r8, float r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.leb.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        tdb tdbVar = this.a.i0.F0;
        if (tdbVar != null) {
            zt3 zt3Var = tdbVar.R;
            if (zt3Var != null) {
                zt3Var.run();
                tdbVar.R = null;
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        neb nebVar = this.a.i0;
        nebVar.a0 = false;
        nebVar.b0 = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!nebVar.I() || motionEvent.getY() >= nebVar.Q0.h()) {
            return false;
        }
        nebVar.d(false);
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
