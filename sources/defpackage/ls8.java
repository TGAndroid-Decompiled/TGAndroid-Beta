package defpackage;

import android.view.KeyEvent;
import java.util.ArrayList;
public final class ls8 implements kqc {
    public final byte a;
    public final Object b;
    public final KeyEvent.Callback c;

    public ls8(KeyEvent.Callback callback, Object obj, byte b) {
        this.a = b;
        this.c = callback;
        this.b = obj;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        KeyEvent.Callback callback = this.c;
        switch (b) {
            case 0:
                os8 os8Var = (os8) callback;
                ArrayList arrayList = os8Var.j1;
                if (((kt8) arrayList.get(i)).a == 0) {
                    os8Var.D1.setTitle(jh6.M0(2131751308, null));
                    os8Var.D1.requestLayout();
                } else if (((kt8) arrayList.get(i)).a == 14) {
                    os8Var.D1.setTitle(jh6.M0(2131743379, null));
                    os8Var.D1.requestLayout();
                } else if (((kt8) arrayList.get(i)).a == 40) {
                    os8Var.D1.setTitle(jh6.M0(2131750796, null));
                    os8Var.D1.requestLayout();
                } else if (((kt8) arrayList.get(i)).a == 28) {
                    os8Var.D1.setTitle(jh6.M0(2131743824, null));
                    os8Var.D1.requestLayout();
                }
                d();
                return;
            default:
                ukb ukbVar = (ukb) this.b;
                kkb kkbVar = (kkb) callback;
                zd8 currentPeerView = kkbVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    vd8 vd8Var = kkbVar.C0;
                    lkb lkbVar = (lkb) vd8Var;
                    lkbVar.a(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer());
                    kkbVar.F();
                    qkb qkbVar = ukbVar.u0;
                    if (qkbVar != null) {
                        if (i < 3) {
                            qkbVar.h(false);
                            return;
                        } else if (i > kkbVar.A0.b() - 4) {
                            ukbVar.u0.h(true);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        int i3;
        int i4;
        byte b = this.a;
        KeyEvent.Callback callback = this.c;
        switch (b) {
            case 0:
                hy0 hy0Var = (hy0) this.b;
                hy0Var.b = f;
                hy0Var.c = i;
                hy0Var.invalidate();
                os8 os8Var = (os8) callback;
                os8Var.w1 = i;
                if (i2 > 0) {
                    i3 = i + 1;
                } else {
                    i3 = i - 1;
                }
                os8Var.x1 = i3;
                os8Var.y1 = f;
                d();
                return;
            default:
                kkb kkbVar = (kkb) callback;
                kkbVar.J0 = i;
                if (i2 > 0) {
                    i4 = i + 1;
                } else {
                    i4 = i - 1;
                }
                kkbVar.K0 = i4;
                kkbVar.L0 = f;
                long j = djc.h(kkbVar.z0).n;
                int i5 = kkbVar.J0;
                if (i5 >= 0 && (kkbVar.y0 != null ? kkbVar.x0 == j : !(i5 >= kkbVar.B0.size() || ((Long) kkbVar.B0.get(kkbVar.J0)).longValue() != j))) {
                    ((lkb) kkbVar.C0).d(1.0f - kkbVar.L0);
                    return;
                }
                int i6 = kkbVar.K0;
                if (i6 >= 0 && (kkbVar.y0 != null ? kkbVar.x0 == j : !(i6 >= kkbVar.B0.size() || ((Long) kkbVar.B0.get(kkbVar.K0)).longValue() != j))) {
                    ((lkb) kkbVar.C0).d(kkbVar.L0);
                    return;
                }
                ((lkb) kkbVar.C0).d(0.0f);
                return;
        }
    }

    @Override
    public final void c(int i) {
        switch (this.a) {
            case 0:
                return;
            default:
                kkb kkbVar = (kkb) this.c;
                ((lkb) kkbVar.C0).d.U();
                Runnable runnable = kkbVar.H0;
                if (runnable != null && i == 0) {
                    runnable.run();
                    kkbVar.H0 = null;
                }
                kkbVar.G0 = i;
                ukb ukbVar = kkbVar.S0;
                if (ukbVar.o0.G0 == 1) {
                    am.r(ukbVar.b1);
                    return;
                }
                return;
        }
    }

    public final void d() {
        float f;
        boolean z;
        boolean z2;
        byte b;
        byte b2;
        os8 os8Var = (os8) this.c;
        ks8 ks8Var = os8Var.n1;
        ArrayList arrayList = os8Var.j1;
        int i = 0;
        while (true) {
            f = 0.0f;
            if (i >= ks8Var.getChildCount()) {
                break;
            }
            ns8 ns8Var = (ns8) ks8Var.getChildAt(i);
            if (!os8Var.r1 || !(ns8Var.f instanceof cs8)) {
                int i2 = ns8Var.a;
                c28 c28Var = ns8Var.e;
                if (i2 == os8Var.w1) {
                    f = (-ns8Var.getMeasuredWidth()) * os8Var.y1;
                    c28Var.setOffset(f);
                } else if (i2 == os8Var.x1) {
                    f = ((-ns8Var.getMeasuredWidth()) * os8Var.y1) + ns8Var.getMeasuredWidth();
                    c28Var.setOffset(f);
                } else {
                    c28Var.setOffset(ns8Var.getMeasuredWidth());
                }
            }
            if (ns8Var.f instanceof cs8) {
                ns8Var.setTranslationX(-f);
                ns8Var.b.setTranslationX(f);
                ns8Var.c.setTranslationX(f);
            }
            i++;
        }
        int i3 = os8Var.w1;
        if (i3 >= 0 && i3 < arrayList.size() && ((b2 = ((kt8) arrayList.get(os8Var.w1)).a) == 0 || b2 == 14 || b2 == 28)) {
            z = true;
        } else {
            z = false;
        }
        int i4 = os8Var.x1;
        if (i4 >= 0 && i4 < arrayList.size() && ((b = ((kt8) arrayList.get(os8Var.x1)).a) == 0 || b == 14 || b == 28)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            if (z2) {
                os8Var.l1 = 1.0f;
                float f2 = os8Var.y1;
                if (f2 == 0.0f) {
                    f = 1.0f;
                } else {
                    f = f2;
                }
                os8Var.k1 = f;
                os8Var.m1 = true;
            } else {
                f = 1.0f - os8Var.y1;
                os8Var.k1 = f;
                os8Var.l1 = f;
                os8Var.m1 = true;
            }
        } else if (z2) {
            f = os8Var.y1;
            os8Var.k1 = f;
            os8Var.l1 = f;
            os8Var.m1 = false;
        } else {
            os8Var.k1 = 0.0f;
            os8Var.l1 = 0.0f;
            os8Var.m1 = true;
        }
        int i5 = (int) ((1.0f - f) * 255.0f);
        if (i5 != os8Var.A1) {
            os8Var.A1 = i5;
            os8Var.o1.invalidate();
            am.f3(new ok8(this, (byte) 12));
        }
    }

    private final void e(int i) {
    }
}
