package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
public final class sgb extends hx4 {
    public final ugb a;

    public sgb(ugb ugbVar) {
        this.a = ugbVar;
    }

    @Override
    public final boolean a() {
        agb agbVar;
        vgb vgbVar = this.a.u0;
        if (vgbVar.g0 == 0 && (agbVar = vgbVar.C0) != null && !vgbVar.T1 && agbVar.isInited() && !vgbVar.Q1 && !vgbVar.P0.y0) {
            xy9 xy9Var = vgbVar.E0;
            if ((xy9Var == null || (!xy9Var.y.i && !xy9Var.M)) && !vgbVar.I() && vgbVar.q2 == null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        vgb vgbVar = this.a.u0;
        agb agbVar = vgbVar.C0;
        if (agbVar != null && !vgbVar.T1 && !vgbVar.Q1 && agbVar.isInited() && vgbVar.g0 == 0 && vgbVar.P1 != -1) {
            vgbVar.C0.switchCamera();
            vgbVar.P0.d(180.0f);
            fg7.e1().edit().putBoolean("stories_camera", vgbVar.C0.isFrontface()).apply();
            if (vgbVar.q0()) {
                vgbVar.s.c(null);
                return true;
            }
            vgbVar.s.d();
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        agb agbVar = this.a.u0.C0;
        if (agbVar != null) {
            agbVar.O = null;
            agbVar.L = -1L;
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        ugb ugbVar = this.a;
        ugbVar.s0 = 0.0f;
        ugbVar.t0 = 0.0f;
        return false;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        xy9 xy9Var;
        agb agbVar;
        k9d k9dVar;
        jgb jgbVar;
        boolean z;
        boolean z2;
        ugb ugbVar = this.a;
        vgb vgbVar = ugbVar.u0;
        ValueAnimator valueAnimator = vgbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((xy9Var = vgbVar.E0) != null && (xy9Var.y.i || xy9Var.M)) || vgbVar.P0.y0 || (((agbVar = vgbVar.C0) != null && agbVar.s) || ugbVar.q0 || (((k9dVar = vgbVar.W0) != null && (k9dVar.G || k9dVar.H)) || vgbVar.H())))) {
            return false;
        }
        boolean z3 = true;
        ugbVar.o0 = true;
        if (vgbVar.X) {
            if (Math.abs(vgbVar.r.a) >= gl.M(1.0f)) {
                if ((f2 > 0.0f && Math.abs(f2) > 2000.0f && Math.abs(f2) > Math.abs(f)) || vgbVar.L > 0.4f) {
                    vgbVar.p(true);
                } else {
                    vgbVar.c();
                }
            } else if (vgbVar.N0 != null && !vgbVar.M0 && vgbVar.P1 != -1) {
                if (Math.abs(f2) > 200.0f && (!vgbVar.N0.d.canScrollVertically(-1) || !vgbVar.L0)) {
                    if (!vgbVar.R1 && f2 < 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    vgbVar.d(z2);
                } else {
                    if (!vgbVar.R1 && vgbVar.N0.getTranslationY() < vgbVar.N0.getPadding()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    vgbVar.d(z);
                }
            }
            vgbVar.M0 = false;
            vgbVar.X = false;
            vgbVar.Y = false;
            if (z3 && (jgbVar = vgbVar.B0) != null) {
                jgbVar.a();
            }
            return z3;
        }
        z3 = false;
        vgbVar.M0 = false;
        vgbVar.X = false;
        vgbVar.Y = false;
        if (z3) {
            jgbVar.a();
        }
        return z3;
    }

    @Override
    public final boolean onScroll(android.view.MotionEvent r6, android.view.MotionEvent r7, float r8, float r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sgb.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        agb agbVar = this.a.u0.C0;
        if (agbVar != null) {
            ht3 ht3Var = agbVar.O;
            if (ht3Var != null) {
                ht3Var.run();
                agbVar.O = null;
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        vgb vgbVar = this.a.u0;
        vgbVar.X = false;
        vgbVar.Y = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!vgbVar.I() || motionEvent.getY() >= vgbVar.N0.h()) {
            return false;
        }
        vgbVar.d(false);
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
