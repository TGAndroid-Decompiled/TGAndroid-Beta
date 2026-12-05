package defpackage;

import android.view.KeyEvent;
import java.util.ArrayList;
public final class jr8 implements tpc {
    public final byte a;
    public final Object b;
    public final KeyEvent.Callback c;

    public jr8(KeyEvent.Callback callback, Object obj, byte b) {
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
                mr8 mr8Var = (mr8) callback;
                ArrayList arrayList = mr8Var.j1;
                if (((is8) arrayList.get(i)).a == 0) {
                    mr8Var.D1.setTitle(ag6.M0(2131751306, null));
                    mr8Var.D1.requestLayout();
                } else if (((is8) arrayList.get(i)).a == 14) {
                    mr8Var.D1.setTitle(ag6.M0(2131743401, null));
                    mr8Var.D1.requestLayout();
                } else if (((is8) arrayList.get(i)).a == 40) {
                    mr8Var.D1.setTitle(ag6.M0(2131750794, null));
                    mr8Var.D1.requestLayout();
                } else if (((is8) arrayList.get(i)).a == 28) {
                    mr8Var.D1.setTitle(ag6.M0(2131743846, null));
                    mr8Var.D1.requestLayout();
                }
                d();
                return;
            default:
                ujb ujbVar = (ujb) this.b;
                kjb kjbVar = (kjb) callback;
                wc8 currentPeerView = kjbVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    sc8 sc8Var = kjbVar.C0;
                    ljb ljbVar = (ljb) sc8Var;
                    ljbVar.a(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer());
                    kjbVar.F();
                    qjb qjbVar = ujbVar.u0;
                    if (qjbVar != null) {
                        if (i < 3) {
                            qjbVar.i(false);
                            return;
                        } else if (i > kjbVar.A0.b() - 4) {
                            ujbVar.u0.i(true);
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
                xx0 xx0Var = (xx0) this.b;
                xx0Var.b = f;
                xx0Var.c = i;
                xx0Var.invalidate();
                mr8 mr8Var = (mr8) callback;
                mr8Var.w1 = i;
                if (i2 > 0) {
                    i3 = i + 1;
                } else {
                    i3 = i - 1;
                }
                mr8Var.x1 = i3;
                mr8Var.y1 = f;
                d();
                return;
            default:
                kjb kjbVar = (kjb) callback;
                kjbVar.J0 = i;
                if (i2 > 0) {
                    i4 = i + 1;
                } else {
                    i4 = i - 1;
                }
                kjbVar.K0 = i4;
                kjbVar.L0 = f;
                long j = nic.h(kjbVar.z0).n;
                int i5 = kjbVar.J0;
                if (i5 >= 0 && (kjbVar.y0 != null ? kjbVar.x0 == j : !(i5 >= kjbVar.B0.size() || ((Long) kjbVar.B0.get(kjbVar.J0)).longValue() != j))) {
                    ((ljb) kjbVar.C0).d(1.0f - kjbVar.L0);
                    return;
                }
                int i6 = kjbVar.K0;
                if (i6 >= 0 && (kjbVar.y0 != null ? kjbVar.x0 == j : !(i6 >= kjbVar.B0.size() || ((Long) kjbVar.B0.get(kjbVar.K0)).longValue() != j))) {
                    ((ljb) kjbVar.C0).d(kjbVar.L0);
                    return;
                }
                ((ljb) kjbVar.C0).d(0.0f);
                return;
        }
    }

    @Override
    public final void c(int i) {
        switch (this.a) {
            case 0:
                return;
            default:
                kjb kjbVar = (kjb) this.c;
                ((ljb) kjbVar.C0).d.U();
                Runnable runnable = kjbVar.H0;
                if (runnable != null && i == 0) {
                    runnable.run();
                    kjbVar.H0 = null;
                }
                kjbVar.G0 = i;
                ujb ujbVar = kjbVar.S0;
                if (ujbVar.o0.G0 == 1) {
                    pl.r(ujbVar.b1);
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
        mr8 mr8Var = (mr8) this.c;
        ir8 ir8Var = mr8Var.n1;
        ArrayList arrayList = mr8Var.j1;
        int i = 0;
        while (true) {
            f = 0.0f;
            if (i >= ir8Var.getChildCount()) {
                break;
            }
            lr8 lr8Var = (lr8) ir8Var.getChildAt(i);
            if (!mr8Var.r1 || !(lr8Var.f instanceof ar8)) {
                int i2 = lr8Var.a;
                b18 b18Var = lr8Var.e;
                if (i2 == mr8Var.w1) {
                    f = (-lr8Var.getMeasuredWidth()) * mr8Var.y1;
                    b18Var.setOffset(f);
                } else if (i2 == mr8Var.x1) {
                    f = ((-lr8Var.getMeasuredWidth()) * mr8Var.y1) + lr8Var.getMeasuredWidth();
                    b18Var.setOffset(f);
                } else {
                    b18Var.setOffset(lr8Var.getMeasuredWidth());
                }
            }
            if (lr8Var.f instanceof ar8) {
                lr8Var.setTranslationX(-f);
                lr8Var.b.setTranslationX(f);
                lr8Var.c.setTranslationX(f);
            }
            i++;
        }
        int i3 = mr8Var.w1;
        if (i3 >= 0 && i3 < arrayList.size() && ((b2 = ((is8) arrayList.get(mr8Var.w1)).a) == 0 || b2 == 14 || b2 == 28)) {
            z = true;
        } else {
            z = false;
        }
        int i4 = mr8Var.x1;
        if (i4 >= 0 && i4 < arrayList.size() && ((b = ((is8) arrayList.get(mr8Var.x1)).a) == 0 || b == 14 || b == 28)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            if (z2) {
                mr8Var.l1 = 1.0f;
                float f2 = mr8Var.y1;
                if (f2 == 0.0f) {
                    f = 1.0f;
                } else {
                    f = f2;
                }
                mr8Var.k1 = f;
                mr8Var.m1 = true;
            } else {
                f = 1.0f - mr8Var.y1;
                mr8Var.k1 = f;
                mr8Var.l1 = f;
                mr8Var.m1 = true;
            }
        } else if (z2) {
            f = mr8Var.y1;
            mr8Var.k1 = f;
            mr8Var.l1 = f;
            mr8Var.m1 = false;
        } else {
            mr8Var.k1 = 0.0f;
            mr8Var.l1 = 0.0f;
            mr8Var.m1 = true;
        }
        int i5 = (int) ((1.0f - f) * 255.0f);
        if (i5 != mr8Var.A1) {
            mr8Var.A1 = i5;
            mr8Var.o1.invalidate();
            pl.e3(new vj8(this, (byte) 9));
        }
    }

    private final void e(int i) {
    }
}
