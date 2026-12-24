package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
public final class vnb extends qz4 {
    public final wnb a;

    public vnb(wnb wnbVar) {
        this.a = wnbVar;
    }

    @Override
    public final boolean a() {
        cnb cnbVar;
        xnb xnbVar = this.a.f0;
        if (xnbVar.g0 == 0 && (cnbVar = xnbVar.C0) != null && !xnbVar.T1 && cnbVar.isInited() && !xnbVar.Q1 && !xnbVar.P0.y0) {
            x4a x4aVar = xnbVar.E0;
            if ((x4aVar == null || (!x4aVar.y.i && !x4aVar.M)) && !xnbVar.I() && xnbVar.q2 == null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        xnb xnbVar = this.a.f0;
        cnb cnbVar = xnbVar.C0;
        if (cnbVar != null && !xnbVar.T1 && !xnbVar.Q1 && cnbVar.isInited() && xnbVar.g0 == 0 && xnbVar.P1 != -1) {
            xnbVar.C0.switchCamera();
            xnbVar.P0.d(180.0f);
            pk7.e1().edit().putBoolean("stories_camera", xnbVar.C0.isFrontface()).apply();
            if (xnbVar.q0()) {
                xnbVar.s.c(null);
                return true;
            }
            xnbVar.s.d();
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        cnb cnbVar = this.a.f0.C0;
        if (cnbVar != null) {
            cnbVar.O = null;
            cnbVar.L = -1L;
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        wnb wnbVar = this.a;
        wnbVar.d0 = 0.0f;
        wnbVar.e0 = 0.0f;
        return false;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        x4a x4aVar;
        cnb cnbVar;
        eid eidVar;
        mnb mnbVar;
        boolean z;
        boolean z2;
        wnb wnbVar = this.a;
        xnb xnbVar = wnbVar.f0;
        ValueAnimator valueAnimator = xnbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((x4aVar = xnbVar.E0) != null && (x4aVar.y.i || x4aVar.M)) || xnbVar.P0.y0 || (((cnbVar = xnbVar.C0) != null && cnbVar.s) || wnbVar.b0 || (((eidVar = xnbVar.W0) != null && (eidVar.G || eidVar.H)) || xnbVar.H())))) {
            return false;
        }
        boolean z3 = true;
        wnbVar.W = true;
        if (xnbVar.X) {
            if (Math.abs(xnbVar.r.a) >= bm.M(1.0f)) {
                if ((f2 > 0.0f && Math.abs(f2) > 2000.0f && Math.abs(f2) > Math.abs(f)) || xnbVar.L > 0.4f) {
                    xnbVar.p(true);
                } else {
                    xnbVar.c();
                }
            } else if (xnbVar.N0 != null && !xnbVar.M0 && xnbVar.P1 != -1) {
                if (Math.abs(f2) > 200.0f && (!xnbVar.N0.d.canScrollVertically(-1) || !xnbVar.L0)) {
                    if (!xnbVar.R1 && f2 < 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    xnbVar.d(z2);
                } else {
                    if (!xnbVar.R1 && xnbVar.N0.getTranslationY() < xnbVar.N0.getPadding()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    xnbVar.d(z);
                }
            }
            xnbVar.M0 = false;
            xnbVar.X = false;
            xnbVar.Y = false;
            if (z3 && (mnbVar = xnbVar.B0) != null) {
                mnbVar.a();
            }
            return z3;
        }
        z3 = false;
        xnbVar.M0 = false;
        xnbVar.X = false;
        xnbVar.Y = false;
        if (z3) {
            mnbVar.a();
        }
        return z3;
    }

    @Override
    public final boolean onScroll(android.view.MotionEvent r6, android.view.MotionEvent r7, float r8, float r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vnb.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        cnb cnbVar = this.a.f0.C0;
        if (cnbVar != null) {
            bv3 bv3Var = cnbVar.O;
            if (bv3Var != null) {
                bv3Var.run();
                cnbVar.O = null;
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        xnb xnbVar = this.a.f0;
        xnbVar.X = false;
        xnbVar.Y = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!xnbVar.I() || motionEvent.getY() >= xnbVar.N0.h()) {
            return false;
        }
        xnbVar.d(false);
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
