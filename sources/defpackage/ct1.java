package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class ct1 extends sn9 {
    public boolean b;
    public final zw1 d;
    public float a = 0.0f;
    public final int c = cm.M(100.0f);

    public ct1(zw1 zw1Var) {
        this.d = zw1Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        zw1 zw1Var = this.d;
        if (i == 0) {
            bf2 bf2Var = zw1Var.H2;
            if (bf2Var != null) {
                zw1Var.wc(bf2Var, -1, zw1Var.I2, zw1Var.J2);
                zw1Var.H2 = null;
            }
            zw1Var.B3 = false;
            zw1Var.C3 = false;
            zw1Var.D3 = false;
            zw1Var.E3 = false;
            zw1Var.I7(true);
            zw1Var.J7(true);
            if (hwa.o() == 0) {
                int i2 = zw1.Td;
                v18.e().k(v18.m1, 512);
            }
            v18.e().k(v18.o1, new Object[0]);
            zw1Var.D0.setOverScrollMode(0);
            zw1Var.A9.U();
            zw1Var.Od(false);
            zw1Var.Ya = false;
            return;
        }
        pr5 pr5Var = zw1Var.Q1;
        if (pr5Var != null && pr5Var.c0) {
            pr5Var.f(true);
        }
        ko koVar = zw1Var.o3;
        if (koVar != null && koVar.getVisibility() == 0 && zw1Var.b8()) {
            cm.w1(zw1Var.getParentActivity().getCurrentFocus());
        }
        zw1Var.cb();
        if (i == 2) {
            zw1Var.U4 = true;
            zw1Var.D3 = true;
        } else if (i == 1) {
            zw1Var.H2 = null;
            zw1Var.U4 = true;
            zw1Var.B3 = true;
            zw1Var.C3 = true;
            zw1Var.E3 = true;
            zw1Var.D3 = true;
        }
        if (hwa.o() == 0) {
            int i3 = zw1.Td;
            v18.e().k(v18.l1, 512);
        }
        v18.e().k(v18.n1, new Object[0]);
        gh2 gh2Var = zw1Var.Ea;
        if (gh2Var != null && gh2Var.d()) {
            zw1Var.Ea.setHiddenByScroll(true);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        zw1 zw1Var = this.d;
        zw1Var.D0.invalidate();
        if (i2 < 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        int K0 = zw1Var.F0.K0();
        p97 p97Var = null;
        if (((i2 != 0 && zw1Var.Ya && recyclerView.getScrollState() == 2) || recyclerView.getScrollState() == 1) && zw1Var.e5 != 0) {
            if (this.b && !zw1Var.f5) {
                if (!zw1Var.D0.Z1 && K0 != -1) {
                    int M0 = zw1Var.F0.M0();
                    ug7 ug7Var = null;
                    while (true) {
                        if (M0 >= K0) {
                            View m = zw1Var.F0.m(M0);
                            if (bie.c(m)) {
                                ug7Var = bie.a(m);
                            }
                            if (ug7Var != null && zw1Var.e5 == ug7Var.f1()) {
                                z4 = true;
                                break;
                            }
                            M0--;
                        } else {
                            z4 = false;
                            break;
                        }
                    }
                    if (!z4 && ug7Var != null && ug7Var.f1() < zw1Var.e5) {
                        zw1Var.e5 = 0;
                    }
                }
            } else {
                zw1Var.e5 = 0;
            }
        }
        if (recyclerView.getScrollState() == 1) {
            zw1Var.f5 = false;
            if (!zw1Var.U4 && i2 != 0) {
                zw1Var.U4 = true;
            }
        }
        if (i2 != 0) {
            zw1Var.K7(true);
            if (zw1Var.B3 && !zw1Var.x3) {
                if (zw1Var.h8 != Integer.MAX_VALUE) {
                    zw1Var.hb();
                    zw1Var.Od(false);
                }
                zw1Var.nc(true);
            }
        }
        if (zw1Var.V7() && i2 != 0 && zw1Var.C3 && !zw1Var.x3) {
            if (zw1Var.h8 != Integer.MAX_VALUE) {
                zw1Var.hb();
                zw1Var.Od(false);
            }
            zw1Var.oc(true);
        }
        zw1Var.s5(true);
        if (K0 != -1) {
            zw1Var.G0.b();
            if (K0 == 0 && zw1Var.Z6[0]) {
                if (i2 >= 0) {
                    zw1Var.J9 = false;
                    zw1Var.ld();
                }
            } else {
                p97[] p97VarArr = zw1Var.B1.e;
                if (1 < p97VarArr.length) {
                    p97Var = p97VarArr[1];
                }
                if (p97Var != null && ((fo0) p97Var.c).f) {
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
                            zw1Var.J9 = true;
                            zw1Var.ld();
                            zw1Var.C1 = true;
                        }
                    }
                } else if (zw1Var.C1 && z3) {
                    float f2 = this.a + i2;
                    this.a = f2;
                    if (f2 < (-i3)) {
                        zw1Var.J9 = false;
                        zw1Var.ld();
                        this.a = 0.0f;
                    }
                }
            }
        }
        zw1Var.T7();
        zw1Var.A9.F();
        ArrayList arrayList = zw1Var.db.J;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            if (!((p14) arrayList.get(i4)).c) {
                ((p14) arrayList.get(i4)).b -= i2;
            }
        }
        rk9 rk9Var = rk9.B;
        if (rk9Var != null) {
            rk9Var.r -= i2;
            if (i2 != 0) {
                rk9Var.u = true;
            }
        }
        zw1Var.A5(false);
        pr5 pr5Var = zw1Var.P1;
        if (pr5Var != null) {
            if (pr5Var.c0) {
                pr5Var.f(true);
            } else if (!zw1Var.ad) {
                zw1Var.Zc = System.currentTimeMillis();
                cm.r(new er1(zw1Var, (byte) 6));
                cm.g3(new er1(zw1Var, (byte) 6), 2000L);
            }
        }
        xu1 xu1Var = zw1Var.T1;
        if (xu1Var != null && xu1Var.c0) {
            xu1Var.f(true);
        }
        pr5 pr5Var2 = zw1Var.R1;
        if (pr5Var2 != null && pr5Var2.c0) {
            pr5Var2.f(true);
        } else {
            cm.r(new er1(zw1Var, (byte) 7));
            cm.g3(new er1(zw1Var, (byte) 7), 2000L);
        }
        pr5 pr5Var3 = zw1Var.S1;
        if (pr5Var3 != null) {
            pr5Var3.f(true);
        }
        ot1 ot1Var = zw1Var.d0;
        if (ot1Var != null) {
            ot1Var.O0();
        }
        ddb ddbVar = zw1Var.Bd;
        if (ddbVar != null) {
            ddbVar.invalidate();
        }
        jx1 jx1Var = zw1Var.Vc;
        if (jx1Var != null && jx1Var.b > 0) {
            int childCount = jx1Var.a.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = jx1Var.a.getChildAt(i5);
                if (childAt instanceof bf2) {
                    z2 = jx1Var.a(((bf2) childAt).getMessageObject());
                } else if (childAt instanceof hn1) {
                    z2 = jx1Var.a(((hn1) childAt).getMessageObject());
                } else {
                    z2 = false;
                }
                if (z2) {
                    return;
                }
            }
            jx1Var.b(0, 0L);
        }
    }
}
