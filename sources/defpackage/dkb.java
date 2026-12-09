package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
public final class dkb extends vy4 {
    public final fkb a;

    public dkb(fkb fkbVar) {
        this.a = fkbVar;
    }

    @Override
    public final boolean a() {
        ljb ljbVar;
        gkb gkbVar = this.a.e0;
        if (gkbVar.g0 == 0 && (ljbVar = gkbVar.C0) != null && !gkbVar.T1 && ljbVar.isInited() && !gkbVar.Q1 && !gkbVar.P0.y0) {
            a2a a2aVar = gkbVar.E0;
            if ((a2aVar == null || (!a2aVar.y.i && !a2aVar.M)) && !gkbVar.I() && gkbVar.q2 == null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        gkb gkbVar = this.a.e0;
        ljb ljbVar = gkbVar.C0;
        if (ljbVar != null && !gkbVar.T1 && !gkbVar.Q1 && ljbVar.isInited() && gkbVar.g0 == 0 && gkbVar.P1 != -1) {
            gkbVar.C0.switchCamera();
            gkbVar.P0.d(180.0f);
            xi7.e1().edit().putBoolean("stories_camera", gkbVar.C0.isFrontface()).apply();
            if (gkbVar.q0()) {
                gkbVar.s.c(null);
                return true;
            }
            gkbVar.s.d();
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        ljb ljbVar = this.a.e0.C0;
        if (ljbVar != null) {
            ljbVar.O = null;
            ljbVar.L = -1L;
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        fkb fkbVar = this.a;
        fkbVar.c0 = 0.0f;
        fkbVar.d0 = 0.0f;
        return false;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        a2a a2aVar;
        ljb ljbVar;
        wcd wcdVar;
        ujb ujbVar;
        boolean z;
        boolean z2;
        fkb fkbVar = this.a;
        gkb gkbVar = fkbVar.e0;
        ValueAnimator valueAnimator = gkbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((a2aVar = gkbVar.E0) != null && (a2aVar.y.i || a2aVar.M)) || gkbVar.P0.y0 || (((ljbVar = gkbVar.C0) != null && ljbVar.s) || fkbVar.a0 || (((wcdVar = gkbVar.W0) != null && (wcdVar.G || wcdVar.H)) || gkbVar.H())))) {
            return false;
        }
        boolean z3 = true;
        fkbVar.V = true;
        if (gkbVar.X) {
            if (Math.abs(gkbVar.r.a) >= bm.M(1.0f)) {
                if ((f2 > 0.0f && Math.abs(f2) > 2000.0f && Math.abs(f2) > Math.abs(f)) || gkbVar.L > 0.4f) {
                    gkbVar.p(true);
                } else {
                    gkbVar.c();
                }
            } else if (gkbVar.N0 != null && !gkbVar.M0 && gkbVar.P1 != -1) {
                if (Math.abs(f2) > 200.0f && (!gkbVar.N0.d.canScrollVertically(-1) || !gkbVar.L0)) {
                    if (!gkbVar.R1 && f2 < 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    gkbVar.d(z2);
                } else {
                    if (!gkbVar.R1 && gkbVar.N0.getTranslationY() < gkbVar.N0.getPadding()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    gkbVar.d(z);
                }
            }
            gkbVar.M0 = false;
            gkbVar.X = false;
            gkbVar.Y = false;
            if (z3 && (ujbVar = gkbVar.B0) != null) {
                ujbVar.a();
            }
            return z3;
        }
        z3 = false;
        gkbVar.M0 = false;
        gkbVar.X = false;
        gkbVar.Y = false;
        if (z3) {
            ujbVar.a();
        }
        return z3;
    }

    @Override
    public final boolean onScroll(android.view.MotionEvent r6, android.view.MotionEvent r7, float r8, float r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dkb.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        ljb ljbVar = this.a.e0.C0;
        if (ljbVar != null) {
            lu3 lu3Var = ljbVar.O;
            if (lu3Var != null) {
                lu3Var.run();
                ljbVar.O = null;
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        gkb gkbVar = this.a.e0;
        gkbVar.X = false;
        gkbVar.Y = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!gkbVar.I() || motionEvent.getY() >= gkbVar.N0.h()) {
            return false;
        }
        gkbVar.d(false);
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
