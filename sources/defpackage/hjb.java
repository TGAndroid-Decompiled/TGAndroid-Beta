package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
public final class hjb extends ry4 {
    public final jjb a;

    public hjb(jjb jjbVar) {
        this.a = jjbVar;
    }

    @Override
    public final boolean a() {
        pib pibVar;
        kjb kjbVar = this.a.e0;
        if (kjbVar.g0 == 0 && (pibVar = kjbVar.C0) != null && !kjbVar.T1 && pibVar.isInited() && !kjbVar.Q1 && !kjbVar.P0.y0) {
            f1a f1aVar = kjbVar.E0;
            if ((f1aVar == null || (!f1aVar.y.i && !f1aVar.M)) && !kjbVar.I() && kjbVar.q2 == null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        kjb kjbVar = this.a.e0;
        pib pibVar = kjbVar.C0;
        if (pibVar != null && !kjbVar.T1 && !kjbVar.Q1 && pibVar.isInited() && kjbVar.g0 == 0 && kjbVar.P1 != -1) {
            kjbVar.C0.switchCamera();
            kjbVar.P0.d(180.0f);
            qh7.e1().edit().putBoolean("stories_camera", kjbVar.C0.isFrontface()).apply();
            if (kjbVar.q0()) {
                kjbVar.s.c(null);
                return true;
            }
            kjbVar.s.d();
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        pib pibVar = this.a.e0.C0;
        if (pibVar != null) {
            pibVar.O = null;
            pibVar.L = -1L;
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        jjb jjbVar = this.a;
        jjbVar.c0 = 0.0f;
        jjbVar.d0 = 0.0f;
        return false;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        f1a f1aVar;
        pib pibVar;
        dcd dcdVar;
        yib yibVar;
        boolean z;
        boolean z2;
        jjb jjbVar = this.a;
        kjb kjbVar = jjbVar.e0;
        ValueAnimator valueAnimator = kjbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((f1aVar = kjbVar.E0) != null && (f1aVar.y.i || f1aVar.M)) || kjbVar.P0.y0 || (((pibVar = kjbVar.C0) != null && pibVar.s) || jjbVar.a0 || (((dcdVar = kjbVar.W0) != null && (dcdVar.G || dcdVar.H)) || kjbVar.H())))) {
            return false;
        }
        boolean z3 = true;
        jjbVar.V = true;
        if (kjbVar.X) {
            if (Math.abs(kjbVar.r.a) >= ul.M(1.0f)) {
                if ((f2 > 0.0f && Math.abs(f2) > 2000.0f && Math.abs(f2) > Math.abs(f)) || kjbVar.L > 0.4f) {
                    kjbVar.p(true);
                } else {
                    kjbVar.c();
                }
            } else if (kjbVar.N0 != null && !kjbVar.M0 && kjbVar.P1 != -1) {
                if (Math.abs(f2) > 200.0f && (!kjbVar.N0.d.canScrollVertically(-1) || !kjbVar.L0)) {
                    if (!kjbVar.R1 && f2 < 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    kjbVar.d(z2);
                } else {
                    if (!kjbVar.R1 && kjbVar.N0.getTranslationY() < kjbVar.N0.getPadding()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    kjbVar.d(z);
                }
            }
            kjbVar.M0 = false;
            kjbVar.X = false;
            kjbVar.Y = false;
            if (z3 && (yibVar = kjbVar.B0) != null) {
                yibVar.a();
            }
            return z3;
        }
        z3 = false;
        kjbVar.M0 = false;
        kjbVar.X = false;
        kjbVar.Y = false;
        if (z3) {
            yibVar.a();
        }
        return z3;
    }

    @Override
    public final boolean onScroll(android.view.MotionEvent r6, android.view.MotionEvent r7, float r8, float r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hjb.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        pib pibVar = this.a.e0.C0;
        if (pibVar != null) {
            hu3 hu3Var = pibVar.O;
            if (hu3Var != null) {
                hu3Var.run();
                pibVar.O = null;
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        kjb kjbVar = this.a.e0;
        kjbVar.X = false;
        kjbVar.Y = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!kjbVar.I() || motionEvent.getY() >= kjbVar.N0.h()) {
            return false;
        }
        kjbVar.d(false);
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
