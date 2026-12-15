package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class qlb implements GestureDetector.OnGestureListener {
    public final gmb a;

    public qlb(gmb gmbVar) {
        this.a = gmbVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        gmb gmbVar = this.a;
        gmbVar.g1 = false;
        if (gmbVar.v(gmbVar.s, motionEvent.getX(), motionEvent.getY(), false)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        gmb gmbVar = this.a;
        if (gmbVar.a0 != 0.0f && gmbVar.u1 == null && f2 < -1000.0f && !gmbVar.b0) {
            gmbVar.b0 = true;
            try {
                gmbVar.s.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            gmbVar.R();
        }
        if (gmbVar.f0 != 0.0f) {
            if (f2 < -1000.0f) {
                gmbVar.k(true);
            } else if (f2 > 1000.0f) {
                gmbVar.k(false);
            } else {
                if (gmbVar.x.f > 0.5f) {
                    z = true;
                } else {
                    z = false;
                }
                gmbVar.k(z);
            }
        }
        gmbVar.g1 = true;
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        e41 e41Var;
        gmb gmbVar = this.a;
        if (!gmbVar.k0) {
            return false;
        }
        if (gmbVar.m0) {
            gmbVar.a0 += f2;
            float M = bm.M(200.0f);
            if (gmbVar.a0 > M && !gmbVar.b0) {
                gmbVar.b0 = true;
                gmbVar.R();
                try {
                    gmbVar.s.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
            gmbVar.e0 = Utilities.i(gmbVar.a0 / M, 1.0f, 0.0f);
            if (gmbVar.o0.getCurrentPeerView() != null) {
                gmbVar.o0.getCurrentPeerView().invalidate();
            }
            if (gmbVar.a0 < 0.0f) {
                gmbVar.a0 = 0.0f;
                gmbVar.m0 = false;
            }
            return true;
        }
        if (gmbVar.d0) {
            float f4 = gmbVar.f0;
            if (f4 > gmbVar.x.c && f2 > 0.0f) {
                gmbVar.f0 = (0.05f * f2) + f4;
            } else {
                gmbVar.f0 = f4 + f2;
            }
            ulb ulbVar = gmbVar.s;
            e41 e41Var2 = e41.x;
            if (e41Var2 != null && e41Var2.h == ulbVar) {
                e41Var2.b();
            }
            if (gmbVar.o0.getCurrentPeerView() != null) {
                gmbVar.o0.getCurrentPeerView().invalidate();
            }
            gmbVar.w.invalidate();
            if (gmbVar.f0 < 0.0f) {
                gmbVar.f0 = 0.0f;
                gmbVar.d0 = false;
            }
            return true;
        }
        if (gmbVar.W > 0.8f) {
            float f5 = -f2;
            if ((f5 > 0.0f && gmbVar.X > 0.0f) || (f5 < 0.0f && gmbVar.X < 0.0f)) {
                f3 = 0.3f;
                gmbVar.X -= f2 * f3;
                ulb ulbVar2 = gmbVar.s;
                e41Var = e41.x;
                if (e41Var != null && e41Var.h == ulbVar2) {
                    e41Var.b();
                }
                gmbVar.V();
                return true;
            }
        }
        f3 = 0.6f;
        gmbVar.X -= f2 * f3;
        ulb ulbVar22 = gmbVar.s;
        e41Var = e41.x;
        if (e41Var != null) {
            e41Var.b();
        }
        gmbVar.V();
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        bf8 currentPeerView;
        boolean z;
        gmb gmbVar = this.a;
        if (gmbVar.f0 == 0.0f && gmbVar.g0) {
            if (!gmbVar.y && !gmbVar.L0 && !gmbVar.m1 && !gmbVar.i1 && !gmbVar.j1) {
                bf8 w = gmbVar.w();
                if (w == null || !w.p1.f) {
                    if (motionEvent.getX() > gmbVar.w.getMeasuredWidth() * 0.33f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    bf8 currentPeerView2 = gmbVar.o0.getCurrentPeerView();
                    if (currentPeerView2 != null && !currentPeerView2.T0(z)) {
                        if (!gmbVar.o0.E(z)) {
                            if (z) {
                                gmbVar.o(true);
                                return false;
                            }
                            fmb fmbVar = gmbVar.A0;
                            if (fmbVar != null) {
                                fmbVar.loopBack();
                                return false;
                            }
                        } else {
                            wlb wlbVar = gmbVar.o0;
                            wlbVar.M0 = true;
                            wlbVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                            xta xtaVar = wlbVar.N0;
                            bm.r(xtaVar);
                            bm.g3(xtaVar, 150L);
                            return false;
                        }
                    }
                }
            } else {
                wlb wlbVar2 = gmbVar.o0;
                if (wlbVar2 != null && (currentPeerView = wlbVar2.getCurrentPeerView()) != null) {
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
