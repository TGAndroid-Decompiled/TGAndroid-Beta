package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class rhb implements GestureDetector.OnGestureListener {
    public final hib a;

    public rhb(hib hibVar) {
        this.a = hibVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        hib hibVar = this.a;
        hibVar.g1 = false;
        if (hibVar.v(hibVar.s, motionEvent.getX(), motionEvent.getY(), false)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        hib hibVar = this.a;
        if (hibVar.a0 != 0.0f && hibVar.u1 == null && f2 < -1000.0f && !hibVar.b0) {
            hibVar.b0 = true;
            try {
                hibVar.s.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            hibVar.R();
        }
        if (hibVar.f0 != 0.0f) {
            if (f2 < -1000.0f) {
                hibVar.k(true);
            } else if (f2 > 1000.0f) {
                hibVar.k(false);
            } else {
                if (hibVar.x.f > 0.5f) {
                    z = true;
                } else {
                    z = false;
                }
                hibVar.k(z);
            }
        }
        hibVar.g1 = true;
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        u31 u31Var;
        hib hibVar = this.a;
        if (!hibVar.k0) {
            return false;
        }
        if (hibVar.m0) {
            hibVar.a0 += f2;
            float M = pl.M(200.0f);
            if (hibVar.a0 > M && !hibVar.b0) {
                hibVar.b0 = true;
                hibVar.R();
                try {
                    hibVar.s.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
            hibVar.e0 = Utilities.i(hibVar.a0 / M, 1.0f, 0.0f);
            if (hibVar.o0.getCurrentPeerView() != null) {
                hibVar.o0.getCurrentPeerView().invalidate();
            }
            if (hibVar.a0 < 0.0f) {
                hibVar.a0 = 0.0f;
                hibVar.m0 = false;
            }
            return true;
        }
        if (hibVar.d0) {
            float f4 = hibVar.f0;
            if (f4 > hibVar.x.c && f2 > 0.0f) {
                hibVar.f0 = (0.05f * f2) + f4;
            } else {
                hibVar.f0 = f4 + f2;
            }
            vhb vhbVar = hibVar.s;
            u31 u31Var2 = u31.x;
            if (u31Var2 != null && u31Var2.h == vhbVar) {
                u31Var2.b();
            }
            if (hibVar.o0.getCurrentPeerView() != null) {
                hibVar.o0.getCurrentPeerView().invalidate();
            }
            hibVar.w.invalidate();
            if (hibVar.f0 < 0.0f) {
                hibVar.f0 = 0.0f;
                hibVar.d0 = false;
            }
            return true;
        }
        if (hibVar.W > 0.8f) {
            float f5 = -f2;
            if ((f5 > 0.0f && hibVar.X > 0.0f) || (f5 < 0.0f && hibVar.X < 0.0f)) {
                f3 = 0.3f;
                hibVar.X -= f2 * f3;
                vhb vhbVar2 = hibVar.s;
                u31Var = u31.x;
                if (u31Var != null && u31Var.h == vhbVar2) {
                    u31Var.b();
                }
                hibVar.V();
                return true;
            }
        }
        f3 = 0.6f;
        hibVar.X -= f2 * f3;
        vhb vhbVar22 = hibVar.s;
        u31Var = u31.x;
        if (u31Var != null) {
            u31Var.b();
        }
        hibVar.V();
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        ob8 currentPeerView;
        boolean z;
        hib hibVar = this.a;
        if (hibVar.f0 == 0.0f && hibVar.g0) {
            if (!hibVar.y && !hibVar.L0 && !hibVar.m1 && !hibVar.i1 && !hibVar.j1) {
                ob8 x = hibVar.x();
                if (x == null || !x.I1.f) {
                    if (motionEvent.getX() > hibVar.w.getMeasuredWidth() * 0.33f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ob8 currentPeerView2 = hibVar.o0.getCurrentPeerView();
                    if (currentPeerView2 != null && !currentPeerView2.b1(z)) {
                        if (!hibVar.o0.E(z)) {
                            if (z) {
                                hibVar.o(true);
                                return false;
                            }
                            gib gibVar = hibVar.A0;
                            if (gibVar != null) {
                                gibVar.loopBack();
                                return false;
                            }
                        } else {
                            xhb xhbVar = hibVar.o0;
                            xhbVar.M0 = true;
                            xhbVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                            ppa ppaVar = xhbVar.N0;
                            pl.r(ppaVar);
                            pl.f3(ppaVar, 150L);
                            return false;
                        }
                    }
                }
            } else {
                xhb xhbVar2 = hibVar.o0;
                if (xhbVar2 != null && (currentPeerView = xhbVar2.getCurrentPeerView()) != null) {
                    currentPeerView.k0();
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
