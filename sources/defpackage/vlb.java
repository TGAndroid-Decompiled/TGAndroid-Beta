package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class vlb implements GestureDetector.OnGestureListener {
    public final lmb a;

    public vlb(lmb lmbVar) {
        this.a = lmbVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        lmb lmbVar = this.a;
        lmbVar.j1 = false;
        if (lmbVar.v(lmbVar.s, motionEvent.getX(), motionEvent.getY(), false)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        lmb lmbVar = this.a;
        if (lmbVar.d0 != 0.0f && lmbVar.x1 == null && f2 < -1000.0f && !lmbVar.e0) {
            lmbVar.e0 = true;
            try {
                lmbVar.s.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            lmbVar.R();
        }
        if (lmbVar.i0 != 0.0f) {
            if (f2 < -1000.0f) {
                lmbVar.k(true);
            } else if (f2 > 1000.0f) {
                lmbVar.k(false);
            } else {
                if (lmbVar.x.f > 0.5f) {
                    z = true;
                } else {
                    z = false;
                }
                lmbVar.k(z);
            }
        }
        lmbVar.j1 = true;
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        o41 o41Var;
        lmb lmbVar = this.a;
        if (!lmbVar.n0) {
            return false;
        }
        if (lmbVar.p0) {
            lmbVar.d0 += f2;
            float M = nm.M(200.0f);
            if (lmbVar.d0 > M && !lmbVar.e0) {
                lmbVar.e0 = true;
                lmbVar.R();
                try {
                    lmbVar.s.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
            lmbVar.h0 = Utilities.i(lmbVar.d0 / M, 1.0f, 0.0f);
            if (lmbVar.r0.getCurrentPeerView() != null) {
                lmbVar.r0.getCurrentPeerView().invalidate();
            }
            if (lmbVar.d0 < 0.0f) {
                lmbVar.d0 = 0.0f;
                lmbVar.p0 = false;
            }
            return true;
        }
        if (lmbVar.g0) {
            float f4 = lmbVar.i0;
            if (f4 > lmbVar.x.c && f2 > 0.0f) {
                lmbVar.i0 = (0.05f * f2) + f4;
            } else {
                lmbVar.i0 = f4 + f2;
            }
            zlb zlbVar = lmbVar.s;
            o41 o41Var2 = o41.x;
            if (o41Var2 != null && o41Var2.h == zlbVar) {
                o41Var2.b();
            }
            if (lmbVar.r0.getCurrentPeerView() != null) {
                lmbVar.r0.getCurrentPeerView().invalidate();
            }
            lmbVar.w.invalidate();
            if (lmbVar.i0 < 0.0f) {
                lmbVar.i0 = 0.0f;
                lmbVar.g0 = false;
            }
            return true;
        }
        if (lmbVar.Z > 0.8f) {
            float f5 = -f2;
            if ((f5 > 0.0f && lmbVar.a0 > 0.0f) || (f5 < 0.0f && lmbVar.a0 < 0.0f)) {
                f3 = 0.3f;
                lmbVar.a0 -= f2 * f3;
                zlb zlbVar2 = lmbVar.s;
                o41Var = o41.x;
                if (o41Var != null && o41Var.h == zlbVar2) {
                    o41Var.b();
                }
                lmbVar.V();
                return true;
            }
        }
        f3 = 0.6f;
        lmbVar.a0 -= f2 * f3;
        zlb zlbVar22 = lmbVar.s;
        o41Var = o41.x;
        if (o41Var != null) {
            o41Var.b();
        }
        lmbVar.V();
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        tg8 currentPeerView;
        boolean z;
        lmb lmbVar = this.a;
        if (lmbVar.i0 == 0.0f && lmbVar.j0) {
            if (!lmbVar.y && !lmbVar.O0 && !lmbVar.p1 && !lmbVar.l1 && !lmbVar.m1) {
                tg8 x = lmbVar.x();
                if (x == null || !x.s1.f) {
                    if (motionEvent.getX() > lmbVar.w.getMeasuredWidth() * 0.33f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    tg8 currentPeerView2 = lmbVar.r0.getCurrentPeerView();
                    if (currentPeerView2 != null && !currentPeerView2.T0(z)) {
                        if (!lmbVar.r0.E(z)) {
                            if (z) {
                                lmbVar.o(true);
                                return false;
                            }
                            kmb kmbVar = lmbVar.D0;
                            if (kmbVar != null) {
                                kmbVar.loopBack();
                                return false;
                            }
                        } else {
                            bmb bmbVar = lmbVar.r0;
                            bmbVar.P0 = true;
                            bmbVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                            oca ocaVar = bmbVar.Q0;
                            nm.r(ocaVar);
                            nm.i3(ocaVar, 150L);
                            return false;
                        }
                    }
                }
            } else {
                bmb bmbVar2 = lmbVar.r0;
                if (bmbVar2 != null && (currentPeerView = bmbVar2.getCurrentPeerView()) != null) {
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
