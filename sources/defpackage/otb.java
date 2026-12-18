package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
public final class otb extends n35 {
    public final ptb a;

    public otb(ptb ptbVar) {
        this.a = ptbVar;
    }

    @Override
    public final boolean a() {
        wsb wsbVar;
        qtb qtbVar = this.a.i0;
        if (qtbVar.j0 == 0 && (wsbVar = qtbVar.F0) != null && !qtbVar.W1 && wsbVar.isInited() && !qtbVar.T1 && !qtbVar.S0.B0) {
            taa taaVar = qtbVar.H0;
            if ((taaVar == null || (!taaVar.y.i && !taaVar.P)) && !qtbVar.I() && qtbVar.t2 == null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        qtb qtbVar = this.a.i0;
        wsb wsbVar = qtbVar.F0;
        if (wsbVar != null && !qtbVar.W1 && !qtbVar.T1 && wsbVar.isInited() && qtbVar.j0 == 0 && qtbVar.S1 != -1) {
            qtbVar.F0.switchCamera();
            qtbVar.S0.d(180.0f);
            ep7.e1().edit().putBoolean("stories_camera", qtbVar.F0.isFrontface()).apply();
            if (qtbVar.q0()) {
                qtbVar.s.c(null);
                return true;
            }
            qtbVar.s.d();
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        wsb wsbVar = this.a.i0.F0;
        if (wsbVar != null) {
            wsbVar.R = null;
            wsbVar.O = -1L;
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        ptb ptbVar = this.a;
        ptbVar.g0 = 0.0f;
        ptbVar.h0 = 0.0f;
        return false;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        taa taaVar;
        wsb wsbVar;
        fpd fpdVar;
        ftb ftbVar;
        boolean z;
        boolean z2;
        ptb ptbVar = this.a;
        qtb qtbVar = ptbVar.i0;
        ValueAnimator valueAnimator = qtbVar.I;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((taaVar = qtbVar.H0) != null && (taaVar.y.i || taaVar.P)) || qtbVar.S0.B0 || (((wsbVar = qtbVar.F0) != null && wsbVar.s) || ptbVar.e0 || (((fpdVar = qtbVar.Z0) != null && (fpdVar.J || fpdVar.K)) || qtbVar.H())))) {
            return false;
        }
        boolean z3 = true;
        ptbVar.c0 = true;
        if (qtbVar.a0) {
            if (Math.abs(qtbVar.r.a) >= cm.M(1.0f)) {
                if ((f2 > 0.0f && Math.abs(f2) > 2000.0f && Math.abs(f2) > Math.abs(f)) || qtbVar.O > 0.4f) {
                    qtbVar.p(true);
                } else {
                    qtbVar.c();
                }
            } else if (qtbVar.Q0 != null && !qtbVar.P0 && qtbVar.S1 != -1) {
                if (Math.abs(f2) > 200.0f && (!qtbVar.Q0.d.canScrollVertically(-1) || !qtbVar.O0)) {
                    if (!qtbVar.U1 && f2 < 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    qtbVar.d(z2);
                } else {
                    if (!qtbVar.U1 && qtbVar.Q0.getTranslationY() < qtbVar.Q0.getPadding()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    qtbVar.d(z);
                }
            }
            qtbVar.P0 = false;
            qtbVar.a0 = false;
            qtbVar.b0 = false;
            if (z3 && (ftbVar = qtbVar.E0) != null) {
                ftbVar.a();
            }
            return z3;
        }
        z3 = false;
        qtbVar.P0 = false;
        qtbVar.a0 = false;
        qtbVar.b0 = false;
        if (z3) {
            ftbVar.a();
        }
        return z3;
    }

    @Override
    public final boolean onScroll(android.view.MotionEvent r6, android.view.MotionEvent r7, float r8, float r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.otb.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        wsb wsbVar = this.a.i0.F0;
        if (wsbVar != null) {
            nx3 nx3Var = wsbVar.R;
            if (nx3Var != null) {
                nx3Var.run();
                wsbVar.R = null;
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        qtb qtbVar = this.a.i0;
        qtbVar.a0 = false;
        qtbVar.b0 = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!qtbVar.I() || motionEvent.getY() >= qtbVar.Q0.h()) {
            return false;
        }
        qtbVar.d(false);
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
