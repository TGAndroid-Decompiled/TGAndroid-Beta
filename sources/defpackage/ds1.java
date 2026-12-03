package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class ds1 extends fd9 {
    public boolean b;
    public final cw1 d;
    public float a = 0.0f;
    public final int c = pl.M(100.0f);

    public ds1(cw1 cw1Var) {
        this.d = cw1Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        cw1 cw1Var = this.d;
        if (i == 0) {
            md2 md2Var = cw1Var.E2;
            if (md2Var != null) {
                cw1Var.pc(md2Var, -1, cw1Var.F2, cw1Var.G2);
                cw1Var.E2 = null;
            }
            cw1Var.y3 = false;
            cw1Var.z3 = false;
            cw1Var.A3 = false;
            cw1Var.B3 = false;
            cw1Var.E7(true);
            cw1Var.F7(true);
            if (mka.o() == 0) {
                int i2 = cw1.Hd;
                es7.e().k(es7.k1, 512);
            }
            es7.e().k(es7.m1, new Object[0]);
            cw1Var.A0.setOverScrollMode(0);
            cw1Var.w9.U();
            cw1Var.Gd(false);
            cw1Var.Ra = false;
            return;
        }
        gk5 gk5Var = cw1Var.N1;
        if (gk5Var != null && gk5Var.W) {
            gk5Var.f(true);
        }
        vn vnVar = cw1Var.l3;
        if (vnVar != null && vnVar.getVisibility() == 0 && cw1Var.X7()) {
            pl.v1(cw1Var.getParentActivity().getCurrentFocus());
        }
        cw1Var.Ya();
        if (i == 2) {
            cw1Var.R4 = true;
            cw1Var.A3 = true;
        } else if (i == 1) {
            cw1Var.E2 = null;
            cw1Var.R4 = true;
            cw1Var.y3 = true;
            cw1Var.z3 = true;
            cw1Var.B3 = true;
            cw1Var.A3 = true;
        }
        if (mka.o() == 0) {
            int i3 = cw1.Hd;
            es7.e().k(es7.j1, 512);
        }
        es7.e().k(es7.l1, new Object[0]);
        nf2 nf2Var = cw1Var.xa;
        if (nf2Var != null && nf2Var.d()) {
            cw1Var.xa.setHiddenByScroll(true);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        cw1 cw1Var = this.d;
        cw1Var.A0.invalidate();
        if (i2 < 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        int K0 = cw1Var.C0.K0();
        p17 p17Var = null;
        if (((i2 != 0 && cw1Var.Ra && recyclerView.getScrollState() == 2) || recyclerView.getScrollState() == 1) && cw1Var.b5 != 0) {
            if (this.b && !cw1Var.c5) {
                if (!cw1Var.A0.W1 && K0 != -1) {
                    int M0 = cw1Var.C0.M0();
                    u87 u87Var = null;
                    while (true) {
                        if (M0 >= K0) {
                            View m = cw1Var.C0.m(M0);
                            if (m instanceof md2) {
                                u87Var = ((md2) m).getMessageObject();
                            } else if (m instanceof fm1) {
                                u87Var = ((fm1) m).getMessageObject();
                            }
                            if (u87Var != null && cw1Var.b5 == u87Var.f1()) {
                                z4 = true;
                                break;
                            }
                            M0--;
                        } else {
                            z4 = false;
                            break;
                        }
                    }
                    if (!z4 && u87Var != null && u87Var.f1() < cw1Var.b5) {
                        cw1Var.b5 = 0;
                    }
                }
            } else {
                cw1Var.b5 = 0;
            }
        }
        if (recyclerView.getScrollState() == 1) {
            cw1Var.c5 = false;
            if (!cw1Var.R4 && i2 != 0) {
                cw1Var.R4 = true;
            }
        }
        if (i2 != 0) {
            cw1Var.m1.getClass();
            cw1Var.G7(true);
            if (cw1Var.y3 && !cw1Var.u3) {
                if (cw1Var.e8 != Integer.MAX_VALUE) {
                    cw1Var.db();
                    cw1Var.Gd(false);
                }
                cw1Var.gc(true);
            }
        }
        if (cw1Var.R7() && i2 != 0 && cw1Var.z3 && !cw1Var.u3) {
            if (cw1Var.e8 != Integer.MAX_VALUE) {
                cw1Var.db();
                cw1Var.Gd(false);
            }
            cw1Var.hc(true);
        }
        cw1Var.m5(true);
        if (K0 != -1) {
            cw1Var.D0.b();
            if (K0 == 0 && cw1Var.W6[0]) {
                if (i2 >= 0) {
                    cw1Var.F9 = false;
                    cw1Var.dd();
                }
            } else {
                p17[] p17VarArr = cw1Var.y1.e;
                if (1 < p17VarArr.length) {
                    p17Var = p17VarArr[1];
                }
                if (p17Var != null && ((dn0) p17Var.c).f) {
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
                            cw1Var.F9 = true;
                            cw1Var.dd();
                            cw1Var.z1 = true;
                        }
                    }
                } else if (cw1Var.z1 && z3) {
                    float f2 = this.a + i2;
                    this.a = f2;
                    if (f2 < (-i3)) {
                        cw1Var.F9 = false;
                        cw1Var.dd();
                        this.a = 0.0f;
                    }
                }
            }
        }
        cw1Var.P7();
        cw1Var.w9.F();
        ArrayList arrayList = cw1Var.Wa.G;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            if (!((wx3) arrayList.get(i4)).c) {
                ((wx3) arrayList.get(i4)).b -= i2;
            }
        }
        ca9 ca9Var = ca9.B;
        if (ca9Var != null) {
            ca9Var.r -= i2;
            if (i2 != 0) {
                ca9Var.u = true;
            }
        }
        cw1Var.u5(false);
        gk5 gk5Var = cw1Var.M1;
        if (gk5Var != null) {
            if (gk5Var.W) {
                gk5Var.f(true);
            } else if (!cw1Var.Oc) {
                cw1Var.Nc = System.currentTimeMillis();
                pl.r(new bq1(cw1Var, (byte) 5));
                pl.f3(new bq1(cw1Var, (byte) 5), 2000L);
            }
        }
        au1 au1Var = cw1Var.Q1;
        if (au1Var != null && au1Var.W) {
            au1Var.f(true);
        }
        gk5 gk5Var2 = cw1Var.O1;
        if (gk5Var2 != null && gk5Var2.W) {
            gk5Var2.f(true);
        } else {
            pl.r(new bq1(cw1Var, (byte) 6));
            pl.f3(new bq1(cw1Var, (byte) 6), 2000L);
        }
        gk5 gk5Var3 = cw1Var.P1;
        if (gk5Var3 != null) {
            gk5Var3.f(true);
        }
        os1 os1Var = cw1Var.a0;
        if (os1Var != null) {
            os1Var.L0();
        }
        e1b e1bVar = cw1Var.pd;
        if (e1bVar != null) {
            e1bVar.invalidate();
        }
        lw1 lw1Var = cw1Var.Jc;
        if (lw1Var != null && lw1Var.b > 0) {
            int childCount = lw1Var.a.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = lw1Var.a.getChildAt(i5);
                if (childAt instanceof md2) {
                    z2 = lw1Var.a(((md2) childAt).getMessageObject());
                } else if (childAt instanceof fm1) {
                    z2 = lw1Var.a(((fm1) childAt).getMessageObject());
                } else {
                    z2 = false;
                }
                if (z2) {
                    return;
                }
            }
            lw1Var.b(0, 0L);
        }
    }
}
