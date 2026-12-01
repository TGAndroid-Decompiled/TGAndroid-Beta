package defpackage;

import android.view.KeyEvent;
import java.util.ArrayList;
public final class hp8 implements cnc {
    public final byte a;
    public final Object b;
    public final KeyEvent.Callback c;

    public hp8(KeyEvent.Callback callback, Object obj, byte b) {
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
                kp8 kp8Var = (kp8) callback;
                ArrayList arrayList = kp8Var.j1;
                if (((gq8) arrayList.get(i)).a == 0) {
                    kp8Var.D1.setTitle(ue6.M0(2131751306, null));
                    kp8Var.D1.requestLayout();
                } else if (((gq8) arrayList.get(i)).a == 14) {
                    kp8Var.D1.setTitle(ue6.M0(2131743452, null));
                    kp8Var.D1.requestLayout();
                } else if (((gq8) arrayList.get(i)).a == 40) {
                    kp8Var.D1.setTitle(ue6.M0(2131750794, null));
                    kp8Var.D1.requestLayout();
                } else if (((gq8) arrayList.get(i)).a == 28) {
                    kp8Var.D1.setTitle(ue6.M0(2131743897, null));
                    kp8Var.D1.requestLayout();
                }
                d();
                return;
            default:
                khb khbVar = (khb) this.b;
                ahb ahbVar = (ahb) callback;
                ua8 currentPeerView = ahbVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    pa8 pa8Var = ahbVar.C0;
                    bhb bhbVar = (bhb) pa8Var;
                    bhbVar.a(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer());
                    ahbVar.F();
                    ghb ghbVar = khbVar.u0;
                    if (ghbVar != null) {
                        if (i < 3) {
                            ghbVar.j(false);
                            return;
                        } else if (i > ahbVar.A0.b() - 4) {
                            khbVar.u0.j(true);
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
                kx0 kx0Var = (kx0) this.b;
                kx0Var.b = f;
                kx0Var.c = i;
                kx0Var.invalidate();
                kp8 kp8Var = (kp8) callback;
                kp8Var.w1 = i;
                if (i2 > 0) {
                    i3 = i + 1;
                } else {
                    i3 = i - 1;
                }
                kp8Var.x1 = i3;
                kp8Var.y1 = f;
                d();
                return;
            default:
                ahb ahbVar = (ahb) callback;
                ahbVar.J0 = i;
                if (i2 > 0) {
                    i4 = i + 1;
                } else {
                    i4 = i - 1;
                }
                ahbVar.K0 = i4;
                ahbVar.L0 = f;
                long j = yfc.h(ahbVar.z0).n;
                int i5 = ahbVar.J0;
                if (i5 >= 0 && (ahbVar.y0 != null ? ahbVar.x0 == j : !(i5 >= ahbVar.B0.size() || ((Long) ahbVar.B0.get(ahbVar.J0)).longValue() != j))) {
                    ((bhb) ahbVar.C0).d(1.0f - ahbVar.L0);
                    return;
                }
                int i6 = ahbVar.K0;
                if (i6 >= 0 && (ahbVar.y0 != null ? ahbVar.x0 == j : !(i6 >= ahbVar.B0.size() || ((Long) ahbVar.B0.get(ahbVar.K0)).longValue() != j))) {
                    ((bhb) ahbVar.C0).d(ahbVar.L0);
                    return;
                }
                ((bhb) ahbVar.C0).d(0.0f);
                return;
        }
    }

    @Override
    public final void c(int i) {
        switch (this.a) {
            case 0:
                return;
            default:
                ahb ahbVar = (ahb) this.c;
                ((bhb) ahbVar.C0).d.U();
                Runnable runnable = ahbVar.H0;
                if (runnable != null && i == 0) {
                    runnable.run();
                    ahbVar.H0 = null;
                }
                ahbVar.G0 = i;
                khb khbVar = ahbVar.S0;
                if (khbVar.o0.G0 == 1) {
                    gl.r(khbVar.b1);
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
        kp8 kp8Var = (kp8) this.c;
        gp8 gp8Var = kp8Var.n1;
        ArrayList arrayList = kp8Var.j1;
        int i = 0;
        while (true) {
            f = 0.0f;
            if (i >= gp8Var.getChildCount()) {
                break;
            }
            jp8 jp8Var = (jp8) gp8Var.getChildAt(i);
            if (!kp8Var.r1 || !(jp8Var.f instanceof yo8)) {
                int i2 = jp8Var.a;
                az7 az7Var = jp8Var.e;
                if (i2 == kp8Var.w1) {
                    f = (-jp8Var.getMeasuredWidth()) * kp8Var.y1;
                    az7Var.setOffset(f);
                } else if (i2 == kp8Var.x1) {
                    f = ((-jp8Var.getMeasuredWidth()) * kp8Var.y1) + jp8Var.getMeasuredWidth();
                    az7Var.setOffset(f);
                } else {
                    az7Var.setOffset(jp8Var.getMeasuredWidth());
                }
            }
            if (jp8Var.f instanceof yo8) {
                jp8Var.setTranslationX(-f);
                jp8Var.b.setTranslationX(f);
                jp8Var.c.setTranslationX(f);
            }
            i++;
        }
        int i3 = kp8Var.w1;
        if (i3 >= 0 && i3 < arrayList.size() && ((b2 = ((gq8) arrayList.get(kp8Var.w1)).a) == 0 || b2 == 14 || b2 == 28)) {
            z = true;
        } else {
            z = false;
        }
        int i4 = kp8Var.x1;
        if (i4 >= 0 && i4 < arrayList.size() && ((b = ((gq8) arrayList.get(kp8Var.x1)).a) == 0 || b == 14 || b == 28)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            if (z2) {
                kp8Var.l1 = 1.0f;
                float f2 = kp8Var.y1;
                if (f2 == 0.0f) {
                    f = 1.0f;
                } else {
                    f = f2;
                }
                kp8Var.k1 = f;
                kp8Var.m1 = true;
            } else {
                f = 1.0f - kp8Var.y1;
                kp8Var.k1 = f;
                kp8Var.l1 = f;
                kp8Var.m1 = true;
            }
        } else if (z2) {
            f = kp8Var.y1;
            kp8Var.k1 = f;
            kp8Var.l1 = f;
            kp8Var.m1 = false;
        } else {
            kp8Var.k1 = 0.0f;
            kp8Var.l1 = 0.0f;
            kp8Var.m1 = true;
        }
        int i5 = (int) ((1.0f - f) * 255.0f);
        if (i5 != kp8Var.A1) {
            kp8Var.A1 = i5;
            kp8Var.o1.invalidate();
            gl.d3(new xi8(this, (byte) 5));
        }
    }

    private final void e(int i) {
    }
}
