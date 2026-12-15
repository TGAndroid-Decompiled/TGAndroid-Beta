package defpackage;

import android.view.KeyEvent;
import java.util.ArrayList;
public final class rt8 implements psc {
    public final byte a;
    public final Object b;
    public final KeyEvent.Callback c;

    public rt8(KeyEvent.Callback callback, Object obj, byte b) {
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
                ut8 ut8Var = (ut8) callback;
                ArrayList arrayList = ut8Var.j1;
                if (((qu8) arrayList.get(i)).a == 0) {
                    ut8Var.D1.setTitle(ki6.M0(2131751308, null));
                    ut8Var.D1.requestLayout();
                } else if (((qu8) arrayList.get(i)).a == 14) {
                    ut8Var.D1.setTitle(ki6.M0(2131743363, null));
                    ut8Var.D1.requestLayout();
                } else if (((qu8) arrayList.get(i)).a == 40) {
                    ut8Var.D1.setTitle(ki6.M0(2131750796, null));
                    ut8Var.D1.requestLayout();
                } else if (((qu8) arrayList.get(i)).a == 28) {
                    ut8Var.D1.setTitle(ki6.M0(2131743808, null));
                    ut8Var.D1.requestLayout();
                }
                d();
                return;
            default:
                smb smbVar = (smb) this.b;
                imb imbVar = (imb) callback;
                hf8 currentPeerView = imbVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    df8 df8Var = imbVar.C0;
                    jmb jmbVar = (jmb) df8Var;
                    jmbVar.a(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer());
                    imbVar.F();
                    omb ombVar = smbVar.u0;
                    if (ombVar != null) {
                        if (i < 3) {
                            ombVar.i(false);
                            return;
                        } else if (i > imbVar.A0.b() - 4) {
                            smbVar.u0.i(true);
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
                ut8 ut8Var = (ut8) callback;
                ut8Var.w1 = i;
                if (i2 > 0) {
                    i3 = i + 1;
                } else {
                    i3 = i - 1;
                }
                ut8Var.x1 = i3;
                ut8Var.y1 = f;
                d();
                return;
            default:
                imb imbVar = (imb) callback;
                imbVar.J0 = i;
                if (i2 > 0) {
                    i4 = i + 1;
                } else {
                    i4 = i - 1;
                }
                imbVar.K0 = i4;
                imbVar.L0 = f;
                long j = ilc.h(imbVar.z0).n;
                int i5 = imbVar.J0;
                if (i5 >= 0 && (imbVar.y0 != null ? imbVar.x0 == j : !(i5 >= imbVar.B0.size() || ((Long) imbVar.B0.get(imbVar.J0)).longValue() != j))) {
                    ((jmb) imbVar.C0).d(1.0f - imbVar.L0);
                    return;
                }
                int i6 = imbVar.K0;
                if (i6 >= 0 && (imbVar.y0 != null ? imbVar.x0 == j : !(i6 >= imbVar.B0.size() || ((Long) imbVar.B0.get(imbVar.K0)).longValue() != j))) {
                    ((jmb) imbVar.C0).d(imbVar.L0);
                    return;
                }
                ((jmb) imbVar.C0).d(0.0f);
                return;
        }
    }

    @Override
    public final void c(int i) {
        switch (this.a) {
            case 0:
                return;
            default:
                imb imbVar = (imb) this.c;
                ((jmb) imbVar.C0).d.U();
                Runnable runnable = imbVar.H0;
                if (runnable != null && i == 0) {
                    runnable.run();
                    imbVar.H0 = null;
                }
                imbVar.G0 = i;
                smb smbVar = imbVar.S0;
                if (smbVar.o0.G0 == 1) {
                    bm.r(smbVar.b1);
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
        ut8 ut8Var = (ut8) this.c;
        qt8 qt8Var = ut8Var.n1;
        ArrayList arrayList = ut8Var.j1;
        int i = 0;
        while (true) {
            f = 0.0f;
            if (i >= qt8Var.getChildCount()) {
                break;
            }
            tt8 tt8Var = (tt8) qt8Var.getChildAt(i);
            if (!ut8Var.r1 || !(tt8Var.f instanceof it8)) {
                int i2 = tt8Var.a;
                l38 l38Var = tt8Var.e;
                if (i2 == ut8Var.w1) {
                    f = (-tt8Var.getMeasuredWidth()) * ut8Var.y1;
                    l38Var.setOffset(f);
                } else if (i2 == ut8Var.x1) {
                    f = ((-tt8Var.getMeasuredWidth()) * ut8Var.y1) + tt8Var.getMeasuredWidth();
                    l38Var.setOffset(f);
                } else {
                    l38Var.setOffset(tt8Var.getMeasuredWidth());
                }
            }
            if (tt8Var.f instanceof it8) {
                tt8Var.setTranslationX(-f);
                tt8Var.b.setTranslationX(f);
                tt8Var.c.setTranslationX(f);
            }
            i++;
        }
        int i3 = ut8Var.w1;
        if (i3 >= 0 && i3 < arrayList.size() && ((b2 = ((qu8) arrayList.get(ut8Var.w1)).a) == 0 || b2 == 14 || b2 == 28)) {
            z = true;
        } else {
            z = false;
        }
        int i4 = ut8Var.x1;
        if (i4 >= 0 && i4 < arrayList.size() && ((b = ((qu8) arrayList.get(ut8Var.x1)).a) == 0 || b == 14 || b == 28)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            if (z2) {
                ut8Var.l1 = 1.0f;
                float f2 = ut8Var.y1;
                if (f2 == 0.0f) {
                    f = 1.0f;
                } else {
                    f = f2;
                }
                ut8Var.k1 = f;
                ut8Var.m1 = true;
            } else {
                f = 1.0f - ut8Var.y1;
                ut8Var.k1 = f;
                ut8Var.l1 = f;
                ut8Var.m1 = true;
            }
        } else if (z2) {
            f = ut8Var.y1;
            ut8Var.k1 = f;
            ut8Var.l1 = f;
            ut8Var.m1 = false;
        } else {
            ut8Var.k1 = 0.0f;
            ut8Var.l1 = 0.0f;
            ut8Var.m1 = true;
        }
        int i5 = (int) ((1.0f - f) * 255.0f);
        if (i5 != ut8Var.A1) {
            ut8Var.A1 = i5;
            ut8Var.o1.invalidate();
            bm.f3(new il8(this, (byte) 15));
        }
    }

    private final void e(int i) {
    }
}
