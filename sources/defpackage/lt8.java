package defpackage;

import android.view.KeyEvent;
import java.util.ArrayList;
public final class lt8 implements dsc {
    public final byte a;
    public final Object b;
    public final KeyEvent.Callback c;

    public lt8(KeyEvent.Callback callback, Object obj, byte b) {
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
                ot8 ot8Var = (ot8) callback;
                ArrayList arrayList = ot8Var.j1;
                if (((ku8) arrayList.get(i)).a == 0) {
                    ot8Var.D1.setTitle(fi6.M0(2131751308, null));
                    ot8Var.D1.requestLayout();
                } else if (((ku8) arrayList.get(i)).a == 14) {
                    ot8Var.D1.setTitle(fi6.M0(2131743363, null));
                    ot8Var.D1.requestLayout();
                } else if (((ku8) arrayList.get(i)).a == 40) {
                    ot8Var.D1.setTitle(fi6.M0(2131750796, null));
                    ot8Var.D1.requestLayout();
                } else if (((ku8) arrayList.get(i)).a == 28) {
                    ot8Var.D1.setTitle(fi6.M0(2131743808, null));
                    ot8Var.D1.requestLayout();
                }
                d();
                return;
            default:
                gmb gmbVar = (gmb) this.b;
                wlb wlbVar = (wlb) callback;
                bf8 currentPeerView = wlbVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    xe8 xe8Var = wlbVar.C0;
                    xlb xlbVar = (xlb) xe8Var;
                    xlbVar.a(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer());
                    wlbVar.F();
                    cmb cmbVar = gmbVar.u0;
                    if (cmbVar != null) {
                        if (i < 3) {
                            cmbVar.i(false);
                            return;
                        } else if (i > wlbVar.A0.b() - 4) {
                            gmbVar.u0.i(true);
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
                ot8 ot8Var = (ot8) callback;
                ot8Var.w1 = i;
                if (i2 > 0) {
                    i3 = i + 1;
                } else {
                    i3 = i - 1;
                }
                ot8Var.x1 = i3;
                ot8Var.y1 = f;
                d();
                return;
            default:
                wlb wlbVar = (wlb) callback;
                wlbVar.J0 = i;
                if (i2 > 0) {
                    i4 = i + 1;
                } else {
                    i4 = i - 1;
                }
                wlbVar.K0 = i4;
                wlbVar.L0 = f;
                long j = wkc.h(wlbVar.z0).n;
                int i5 = wlbVar.J0;
                if (i5 >= 0 && (wlbVar.y0 != null ? wlbVar.x0 == j : !(i5 >= wlbVar.B0.size() || ((Long) wlbVar.B0.get(wlbVar.J0)).longValue() != j))) {
                    ((xlb) wlbVar.C0).d(1.0f - wlbVar.L0);
                    return;
                }
                int i6 = wlbVar.K0;
                if (i6 >= 0 && (wlbVar.y0 != null ? wlbVar.x0 == j : !(i6 >= wlbVar.B0.size() || ((Long) wlbVar.B0.get(wlbVar.K0)).longValue() != j))) {
                    ((xlb) wlbVar.C0).d(wlbVar.L0);
                    return;
                }
                ((xlb) wlbVar.C0).d(0.0f);
                return;
        }
    }

    @Override
    public final void c(int i) {
        switch (this.a) {
            case 0:
                return;
            default:
                wlb wlbVar = (wlb) this.c;
                ((xlb) wlbVar.C0).d.U();
                Runnable runnable = wlbVar.H0;
                if (runnable != null && i == 0) {
                    runnable.run();
                    wlbVar.H0 = null;
                }
                wlbVar.G0 = i;
                gmb gmbVar = wlbVar.S0;
                if (gmbVar.o0.G0 == 1) {
                    bm.r(gmbVar.b1);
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
        ot8 ot8Var = (ot8) this.c;
        kt8 kt8Var = ot8Var.n1;
        ArrayList arrayList = ot8Var.j1;
        int i = 0;
        while (true) {
            f = 0.0f;
            if (i >= kt8Var.getChildCount()) {
                break;
            }
            nt8 nt8Var = (nt8) kt8Var.getChildAt(i);
            if (!ot8Var.r1 || !(nt8Var.f instanceof ct8)) {
                int i2 = nt8Var.a;
                d38 d38Var = nt8Var.e;
                if (i2 == ot8Var.w1) {
                    f = (-nt8Var.getMeasuredWidth()) * ot8Var.y1;
                    d38Var.setOffset(f);
                } else if (i2 == ot8Var.x1) {
                    f = ((-nt8Var.getMeasuredWidth()) * ot8Var.y1) + nt8Var.getMeasuredWidth();
                    d38Var.setOffset(f);
                } else {
                    d38Var.setOffset(nt8Var.getMeasuredWidth());
                }
            }
            if (nt8Var.f instanceof ct8) {
                nt8Var.setTranslationX(-f);
                nt8Var.b.setTranslationX(f);
                nt8Var.c.setTranslationX(f);
            }
            i++;
        }
        int i3 = ot8Var.w1;
        if (i3 >= 0 && i3 < arrayList.size() && ((b2 = ((ku8) arrayList.get(ot8Var.w1)).a) == 0 || b2 == 14 || b2 == 28)) {
            z = true;
        } else {
            z = false;
        }
        int i4 = ot8Var.x1;
        if (i4 >= 0 && i4 < arrayList.size() && ((b = ((ku8) arrayList.get(ot8Var.x1)).a) == 0 || b == 14 || b == 28)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            if (z2) {
                ot8Var.l1 = 1.0f;
                float f2 = ot8Var.y1;
                if (f2 == 0.0f) {
                    f = 1.0f;
                } else {
                    f = f2;
                }
                ot8Var.k1 = f;
                ot8Var.m1 = true;
            } else {
                f = 1.0f - ot8Var.y1;
                ot8Var.k1 = f;
                ot8Var.l1 = f;
                ot8Var.m1 = true;
            }
        } else if (z2) {
            f = ot8Var.y1;
            ot8Var.k1 = f;
            ot8Var.l1 = f;
            ot8Var.m1 = false;
        } else {
            ot8Var.k1 = 0.0f;
            ot8Var.l1 = 0.0f;
            ot8Var.m1 = true;
        }
        int i5 = (int) ((1.0f - f) * 255.0f);
        if (i5 != ot8Var.A1) {
            ot8Var.A1 = i5;
            ot8Var.o1.invalidate();
            bm.f3(new dl8(this, (byte) 14));
        }
    }

    private final void e(int i) {
    }
}
