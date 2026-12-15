package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;
public final class cmb implements GestureDetector.OnGestureListener {
    public final smb a;

    public cmb(smb smbVar) {
        this.a = smbVar;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        smb smbVar = this.a;
        smbVar.g1 = false;
        if (smbVar.v(smbVar.s, motionEvent.getX(), motionEvent.getY(), false)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        smb smbVar = this.a;
        if (smbVar.a0 != 0.0f && smbVar.u1 == null && f2 < -1000.0f && !smbVar.b0) {
            smbVar.b0 = true;
            try {
                smbVar.s.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            smbVar.R();
        }
        if (smbVar.f0 != 0.0f) {
            if (f2 < -1000.0f) {
                smbVar.k(true);
            } else if (f2 > 1000.0f) {
                smbVar.k(false);
            } else {
                if (smbVar.x.f > 0.5f) {
                    z = true;
                } else {
                    z = false;
                }
                smbVar.k(z);
            }
        }
        smbVar.g1 = true;
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        e41 e41Var;
        smb smbVar = this.a;
        if (!smbVar.k0) {
            return false;
        }
        if (smbVar.m0) {
            smbVar.a0 += f2;
            float M = bm.M(200.0f);
            if (smbVar.a0 > M && !smbVar.b0) {
                smbVar.b0 = true;
                smbVar.R();
                try {
                    smbVar.s.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
            smbVar.e0 = Utilities.i(smbVar.a0 / M, 1.0f, 0.0f);
            if (smbVar.o0.getCurrentPeerView() != null) {
                smbVar.o0.getCurrentPeerView().invalidate();
            }
            if (smbVar.a0 < 0.0f) {
                smbVar.a0 = 0.0f;
                smbVar.m0 = false;
            }
            return true;
        }
        if (smbVar.d0) {
            float f4 = smbVar.f0;
            if (f4 > smbVar.x.c && f2 > 0.0f) {
                smbVar.f0 = (0.05f * f2) + f4;
            } else {
                smbVar.f0 = f4 + f2;
            }
            gmb gmbVar = smbVar.s;
            e41 e41Var2 = e41.x;
            if (e41Var2 != null && e41Var2.h == gmbVar) {
                e41Var2.b();
            }
            if (smbVar.o0.getCurrentPeerView() != null) {
                smbVar.o0.getCurrentPeerView().invalidate();
            }
            smbVar.w.invalidate();
            if (smbVar.f0 < 0.0f) {
                smbVar.f0 = 0.0f;
                smbVar.d0 = false;
            }
            return true;
        }
        if (smbVar.W > 0.8f) {
            float f5 = -f2;
            if ((f5 > 0.0f && smbVar.X > 0.0f) || (f5 < 0.0f && smbVar.X < 0.0f)) {
                f3 = 0.3f;
                smbVar.X -= f2 * f3;
                gmb gmbVar2 = smbVar.s;
                e41Var = e41.x;
                if (e41Var != null && e41Var.h == gmbVar2) {
                    e41Var.b();
                }
                smbVar.V();
                return true;
            }
        }
        f3 = 0.6f;
        smbVar.X -= f2 * f3;
        gmb gmbVar22 = smbVar.s;
        e41Var = e41.x;
        if (e41Var != null) {
            e41Var.b();
        }
        smbVar.V();
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        hf8 currentPeerView;
        boolean z;
        smb smbVar = this.a;
        if (smbVar.f0 == 0.0f && smbVar.g0) {
            if (!smbVar.y && !smbVar.L0 && !smbVar.m1 && !smbVar.i1 && !smbVar.j1) {
                hf8 w = smbVar.w();
                if (w == null || !w.p1.f) {
                    if (motionEvent.getX() > smbVar.w.getMeasuredWidth() * 0.33f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    hf8 currentPeerView2 = smbVar.o0.getCurrentPeerView();
                    if (currentPeerView2 != null && !currentPeerView2.T0(z)) {
                        if (!smbVar.o0.E(z)) {
                            if (z) {
                                smbVar.o(true);
                                return false;
                            }
                            rmb rmbVar = smbVar.A0;
                            if (rmbVar != null) {
                                rmbVar.loopBack();
                                return false;
                            }
                        } else {
                            imb imbVar = smbVar.o0;
                            imbVar.M0 = true;
                            imbVar.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                            dua duaVar = imbVar.N0;
                            bm.r(duaVar);
                            bm.g3(duaVar, 150L);
                            return false;
                        }
                    }
                }
            } else {
                imb imbVar2 = smbVar.o0;
                if (imbVar2 != null && (currentPeerView = imbVar2.getCurrentPeerView()) != null) {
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
