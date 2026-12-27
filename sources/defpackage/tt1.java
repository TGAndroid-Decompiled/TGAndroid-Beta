package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class tt1 extends fp9 {
    public boolean b;
    public final rx1 d;
    public float a = 0.0f;
    public final int c = an.M(100.0f);

    public tt1(rx1 rx1Var) {
        this.d = rx1Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        rx1 rx1Var = this.d;
        if (i == 0) {
            wf2 wf2Var = rx1Var.I2;
            if (wf2Var != null) {
                rx1Var.Fc(wf2Var, -1, rx1Var.J2, rx1Var.K2);
                rx1Var.I2 = null;
            }
            rx1Var.C3 = false;
            rx1Var.D3 = false;
            rx1Var.E3 = false;
            rx1Var.F3 = false;
            rx1Var.N7(true);
            rx1Var.O7(true);
            if (pxa.o() == 0) {
                int i2 = rx1.Yd;
                e38.e().k(e38.m1, 512);
            }
            e38.e().k(e38.o1, new Object[0]);
            rx1Var.E0.setOverScrollMode(0);
            rx1Var.D9.U();
            rx1Var.Zd(false);
            rx1Var.bb = false;
            return;
        }
        ns5 ns5Var = rx1Var.R1;
        if (ns5Var != null && ns5Var.c0) {
            ns5Var.f(true);
        }
        ip ipVar = rx1Var.p3;
        if (ipVar != null && ipVar.getVisibility() == 0 && rx1Var.g8()) {
            an.x1(rx1Var.getParentActivity().getCurrentFocus());
        }
        rx1Var.jb();
        if (i == 2) {
            rx1Var.W4 = true;
            rx1Var.E3 = true;
        } else if (i == 1) {
            rx1Var.I2 = null;
            rx1Var.W4 = true;
            rx1Var.C3 = true;
            rx1Var.D3 = true;
            rx1Var.F3 = true;
            rx1Var.E3 = true;
        }
        if (pxa.o() == 0) {
            int i3 = rx1.Yd;
            e38.e().k(e38.l1, 512);
        }
        e38.e().k(e38.n1, new Object[0]);
        ai2 ai2Var = rx1Var.Ha;
        if (ai2Var != null && ai2Var.d()) {
            rx1Var.Ha.setHiddenByScroll(true);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        rx1 rx1Var = this.d;
        rx1Var.E0.invalidate();
        if (i2 < 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        int K0 = rx1Var.G0.K0();
        ta7 ta7Var = null;
        if (((i2 != 0 && rx1Var.bb && recyclerView.getScrollState() == 2) || recyclerView.getScrollState() == 1) && rx1Var.g5 != 0) {
            if (this.b && !rx1Var.h5) {
                if (!rx1Var.E0.Z1 && K0 != -1) {
                    int M0 = rx1Var.G0.M0();
                    vh7 vh7Var = null;
                    while (true) {
                        if (M0 >= K0) {
                            View m = rx1Var.G0.m(M0);
                            if (a4g.c(m)) {
                                vh7Var = a4g.a(m);
                            }
                            if (vh7Var != null && rx1Var.g5 == vh7Var.i1()) {
                                z4 = true;
                                break;
                            }
                            M0--;
                        } else {
                            z4 = false;
                            break;
                        }
                    }
                    if (!z4 && vh7Var != null && vh7Var.i1() < rx1Var.g5) {
                        rx1Var.g5 = 0;
                    }
                }
            } else {
                rx1Var.g5 = 0;
            }
        }
        if (recyclerView.getScrollState() == 1) {
            rx1Var.h5 = false;
            if (!rx1Var.W4 && i2 != 0) {
                rx1Var.W4 = true;
            }
        }
        if (i2 != 0) {
            rx1Var.P7(true);
            if (rx1Var.C3 && !rx1Var.y3) {
                if (rx1Var.k8 != Integer.MAX_VALUE) {
                    rx1Var.ob();
                    rx1Var.Zd(false);
                }
                rx1Var.wc(true);
            }
        }
        if (rx1Var.a8() && i2 != 0 && rx1Var.D3 && !rx1Var.y3) {
            if (rx1Var.k8 != Integer.MAX_VALUE) {
                rx1Var.ob();
                rx1Var.Zd(false);
            }
            rx1Var.xc(true);
        }
        rx1Var.t5(true);
        if (K0 != -1) {
            rx1Var.H0.b();
            if (K0 == 0 && rx1Var.b7[0]) {
                if (i2 >= 0) {
                    rx1Var.M9 = false;
                    rx1Var.wd();
                }
            } else {
                ta7[] ta7VarArr = rx1Var.C1.e;
                if (1 < ta7VarArr.length) {
                    ta7Var = ta7VarArr[1];
                }
                if (ta7Var != null && ((bp0) ta7Var.c).f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                int i3 = this.c;
                if (i2 > 0) {
                    if (!z3) {
                        float f = this.a + i2;
                        this.a = f;
                        if (f > i3) {
                            this.a = 0.0f;
                            rx1Var.M9 = true;
                            rx1Var.wd();
                            rx1Var.D1 = true;
                        }
                    }
                } else if (rx1Var.D1 && z3) {
                    float f2 = this.a + i2;
                    this.a = f2;
                    if (f2 < (-i3)) {
                        rx1Var.M9 = false;
                        rx1Var.wd();
                        this.a = 0.0f;
                    }
                }
            }
        }
        rx1Var.Y7();
        rx1Var.D9.F();
        ArrayList arrayList = rx1Var.gb.J;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            if (!((s24) arrayList.get(i4)).c) {
                ((s24) arrayList.get(i4)).b -= i2;
            }
        }
        fm9 fm9Var = fm9.B;
        if (fm9Var != null) {
            fm9Var.r -= i2;
            if (i2 != 0) {
                fm9Var.u = true;
            }
        }
        rx1Var.B5(false);
        ns5 ns5Var = rx1Var.Q1;
        if (ns5Var != null) {
            if (ns5Var.c0) {
                ns5Var.f(true);
            } else if (!rx1Var.fd) {
                rx1Var.ed = System.currentTimeMillis();
                an.r(new vr1(rx1Var, (byte) 7));
                an.i3(new vr1(rx1Var, (byte) 7), 2000L);
            }
        }
        ov1 ov1Var = rx1Var.U1;
        if (ov1Var != null && ov1Var.c0) {
            ov1Var.f(true);
        }
        ns5 ns5Var2 = rx1Var.S1;
        if (ns5Var2 != null && ns5Var2.c0) {
            ns5Var2.f(true);
        } else {
            an.r(new vr1(rx1Var, (byte) 8));
            an.i3(new vr1(rx1Var, (byte) 8), 2000L);
        }
        ns5 ns5Var3 = rx1Var.T1;
        if (ns5Var3 != null) {
            ns5Var3.f(true);
        }
        eu1 eu1Var = rx1Var.e0;
        if (eu1Var != null) {
            eu1Var.P0();
        }
        ueb uebVar = rx1Var.Gd;
        if (uebVar != null) {
            uebVar.invalidate();
        }
        by1 by1Var = rx1Var.ad;
        if (by1Var != null && by1Var.b > 0) {
            int childCount = by1Var.a.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = by1Var.a.getChildAt(i5);
                if (childAt instanceof wf2) {
                    z2 = by1Var.a(((wf2) childAt).getMessageObject());
                } else if (childAt instanceof zn1) {
                    z2 = by1Var.a(((zn1) childAt).getMessageObject());
                } else {
                    z2 = false;
                }
                if (z2) {
                    return;
                }
            }
            by1Var.b(0, 0L);
        }
    }
}
