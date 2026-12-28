package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class akb implements GestureDetector.OnGestureListener {
    public final qkb a;

    public akb(qkb qkbVar) {
        this.a = qkbVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        qkb qkbVar = this.a;
        qkbVar.j1 = false;
        if (qkbVar.v(qkbVar.s, motionEvent.getX(), motionEvent.getY(), false)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        qkb qkbVar = this.a;
        if (qkbVar.d0 != 0.0f && qkbVar.x1 == null && f2 < -1000.0f && !qkbVar.e0) {
            qkbVar.e0 = true;
            try {
                qkbVar.s.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            qkbVar.R();
        }
        if (qkbVar.i0 != 0.0f) {
            if (f2 < -1000.0f) {
                qkbVar.k(true);
            } else if (f2 > 1000.0f) {
                qkbVar.k(false);
            } else {
                if (qkbVar.x.f > 0.5f) {
                    z = true;
                } else {
                    z = false;
                }
                qkbVar.k(z);
            }
        }
        qkbVar.j1 = true;
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        n41 n41Var;
        qkb qkbVar = this.a;
        if (!qkbVar.n0) {
            return false;
        }
        if (qkbVar.p0) {
            qkbVar.d0 += f2;
            float M = nm.M(200.0f);
            if (qkbVar.d0 > M && !qkbVar.e0) {
                qkbVar.e0 = true;
                qkbVar.R();
                try {
                    qkbVar.s.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
            qkbVar.h0 = Utilities.i(qkbVar.d0 / M, 1.0f, 0.0f);
            if (qkbVar.r0.getCurrentPeerView() != null) {
                qkbVar.r0.getCurrentPeerView().invalidate();
            }
            if (qkbVar.d0 < 0.0f) {
                qkbVar.d0 = 0.0f;
                qkbVar.p0 = false;
            }
            return true;
        }
        if (qkbVar.g0) {
            float f4 = qkbVar.i0;
            if (f4 > qkbVar.x.c && f2 > 0.0f) {
                qkbVar.i0 = (0.05f * f2) + f4;
            } else {
                qkbVar.i0 = f4 + f2;
            }
            ekb ekbVar = qkbVar.s;
            n41 n41Var2 = n41.x;
            if (n41Var2 != null && n41Var2.h == ekbVar) {
                n41Var2.b();
            }
            if (qkbVar.r0.getCurrentPeerView() != null) {
                qkbVar.r0.getCurrentPeerView().invalidate();
            }
            qkbVar.w.invalidate();
            if (qkbVar.i0 < 0.0f) {
                qkbVar.i0 = 0.0f;
                qkbVar.g0 = false;
            }
            return true;
        }
        if (qkbVar.Z > 0.8f) {
            float f5 = -f2;
            if ((f5 > 0.0f && qkbVar.a0 > 0.0f) || (f5 < 0.0f && qkbVar.a0 < 0.0f)) {
                f3 = 0.3f;
                qkbVar.a0 -= f2 * f3;
                ekb ekbVar2 = qkbVar.s;
                n41Var = n41.x;
                if (n41Var != null && n41Var.h == ekbVar2) {
                    n41Var.b();
                }
                qkbVar.V();
                return true;
            }
        }
        f3 = 0.6f;
        qkbVar.a0 -= f2 * f3;
        ekb ekbVar22 = qkbVar.s;
        n41Var = n41.x;
        if (n41Var != null) {
            n41Var.b();
        }
        qkbVar.V();
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        bf8 currentPeerView;
        boolean z;
        qkb qkbVar = this.a;
        if (qkbVar.i0 == 0.0f && qkbVar.j0) {
            if (!qkbVar.y && !qkbVar.O0 && !qkbVar.p1 && !qkbVar.l1 && !qkbVar.m1) {
                bf8 x = qkbVar.x();
                if (x == null || !x.s1.f) {
                    if (motionEvent.getX() > qkbVar.w.getMeasuredWidth() * 0.33f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    bf8 currentPeerView2 = qkbVar.r0.getCurrentPeerView();
                    if (currentPeerView2 != null && !currentPeerView2.T0(z)) {
                        if (!qkbVar.r0.E(z)) {
                            if (z) {
                                qkbVar.o(true);
                                return false;
                            }
                            pkb pkbVar = qkbVar.D0;
                            if (pkbVar != null) {
                                pkbVar.loopBack();
                                return false;
                            }
                        } else {
                            gkb gkbVar = qkbVar.r0;
                            gkbVar.P0 = true;
                            gkbVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                            uaa uaaVar = gkbVar.Q0;
                            nm.r(uaaVar);
                            nm.i3(uaaVar, 150L);
                            return false;
                        }
                    }
                }
            } else {
                gkb gkbVar2 = qkbVar.r0;
                if (gkbVar2 != null && (currentPeerView = gkbVar2.getCurrentPeerView()) != null) {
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
