package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
public final class plb extends m05 {
    public final qlb a;

    public plb(qlb qlbVar) {
        this.a = qlbVar;
    }

    @Override
    public final boolean a() {
        xkb xkbVar;
        rlb rlbVar = this.a.i0;
        if (rlbVar.j0 == 0 && (xkbVar = rlbVar.F0) != null && !rlbVar.W1 && xkbVar.isInited() && !rlbVar.T1 && !rlbVar.S0.B0) {
            c4a c4aVar = rlbVar.H0;
            if ((c4aVar == null || (!c4aVar.y.i && !c4aVar.P)) && !rlbVar.I() && rlbVar.t2 == null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        rlb rlbVar = this.a.i0;
        xkb xkbVar = rlbVar.F0;
        if (xkbVar != null && !rlbVar.W1 && !rlbVar.T1 && xkbVar.isInited() && rlbVar.j0 == 0 && rlbVar.S1 != -1) {
            rlbVar.F0.switchCamera();
            rlbVar.S0.d(180.0f);
            mk7.g1().edit().putBoolean("stories_camera", rlbVar.F0.isFrontface()).apply();
            if (rlbVar.q0()) {
                rlbVar.s.c(null);
                return true;
            }
            rlbVar.s.d();
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        xkb xkbVar = this.a.i0.F0;
        if (xkbVar != null) {
            xkbVar.R = null;
            xkbVar.O = -1L;
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        qlb qlbVar = this.a;
        qlbVar.g0 = 0.0f;
        qlbVar.h0 = 0.0f;
        return false;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        c4a c4aVar;
        xkb xkbVar;
        e5g e5gVar;
        glb glbVar;
        boolean z;
        boolean z2;
        qlb qlbVar = this.a;
        rlb rlbVar = qlbVar.i0;
        ValueAnimator valueAnimator = rlbVar.I;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((c4aVar = rlbVar.H0) != null && (c4aVar.y.i || c4aVar.P)) || rlbVar.S0.B0 || (((xkbVar = rlbVar.F0) != null && xkbVar.s) || qlbVar.e0 || (((e5gVar = rlbVar.Z0) != null && (e5gVar.J || e5gVar.K)) || rlbVar.H())))) {
            return false;
        }
        boolean z3 = true;
        qlbVar.c0 = true;
        if (rlbVar.a0) {
            if (Math.abs(rlbVar.r.a) >= nm.M(1.0f)) {
                if ((f2 > 0.0f && Math.abs(f2) > 2000.0f && Math.abs(f2) > Math.abs(f)) || rlbVar.O > 0.4f) {
                    rlbVar.p(true);
                } else {
                    rlbVar.c();
                }
            } else if (rlbVar.Q0 != null && !rlbVar.P0 && rlbVar.S1 != -1) {
                if (Math.abs(f2) > 200.0f && (!rlbVar.Q0.d.canScrollVertically(-1) || !rlbVar.O0)) {
                    if (!rlbVar.U1 && f2 < 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    rlbVar.d(z2);
                } else {
                    if (!rlbVar.U1 && rlbVar.Q0.getTranslationY() < rlbVar.Q0.getPadding()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    rlbVar.d(z);
                }
            }
            rlbVar.P0 = false;
            rlbVar.a0 = false;
            rlbVar.b0 = false;
            if (z3 && (glbVar = rlbVar.E0) != null) {
                glbVar.a();
            }
            return z3;
        }
        z3 = false;
        rlbVar.P0 = false;
        rlbVar.a0 = false;
        rlbVar.b0 = false;
        if (z3) {
            glbVar.a();
        }
        return z3;
    }

    @Override
    public final boolean onScroll(android.view.MotionEvent r6, android.view.MotionEvent r7, float r8, float r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.plb.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        xkb xkbVar = this.a.i0.F0;
        if (xkbVar != null) {
            pv3 pv3Var = xkbVar.R;
            if (pv3Var != null) {
                pv3Var.run();
                xkbVar.R = null;
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        rlb rlbVar = this.a.i0;
        rlbVar.a0 = false;
        rlbVar.b0 = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!rlbVar.I() || motionEvent.getY() >= rlbVar.Q0.h()) {
            return false;
        }
        rlbVar.d(false);
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
