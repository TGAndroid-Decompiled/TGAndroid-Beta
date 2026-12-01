package defpackage;

import android.view.KeyEvent;
import java.util.ArrayList;
public final class kp8 implements fnc {
    public final byte a;
    public final Object b;
    public final KeyEvent.Callback c;

    public kp8(KeyEvent.Callback callback, Object obj, byte b) {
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
                np8 np8Var = (np8) callback;
                ArrayList arrayList = np8Var.j1;
                if (((jq8) arrayList.get(i)).a == 0) {
                    np8Var.D1.setTitle(ve6.M0(2131751306, null));
                    np8Var.D1.requestLayout();
                } else if (((jq8) arrayList.get(i)).a == 14) {
                    np8Var.D1.setTitle(ve6.M0(2131743452, null));
                    np8Var.D1.requestLayout();
                } else if (((jq8) arrayList.get(i)).a == 40) {
                    np8Var.D1.setTitle(ve6.M0(2131750794, null));
                    np8Var.D1.requestLayout();
                } else if (((jq8) arrayList.get(i)).a == 28) {
                    np8Var.D1.setTitle(ve6.M0(2131743897, null));
                    np8Var.D1.requestLayout();
                }
                d();
                return;
            default:
                nhb nhbVar = (nhb) this.b;
                dhb dhbVar = (dhb) callback;
                xa8 currentPeerView = dhbVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    sa8 sa8Var = dhbVar.C0;
                    ehb ehbVar = (ehb) sa8Var;
                    ehbVar.a(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer());
                    dhbVar.F();
                    jhb jhbVar = nhbVar.u0;
                    if (jhbVar != null) {
                        if (i < 3) {
                            jhbVar.j(false);
                            return;
                        } else if (i > dhbVar.A0.b() - 4) {
                            nhbVar.u0.j(true);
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
                np8 np8Var = (np8) callback;
                np8Var.w1 = i;
                if (i2 > 0) {
                    i3 = i + 1;
                } else {
                    i3 = i - 1;
                }
                np8Var.x1 = i3;
                np8Var.y1 = f;
                d();
                return;
            default:
                dhb dhbVar = (dhb) callback;
                dhbVar.J0 = i;
                if (i2 > 0) {
                    i4 = i + 1;
                } else {
                    i4 = i - 1;
                }
                dhbVar.K0 = i4;
                dhbVar.L0 = f;
                long j = bgc.h(dhbVar.z0).n;
                int i5 = dhbVar.J0;
                if (i5 >= 0 && (dhbVar.y0 != null ? dhbVar.x0 == j : !(i5 >= dhbVar.B0.size() || ((Long) dhbVar.B0.get(dhbVar.J0)).longValue() != j))) {
                    ((ehb) dhbVar.C0).d(1.0f - dhbVar.L0);
                    return;
                }
                int i6 = dhbVar.K0;
                if (i6 >= 0 && (dhbVar.y0 != null ? dhbVar.x0 == j : !(i6 >= dhbVar.B0.size() || ((Long) dhbVar.B0.get(dhbVar.K0)).longValue() != j))) {
                    ((ehb) dhbVar.C0).d(dhbVar.L0);
                    return;
                }
                ((ehb) dhbVar.C0).d(0.0f);
                return;
        }
    }

    @Override
    public final void c(int i) {
        switch (this.a) {
            case 0:
                return;
            default:
                dhb dhbVar = (dhb) this.c;
                ((ehb) dhbVar.C0).d.U();
                Runnable runnable = dhbVar.H0;
                if (runnable != null && i == 0) {
                    runnable.run();
                    dhbVar.H0 = null;
                }
                dhbVar.G0 = i;
                nhb nhbVar = dhbVar.S0;
                if (nhbVar.o0.G0 == 1) {
                    gl.r(nhbVar.b1);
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
        np8 np8Var = (np8) this.c;
        jp8 jp8Var = np8Var.n1;
        ArrayList arrayList = np8Var.j1;
        int i = 0;
        while (true) {
            f = 0.0f;
            if (i >= jp8Var.getChildCount()) {
                break;
            }
            mp8 mp8Var = (mp8) jp8Var.getChildAt(i);
            if (!np8Var.r1 || !(mp8Var.f instanceof bp8)) {
                int i2 = mp8Var.a;
                dz7 dz7Var = mp8Var.e;
                if (i2 == np8Var.w1) {
                    f = (-mp8Var.getMeasuredWidth()) * np8Var.y1;
                    dz7Var.setOffset(f);
                } else if (i2 == np8Var.x1) {
                    f = ((-mp8Var.getMeasuredWidth()) * np8Var.y1) + mp8Var.getMeasuredWidth();
                    dz7Var.setOffset(f);
                } else {
                    dz7Var.setOffset(mp8Var.getMeasuredWidth());
                }
            }
            if (mp8Var.f instanceof bp8) {
                mp8Var.setTranslationX(-f);
                mp8Var.b.setTranslationX(f);
                mp8Var.c.setTranslationX(f);
            }
            i++;
        }
        int i3 = np8Var.w1;
        if (i3 >= 0 && i3 < arrayList.size() && ((b2 = ((jq8) arrayList.get(np8Var.w1)).a) == 0 || b2 == 14 || b2 == 28)) {
            z = true;
        } else {
            z = false;
        }
        int i4 = np8Var.x1;
        if (i4 >= 0 && i4 < arrayList.size() && ((b = ((jq8) arrayList.get(np8Var.x1)).a) == 0 || b == 14 || b == 28)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            if (z2) {
                np8Var.l1 = 1.0f;
                float f2 = np8Var.y1;
                if (f2 == 0.0f) {
                    f = 1.0f;
                } else {
                    f = f2;
                }
                np8Var.k1 = f;
                np8Var.m1 = true;
            } else {
                f = 1.0f - np8Var.y1;
                np8Var.k1 = f;
                np8Var.l1 = f;
                np8Var.m1 = true;
            }
        } else if (z2) {
            f = np8Var.y1;
            np8Var.k1 = f;
            np8Var.l1 = f;
            np8Var.m1 = false;
        } else {
            np8Var.k1 = 0.0f;
            np8Var.l1 = 0.0f;
            np8Var.m1 = true;
        }
        int i5 = (int) ((1.0f - f) * 255.0f);
        if (i5 != np8Var.A1) {
            np8Var.A1 = i5;
            np8Var.o1.invalidate();
            gl.d3(new dl8(this, (byte) 3));
        }
    }

    private final void e(int i) {
    }
}
