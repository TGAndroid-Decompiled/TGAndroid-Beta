package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
public final class ulb extends kz4 {
    public final wlb a;

    public ulb(wlb wlbVar) {
        this.a = wlbVar;
    }

    @Override
    public final boolean a() {
        clb clbVar;
        xlb xlbVar = this.a.f0;
        if (xlbVar.g0 == 0 && (clbVar = xlbVar.C0) != null && !xlbVar.T1 && clbVar.isInited() && !xlbVar.Q1 && !xlbVar.P0.y0) {
            b3a b3aVar = xlbVar.E0;
            if ((b3aVar == null || (!b3aVar.y.i && !b3aVar.M)) && !xlbVar.I() && xlbVar.q2 == null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        xlb xlbVar = this.a.f0;
        clb clbVar = xlbVar.C0;
        if (clbVar != null && !xlbVar.T1 && !xlbVar.Q1 && clbVar.isInited() && xlbVar.g0 == 0 && xlbVar.P1 != -1) {
            xlbVar.C0.switchCamera();
            xlbVar.P0.d(180.0f);
            mj7.e1().edit().putBoolean("stories_camera", xlbVar.C0.isFrontface()).apply();
            if (xlbVar.q0()) {
                xlbVar.s.c(null);
                return true;
            }
            xlbVar.s.d();
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        clb clbVar = this.a.f0.C0;
        if (clbVar != null) {
            clbVar.O = null;
            clbVar.L = -1L;
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        wlb wlbVar = this.a;
        wlbVar.d0 = 0.0f;
        wlbVar.e0 = 0.0f;
        return false;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        b3a b3aVar;
        clb clbVar;
        sed sedVar;
        llb llbVar;
        boolean z;
        boolean z2;
        wlb wlbVar = this.a;
        xlb xlbVar = wlbVar.f0;
        ValueAnimator valueAnimator = xlbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((b3aVar = xlbVar.E0) != null && (b3aVar.y.i || b3aVar.M)) || xlbVar.P0.y0 || (((clbVar = xlbVar.C0) != null && clbVar.s) || wlbVar.b0 || (((sedVar = xlbVar.W0) != null && (sedVar.G || sedVar.H)) || xlbVar.H())))) {
            return false;
        }
        boolean z3 = true;
        wlbVar.W = true;
        if (xlbVar.X) {
            if (Math.abs(xlbVar.r.a) >= bm.M(1.0f)) {
                if ((f2 > 0.0f && Math.abs(f2) > 2000.0f && Math.abs(f2) > Math.abs(f)) || xlbVar.L > 0.4f) {
                    xlbVar.p(true);
                } else {
                    xlbVar.c();
                }
            } else if (xlbVar.N0 != null && !xlbVar.M0 && xlbVar.P1 != -1) {
                if (Math.abs(f2) > 200.0f && (!xlbVar.N0.d.canScrollVertically(-1) || !xlbVar.L0)) {
                    if (!xlbVar.R1 && f2 < 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    xlbVar.d(z2);
                } else {
                    if (!xlbVar.R1 && xlbVar.N0.getTranslationY() < xlbVar.N0.getPadding()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    xlbVar.d(z);
                }
            }
            xlbVar.M0 = false;
            xlbVar.X = false;
            xlbVar.Y = false;
            if (z3 && (llbVar = xlbVar.B0) != null) {
                llbVar.a();
            }
            return z3;
        }
        z3 = false;
        xlbVar.M0 = false;
        xlbVar.X = false;
        xlbVar.Y = false;
        if (z3) {
            llbVar.a();
        }
        return z3;
    }

    @Override
    public final boolean onScroll(android.view.MotionEvent r6, android.view.MotionEvent r7, float r8, float r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ulb.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        clb clbVar = this.a.f0.C0;
        if (clbVar != null) {
            av3 av3Var = clbVar.O;
            if (av3Var != null) {
                av3Var.run();
                clbVar.O = null;
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        xlb xlbVar = this.a.f0;
        xlbVar.X = false;
        xlbVar.Y = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!xlbVar.I() || motionEvent.getY() >= xlbVar.N0.h()) {
            return false;
        }
        xlbVar.d(false);
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
