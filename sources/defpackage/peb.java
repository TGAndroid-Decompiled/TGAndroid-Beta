package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
public final class peb extends lw4 {
    public final reb a;

    public peb(reb rebVar) {
        this.a = rebVar;
    }

    @Override
    public final boolean a() {
        xdb xdbVar;
        seb sebVar = this.a.u0;
        if (sebVar.g0 == 0 && (xdbVar = sebVar.C0) != null && !sebVar.T1 && xdbVar.isInited() && !sebVar.Q1 && !sebVar.P0.y0) {
            ww9 ww9Var = sebVar.E0;
            if ((ww9Var == null || (!ww9Var.y.i && !ww9Var.M)) && !sebVar.I() && sebVar.q2 == null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        seb sebVar = this.a.u0;
        xdb xdbVar = sebVar.C0;
        if (xdbVar != null && !sebVar.T1 && !sebVar.Q1 && xdbVar.isInited() && sebVar.g0 == 0 && sebVar.P1 != -1) {
            sebVar.C0.switchCamera();
            sebVar.P0.d(180.0f);
            ye7.f1().edit().putBoolean("stories_camera", sebVar.C0.isFrontface()).apply();
            if (sebVar.q0()) {
                sebVar.s.c(null);
                return true;
            }
            sebVar.s.d();
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        xdb xdbVar = this.a.u0.C0;
        if (xdbVar != null) {
            xdbVar.O = null;
            xdbVar.L = -1L;
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        reb rebVar = this.a;
        rebVar.s0 = 0.0f;
        rebVar.t0 = 0.0f;
        return false;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        ww9 ww9Var;
        xdb xdbVar;
        a7d a7dVar;
        geb gebVar;
        boolean z;
        boolean z2;
        reb rebVar = this.a;
        seb sebVar = rebVar.u0;
        ValueAnimator valueAnimator = sebVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((ww9Var = sebVar.E0) != null && (ww9Var.y.i || ww9Var.M)) || sebVar.P0.y0 || (((xdbVar = sebVar.C0) != null && xdbVar.s) || rebVar.q0 || (((a7dVar = sebVar.W0) != null && (a7dVar.G || a7dVar.H)) || sebVar.H())))) {
            return false;
        }
        boolean z3 = true;
        rebVar.o0 = true;
        if (sebVar.X) {
            if (Math.abs(sebVar.r.a) >= hm.L(1.0f)) {
                if ((f2 > 0.0f && Math.abs(f2) > 2000.0f && Math.abs(f2) > Math.abs(f)) || sebVar.L > 0.4f) {
                    sebVar.p(true);
                } else {
                    sebVar.c();
                }
            } else if (sebVar.N0 != null && !sebVar.M0 && sebVar.P1 != -1) {
                if (Math.abs(f2) > 200.0f && (!sebVar.N0.d.canScrollVertically(-1) || !sebVar.L0)) {
                    if (!sebVar.R1 && f2 < 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    sebVar.d(z2);
                } else {
                    if (!sebVar.R1 && sebVar.N0.getTranslationY() < sebVar.N0.getPadding()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sebVar.d(z);
                }
            }
            sebVar.M0 = false;
            sebVar.X = false;
            sebVar.Y = false;
            if (z3 && (gebVar = sebVar.B0) != null) {
                gebVar.a();
            }
            return z3;
        }
        z3 = false;
        sebVar.M0 = false;
        sebVar.X = false;
        sebVar.Y = false;
        if (z3) {
            gebVar.a();
        }
        return z3;
    }

    @Override
    public final boolean onScroll(android.view.MotionEvent r6, android.view.MotionEvent r7, float r8, float r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.peb.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        xdb xdbVar = this.a.u0.C0;
        if (xdbVar != null) {
            it3 it3Var = xdbVar.O;
            if (it3Var != null) {
                it3Var.run();
                xdbVar.O = null;
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        seb sebVar = this.a.u0;
        sebVar.X = false;
        sebVar.Y = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!sebVar.I() || motionEvent.getY() >= sebVar.N0.h()) {
            return false;
        }
        sebVar.d(false);
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
