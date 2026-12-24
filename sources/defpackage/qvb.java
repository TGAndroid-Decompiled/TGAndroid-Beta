package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
public final class qvb extends r45 {
    public final rvb a;

    public qvb(rvb rvbVar) {
        this.a = rvbVar;
    }

    @Override
    public final boolean a() {
        yub yubVar;
        svb svbVar = this.a.i0;
        if (svbVar.j0 == 0 && (yubVar = svbVar.F0) != null && !svbVar.W1 && yubVar.isInited() && !svbVar.T1 && !svbVar.S0.B0) {
            hca hcaVar = svbVar.H0;
            if ((hcaVar == null || (!hcaVar.y.i && !hcaVar.P)) && !svbVar.I() && svbVar.t2 == null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        svb svbVar = this.a.i0;
        yub yubVar = svbVar.F0;
        if (yubVar != null && !svbVar.W1 && !svbVar.T1 && yubVar.isInited() && svbVar.j0 == 0 && svbVar.S1 != -1) {
            svbVar.F0.switchCamera();
            svbVar.S0.d(180.0f);
            pq7.f1().edit().putBoolean("stories_camera", svbVar.F0.isFrontface()).apply();
            if (svbVar.q0()) {
                svbVar.s.c(null);
                return true;
            }
            svbVar.s.d();
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        yub yubVar = this.a.i0.F0;
        if (yubVar != null) {
            yubVar.R = null;
            yubVar.O = -1L;
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        rvb rvbVar = this.a;
        rvbVar.g0 = 0.0f;
        rvbVar.h0 = 0.0f;
        return false;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        hca hcaVar;
        yub yubVar;
        urd urdVar;
        hvb hvbVar;
        boolean z;
        boolean z2;
        rvb rvbVar = this.a;
        svb svbVar = rvbVar.i0;
        ValueAnimator valueAnimator = svbVar.I;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((hcaVar = svbVar.H0) != null && (hcaVar.y.i || hcaVar.P)) || svbVar.S0.B0 || (((yubVar = svbVar.F0) != null && yubVar.s) || rvbVar.e0 || (((urdVar = svbVar.Z0) != null && (urdVar.J || urdVar.K)) || svbVar.H())))) {
            return false;
        }
        boolean z3 = true;
        rvbVar.c0 = true;
        if (svbVar.a0) {
            if (Math.abs(svbVar.r.a) >= cn.M(1.0f)) {
                if ((f2 > 0.0f && Math.abs(f2) > 2000.0f && Math.abs(f2) > Math.abs(f)) || svbVar.O > 0.4f) {
                    svbVar.p(true);
                } else {
                    svbVar.c();
                }
            } else if (svbVar.Q0 != null && !svbVar.P0 && svbVar.S1 != -1) {
                if (Math.abs(f2) > 200.0f && (!svbVar.Q0.d.canScrollVertically(-1) || !svbVar.O0)) {
                    if (!svbVar.U1 && f2 < 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    svbVar.d(z2);
                } else {
                    if (!svbVar.U1 && svbVar.Q0.getTranslationY() < svbVar.Q0.getPadding()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    svbVar.d(z);
                }
            }
            svbVar.P0 = false;
            svbVar.a0 = false;
            svbVar.b0 = false;
            if (z3 && (hvbVar = svbVar.E0) != null) {
                hvbVar.a();
            }
            return z3;
        }
        z3 = false;
        svbVar.P0 = false;
        svbVar.a0 = false;
        svbVar.b0 = false;
        if (z3) {
            hvbVar.a();
        }
        return z3;
    }

    @Override
    public final boolean onScroll(android.view.MotionEvent r6, android.view.MotionEvent r7, float r8, float r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qvb.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        yub yubVar = this.a.i0.F0;
        if (yubVar != null) {
            vy3 vy3Var = yubVar.R;
            if (vy3Var != null) {
                vy3Var.run();
                yubVar.R = null;
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        svb svbVar = this.a.i0;
        svbVar.a0 = false;
        svbVar.b0 = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!svbVar.I() || motionEvent.getY() >= svbVar.Q0.h()) {
            return false;
        }
        svbVar.d(false);
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
