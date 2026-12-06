package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class njb implements GestureDetector.OnGestureListener {
    public final dkb a;

    public njb(dkb dkbVar) {
        this.a = dkbVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        dkb dkbVar = this.a;
        dkbVar.g1 = false;
        if (dkbVar.v(dkbVar.s, motionEvent.getX(), motionEvent.getY(), false)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        dkb dkbVar = this.a;
        if (dkbVar.a0 != 0.0f && dkbVar.u1 == null && f2 < -1000.0f && !dkbVar.b0) {
            dkbVar.b0 = true;
            try {
                dkbVar.s.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            dkbVar.R();
        }
        if (dkbVar.f0 != 0.0f) {
            if (f2 < -1000.0f) {
                dkbVar.k(true);
            } else if (f2 > 1000.0f) {
                dkbVar.k(false);
            } else {
                if (dkbVar.x.f > 0.5f) {
                    z = true;
                } else {
                    z = false;
                }
                dkbVar.k(z);
            }
        }
        dkbVar.g1 = true;
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        z31 z31Var;
        dkb dkbVar = this.a;
        if (!dkbVar.k0) {
            return false;
        }
        if (dkbVar.m0) {
            dkbVar.a0 += f2;
            float M = ul.M(200.0f);
            if (dkbVar.a0 > M && !dkbVar.b0) {
                dkbVar.b0 = true;
                dkbVar.R();
                try {
                    dkbVar.s.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
            dkbVar.e0 = Utilities.i(dkbVar.a0 / M, 1.0f, 0.0f);
            if (dkbVar.o0.getCurrentPeerView() != null) {
                dkbVar.o0.getCurrentPeerView().invalidate();
            }
            if (dkbVar.a0 < 0.0f) {
                dkbVar.a0 = 0.0f;
                dkbVar.m0 = false;
            }
            return true;
        }
        if (dkbVar.d0) {
            float f4 = dkbVar.f0;
            if (f4 > dkbVar.x.c && f2 > 0.0f) {
                dkbVar.f0 = (0.05f * f2) + f4;
            } else {
                dkbVar.f0 = f4 + f2;
            }
            rjb rjbVar = dkbVar.s;
            z31 z31Var2 = z31.x;
            if (z31Var2 != null && z31Var2.h == rjbVar) {
                z31Var2.b();
            }
            if (dkbVar.o0.getCurrentPeerView() != null) {
                dkbVar.o0.getCurrentPeerView().invalidate();
            }
            dkbVar.w.invalidate();
            if (dkbVar.f0 < 0.0f) {
                dkbVar.f0 = 0.0f;
                dkbVar.d0 = false;
            }
            return true;
        }
        if (dkbVar.W > 0.8f) {
            float f5 = -f2;
            if ((f5 > 0.0f && dkbVar.X > 0.0f) || (f5 < 0.0f && dkbVar.X < 0.0f)) {
                f3 = 0.3f;
                dkbVar.X -= f2 * f3;
                rjb rjbVar2 = dkbVar.s;
                z31Var = z31.x;
                if (z31Var != null && z31Var.h == rjbVar2) {
                    z31Var.b();
                }
                dkbVar.V();
                return true;
            }
        }
        f3 = 0.6f;
        dkbVar.X -= f2 * f3;
        rjb rjbVar22 = dkbVar.s;
        z31Var = z31.x;
        if (z31Var != null) {
            z31Var.b();
        }
        dkbVar.V();
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        dd8 currentPeerView;
        boolean z;
        dkb dkbVar = this.a;
        if (dkbVar.f0 == 0.0f && dkbVar.g0) {
            if (!dkbVar.y && !dkbVar.L0 && !dkbVar.m1 && !dkbVar.i1 && !dkbVar.j1) {
                dd8 w = dkbVar.w();
                if (w == null || !w.o1.f) {
                    if (motionEvent.getX() > dkbVar.w.getMeasuredWidth() * 0.33f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    dd8 currentPeerView2 = dkbVar.o0.getCurrentPeerView();
                    if (currentPeerView2 != null && !currentPeerView2.T0(z)) {
                        if (!dkbVar.o0.E(z)) {
                            if (z) {
                                dkbVar.o(true);
                                return false;
                            }
                            ckb ckbVar = dkbVar.A0;
                            if (ckbVar != null) {
                                ckbVar.loopBack();
                                return false;
                            }
                        } else {
                            tjb tjbVar = dkbVar.o0;
                            tjbVar.M0 = true;
                            tjbVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                            jra jraVar = tjbVar.N0;
                            ul.r(jraVar);
                            ul.f3(jraVar, 150L);
                            return false;
                        }
                    }
                }
            } else {
                tjb tjbVar2 = dkbVar.o0;
                if (tjbVar2 != null && (currentPeerView = tjbVar2.getCurrentPeerView()) != null) {
                    currentPeerView.c0();
                }
            }
        }
        return false;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
