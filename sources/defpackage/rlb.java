package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
public final class rlb extends jz4 {
    public final tlb a;

    public rlb(tlb tlbVar) {
        this.a = tlbVar;
    }

    @Override
    public final boolean a() {
        zkb zkbVar;
        ulb ulbVar = this.a.f0;
        if (ulbVar.g0 == 0 && (zkbVar = ulbVar.C0) != null && !ulbVar.T1 && zkbVar.isInited() && !ulbVar.Q1 && !ulbVar.P0.y0) {
            a3a a3aVar = ulbVar.E0;
            if ((a3aVar == null || (!a3aVar.y.i && !a3aVar.M)) && !ulbVar.I() && ulbVar.q2 == null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        ulb ulbVar = this.a.f0;
        zkb zkbVar = ulbVar.C0;
        if (zkbVar != null && !ulbVar.T1 && !ulbVar.Q1 && zkbVar.isInited() && ulbVar.g0 == 0 && ulbVar.P1 != -1) {
            ulbVar.C0.switchCamera();
            ulbVar.P0.d(180.0f);
            lj7.e1().edit().putBoolean("stories_camera", ulbVar.C0.isFrontface()).apply();
            if (ulbVar.q0()) {
                ulbVar.s.c(null);
                return true;
            }
            ulbVar.s.d();
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        zkb zkbVar = this.a.f0.C0;
        if (zkbVar != null) {
            zkbVar.O = null;
            zkbVar.L = -1L;
            return false;
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        tlb tlbVar = this.a;
        tlbVar.d0 = 0.0f;
        tlbVar.e0 = 0.0f;
        return false;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        a3a a3aVar;
        zkb zkbVar;
        qed qedVar;
        ilb ilbVar;
        boolean z;
        boolean z2;
        tlb tlbVar = this.a;
        ulb ulbVar = tlbVar.f0;
        ValueAnimator valueAnimator = ulbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((a3aVar = ulbVar.E0) != null && (a3aVar.y.i || a3aVar.M)) || ulbVar.P0.y0 || (((zkbVar = ulbVar.C0) != null && zkbVar.s) || tlbVar.b0 || (((qedVar = ulbVar.W0) != null && (qedVar.G || qedVar.H)) || ulbVar.H())))) {
            return false;
        }
        boolean z3 = true;
        tlbVar.W = true;
        if (ulbVar.X) {
            if (Math.abs(ulbVar.r.a) >= bm.M(1.0f)) {
                if ((f2 > 0.0f && Math.abs(f2) > 2000.0f && Math.abs(f2) > Math.abs(f)) || ulbVar.L > 0.4f) {
                    ulbVar.p(true);
                } else {
                    ulbVar.c();
                }
            } else if (ulbVar.N0 != null && !ulbVar.M0 && ulbVar.P1 != -1) {
                if (Math.abs(f2) > 200.0f && (!ulbVar.N0.d.canScrollVertically(-1) || !ulbVar.L0)) {
                    if (!ulbVar.R1 && f2 < 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ulbVar.d(z2);
                } else {
                    if (!ulbVar.R1 && ulbVar.N0.getTranslationY() < ulbVar.N0.getPadding()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ulbVar.d(z);
                }
            }
            ulbVar.M0 = false;
            ulbVar.X = false;
            ulbVar.Y = false;
            if (z3 && (ilbVar = ulbVar.B0) != null) {
                ilbVar.a();
            }
            return z3;
        }
        z3 = false;
        ulbVar.M0 = false;
        ulbVar.X = false;
        ulbVar.Y = false;
        if (z3) {
            ilbVar.a();
        }
        return z3;
    }

    @Override
    public final boolean onScroll(android.view.MotionEvent r6, android.view.MotionEvent r7, float r8, float r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rlb.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        zkb zkbVar = this.a.f0.C0;
        if (zkbVar != null) {
            zu3 zu3Var = zkbVar.O;
            if (zu3Var != null) {
                zu3Var.run();
                zkbVar.O = null;
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        ulb ulbVar = this.a.f0;
        ulbVar.X = false;
        ulbVar.Y = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!ulbVar.I() || motionEvent.getY() >= ulbVar.N0.h()) {
            return false;
        }
        ulbVar.d(false);
        return true;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
