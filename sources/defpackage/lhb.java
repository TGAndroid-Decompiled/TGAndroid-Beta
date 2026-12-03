package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
public final class lhb extends dy4 {
    public final nhb a;

    public lhb(nhb nhbVar) {
        this.a = nhbVar;
    }

    @Override
    public final boolean a() {
        tgb tgbVar;
        ohb ohbVar = this.a.y0;
        if (ohbVar.g0 == 0 && (tgbVar = ohbVar.C0) != null && !ohbVar.T1 && tgbVar.isInited() && !ohbVar.Q1 && !ohbVar.P0.y0) {
            nz9 nz9Var = ohbVar.E0;
            if ((nz9Var == null || (!nz9Var.y.i && !nz9Var.M)) && !ohbVar.I() && ohbVar.q2 == null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        ohb ohbVar = this.a.y0;
        tgb tgbVar = ohbVar.C0;
        if (tgbVar != null && !ohbVar.T1 && !ohbVar.Q1 && tgbVar.isInited() && ohbVar.g0 == 0 && ohbVar.P1 != -1) {
            ohbVar.C0.switchCamera();
            ohbVar.P0.d(180.0f);
            ah7.e1().edit().putBoolean("stories_camera", ohbVar.C0.isFrontface()).apply();
            if (ohbVar.q0()) {
                ohbVar.s.c(null);
                return true;
            }
            ohbVar.s.d();
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        tgb tgbVar = this.a.y0.C0;
        if (tgbVar != null) {
            tgbVar.O = null;
            tgbVar.L = -1L;
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        nhb nhbVar = this.a;
        nhbVar.w0 = 0.0f;
        nhbVar.x0 = 0.0f;
        return false;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        nz9 nz9Var;
        tgb tgbVar;
        iad iadVar;
        chb chbVar;
        boolean z;
        boolean z2;
        nhb nhbVar = this.a;
        ohb ohbVar = nhbVar.y0;
        ValueAnimator valueAnimator = ohbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((nz9Var = ohbVar.E0) != null && (nz9Var.y.i || nz9Var.M)) || ohbVar.P0.y0 || (((tgbVar = ohbVar.C0) != null && tgbVar.s) || nhbVar.u0 || (((iadVar = ohbVar.W0) != null && (iadVar.G || iadVar.H)) || ohbVar.H())))) {
            return false;
        }
        boolean z3 = true;
        nhbVar.s0 = true;
        if (ohbVar.X) {
            if (Math.abs(ohbVar.r.a) >= pl.M(1.0f)) {
                if ((f2 > 0.0f && Math.abs(f2) > 2000.0f && Math.abs(f2) > Math.abs(f)) || ohbVar.L > 0.4f) {
                    ohbVar.p(true);
                } else {
                    ohbVar.c();
                }
            } else if (ohbVar.N0 != null && !ohbVar.M0 && ohbVar.P1 != -1) {
                if (Math.abs(f2) > 200.0f && (!ohbVar.N0.d.canScrollVertically(-1) || !ohbVar.L0)) {
                    if (!ohbVar.R1 && f2 < 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ohbVar.d(z2);
                } else {
                    if (!ohbVar.R1 && ohbVar.N0.getTranslationY() < ohbVar.N0.getPadding()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ohbVar.d(z);
                }
            }
            ohbVar.M0 = false;
            ohbVar.X = false;
            ohbVar.Y = false;
            if (z3 && (chbVar = ohbVar.B0) != null) {
                chbVar.a();
            }
            return z3;
        }
        z3 = false;
        ohbVar.M0 = false;
        ohbVar.X = false;
        ohbVar.Y = false;
        if (z3) {
            chbVar.a();
        }
        return z3;
    }

    @Override
    public final boolean onScroll(android.view.MotionEvent r6, android.view.MotionEvent r7, float r8, float r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lhb.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        tgb tgbVar = this.a.y0.C0;
        if (tgbVar != null) {
            cu3 cu3Var = tgbVar.O;
            if (cu3Var != null) {
                cu3Var.run();
                tgbVar.O = null;
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        ohb ohbVar = this.a.y0;
        ohbVar.X = false;
        ohbVar.Y = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!ohbVar.I() || motionEvent.getY() >= ohbVar.N0.h()) {
            return false;
        }
        ohbVar.d(false);
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
