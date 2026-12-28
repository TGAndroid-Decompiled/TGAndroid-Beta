package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
public final class ujb extends l05 {
    public final wjb a;

    public ujb(wjb wjbVar) {
        this.a = wjbVar;
    }

    @Override
    public final boolean a() {
        cjb cjbVar;
        xjb xjbVar = this.a.i0;
        if (xjbVar.j0 == 0 && (cjbVar = xjbVar.F0) != null && !xjbVar.W1 && cjbVar.isInited() && !xjbVar.T1 && !xjbVar.S0.B0) {
            h2a h2aVar = xjbVar.H0;
            if ((h2aVar == null || (!h2aVar.y.i && !h2aVar.P)) && !xjbVar.I() && xjbVar.t2 == null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        xjb xjbVar = this.a.i0;
        cjb cjbVar = xjbVar.F0;
        if (cjbVar != null && !xjbVar.W1 && !xjbVar.T1 && cjbVar.isInited() && xjbVar.j0 == 0 && xjbVar.S1 != -1) {
            xjbVar.F0.switchCamera();
            xjbVar.S0.d(180.0f);
            gj7.g1().edit().putBoolean("stories_camera", xjbVar.F0.isFrontface()).apply();
            if (xjbVar.q0()) {
                xjbVar.s.c(null);
                return true;
            }
            xjbVar.s.d();
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        cjb cjbVar = this.a.i0.F0;
        if (cjbVar != null) {
            cjbVar.R = null;
            cjbVar.O = -1L;
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        wjb wjbVar = this.a;
        wjbVar.g0 = 0.0f;
        wjbVar.h0 = 0.0f;
        return false;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        h2a h2aVar;
        cjb cjbVar;
        k1g k1gVar;
        ljb ljbVar;
        boolean z;
        boolean z2;
        wjb wjbVar = this.a;
        xjb xjbVar = wjbVar.i0;
        ValueAnimator valueAnimator = xjbVar.I;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((h2aVar = xjbVar.H0) != null && (h2aVar.y.i || h2aVar.P)) || xjbVar.S0.B0 || (((cjbVar = xjbVar.F0) != null && cjbVar.s) || wjbVar.e0 || (((k1gVar = xjbVar.Z0) != null && (k1gVar.J || k1gVar.K)) || xjbVar.H())))) {
            return false;
        }
        boolean z3 = true;
        wjbVar.c0 = true;
        if (xjbVar.a0) {
            if (Math.abs(xjbVar.r.a) >= nm.M(1.0f)) {
                if ((f2 > 0.0f && Math.abs(f2) > 2000.0f && Math.abs(f2) > Math.abs(f)) || xjbVar.O > 0.4f) {
                    xjbVar.p(true);
                } else {
                    xjbVar.c();
                }
            } else if (xjbVar.Q0 != null && !xjbVar.P0 && xjbVar.S1 != -1) {
                if (Math.abs(f2) > 200.0f && (!xjbVar.Q0.d.canScrollVertically(-1) || !xjbVar.O0)) {
                    if (!xjbVar.U1 && f2 < 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    xjbVar.d(z2);
                } else {
                    if (!xjbVar.U1 && xjbVar.Q0.getTranslationY() < xjbVar.Q0.getPadding()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    xjbVar.d(z);
                }
            }
            xjbVar.P0 = false;
            xjbVar.a0 = false;
            xjbVar.b0 = false;
            if (z3 && (ljbVar = xjbVar.E0) != null) {
                ljbVar.a();
            }
            return z3;
        }
        z3 = false;
        xjbVar.P0 = false;
        xjbVar.a0 = false;
        xjbVar.b0 = false;
        if (z3) {
            ljbVar.a();
        }
        return z3;
    }

    @Override
    public final boolean onScroll(android.view.MotionEvent r6, android.view.MotionEvent r7, float r8, float r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ujb.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        cjb cjbVar = this.a.i0.F0;
        if (cjbVar != null) {
            ov3 ov3Var = cjbVar.R;
            if (ov3Var != null) {
                ov3Var.run();
                cjbVar.R = null;
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        xjb xjbVar = this.a.i0;
        xjbVar.a0 = false;
        xjbVar.b0 = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!xjbVar.I() || motionEvent.getY() >= xjbVar.Q0.h()) {
            return false;
        }
        xjbVar.d(false);
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
