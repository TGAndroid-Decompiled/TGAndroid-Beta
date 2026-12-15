package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class amb implements GestureDetector.OnGestureListener {
    public final qmb a;

    public amb(qmb qmbVar) {
        this.a = qmbVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        qmb qmbVar = this.a;
        qmbVar.g1 = false;
        if (qmbVar.v(qmbVar.s, motionEvent.getX(), motionEvent.getY(), false)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        qmb qmbVar = this.a;
        if (qmbVar.a0 != 0.0f && qmbVar.u1 == null && f2 < -1000.0f && !qmbVar.b0) {
            qmbVar.b0 = true;
            try {
                qmbVar.s.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            qmbVar.R();
        }
        if (qmbVar.f0 != 0.0f) {
            if (f2 < -1000.0f) {
                qmbVar.k(true);
            } else if (f2 > 1000.0f) {
                qmbVar.k(false);
            } else {
                if (qmbVar.x.f > 0.5f) {
                    z = true;
                } else {
                    z = false;
                }
                qmbVar.k(z);
            }
        }
        qmbVar.g1 = true;
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        e41 e41Var;
        qmb qmbVar = this.a;
        if (!qmbVar.k0) {
            return false;
        }
        if (qmbVar.m0) {
            qmbVar.a0 += f2;
            float M = bm.M(200.0f);
            if (qmbVar.a0 > M && !qmbVar.b0) {
                qmbVar.b0 = true;
                qmbVar.R();
                try {
                    qmbVar.s.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
            qmbVar.e0 = Utilities.i(qmbVar.a0 / M, 1.0f, 0.0f);
            if (qmbVar.o0.getCurrentPeerView() != null) {
                qmbVar.o0.getCurrentPeerView().invalidate();
            }
            if (qmbVar.a0 < 0.0f) {
                qmbVar.a0 = 0.0f;
                qmbVar.m0 = false;
            }
            return true;
        }
        if (qmbVar.d0) {
            float f4 = qmbVar.f0;
            if (f4 > qmbVar.x.c && f2 > 0.0f) {
                qmbVar.f0 = (0.05f * f2) + f4;
            } else {
                qmbVar.f0 = f4 + f2;
            }
            emb embVar = qmbVar.s;
            e41 e41Var2 = e41.x;
            if (e41Var2 != null && e41Var2.h == embVar) {
                e41Var2.b();
            }
            if (qmbVar.o0.getCurrentPeerView() != null) {
                qmbVar.o0.getCurrentPeerView().invalidate();
            }
            qmbVar.w.invalidate();
            if (qmbVar.f0 < 0.0f) {
                qmbVar.f0 = 0.0f;
                qmbVar.d0 = false;
            }
            return true;
        }
        if (qmbVar.W > 0.8f) {
            float f5 = -f2;
            if ((f5 > 0.0f && qmbVar.X > 0.0f) || (f5 < 0.0f && qmbVar.X < 0.0f)) {
                f3 = 0.3f;
                qmbVar.X -= f2 * f3;
                emb embVar2 = qmbVar.s;
                e41Var = e41.x;
                if (e41Var != null && e41Var.h == embVar2) {
                    e41Var.b();
                }
                qmbVar.V();
                return true;
            }
        }
        f3 = 0.6f;
        qmbVar.X -= f2 * f3;
        emb embVar22 = qmbVar.s;
        e41Var = e41.x;
        if (e41Var != null) {
            e41Var.b();
        }
        qmbVar.V();
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        ff8 currentPeerView;
        boolean z;
        qmb qmbVar = this.a;
        if (qmbVar.f0 == 0.0f && qmbVar.g0) {
            if (!qmbVar.y && !qmbVar.L0 && !qmbVar.m1 && !qmbVar.i1 && !qmbVar.j1) {
                ff8 w = qmbVar.w();
                if (w == null || !w.p1.f) {
                    if (motionEvent.getX() > qmbVar.w.getMeasuredWidth() * 0.33f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ff8 currentPeerView2 = qmbVar.o0.getCurrentPeerView();
                    if (currentPeerView2 != null && !currentPeerView2.T0(z)) {
                        if (!qmbVar.o0.E(z)) {
                            if (z) {
                                qmbVar.o(true);
                                return false;
                            }
                            pmb pmbVar = qmbVar.A0;
                            if (pmbVar != null) {
                                pmbVar.loopBack();
                                return false;
                            }
                        } else {
                            gmb gmbVar = qmbVar.o0;
                            gmbVar.M0 = true;
                            gmbVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                            bua buaVar = gmbVar.N0;
                            bm.r(buaVar);
                            bm.g3(buaVar, 150L);
                            return false;
                        }
                    }
                }
            } else {
                gmb gmbVar2 = qmbVar.o0;
                if (gmbVar2 != null && (currentPeerView = gmbVar2.getCurrentPeerView()) != null) {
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
