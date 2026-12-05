package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class cs1 extends ke9 {
    public boolean b;
    public final bw1 d;
    public float a = 0.0f;
    public final int c = pl.M(100.0f);

    public cs1(bw1 bw1Var) {
        this.d = bw1Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        bw1 bw1Var = this.d;
        if (i == 0) {
            ld2 ld2Var = bw1Var.E2;
            if (ld2Var != null) {
                bw1Var.qc(ld2Var, -1, bw1Var.F2, bw1Var.G2);
                bw1Var.E2 = null;
            }
            bw1Var.y3 = false;
            bw1Var.z3 = false;
            bw1Var.A3 = false;
            bw1Var.B3 = false;
            bw1Var.E7(true);
            bw1Var.F7(true);
            if (tla.o() == 0) {
                int i2 = bw1.Md;
                rt7.e().k(rt7.m1, 512);
            }
            rt7.e().k(rt7.o1, new Object[0]);
            bw1Var.A0.setOverScrollMode(0);
            bw1Var.w9.U();
            bw1Var.Hd(false);
            bw1Var.Ra = false;
            return;
        }
        ok5 ok5Var = bw1Var.N1;
        if (ok5Var != null && ok5Var.W) {
            ok5Var.f(true);
        }
        vn vnVar = bw1Var.l3;
        if (vnVar != null && vnVar.getVisibility() == 0 && bw1Var.X7()) {
            pl.v1(bw1Var.getParentActivity().getCurrentFocus());
        }
        bw1Var.Ya();
        if (i == 2) {
            bw1Var.R4 = true;
            bw1Var.A3 = true;
        } else if (i == 1) {
            bw1Var.E2 = null;
            bw1Var.R4 = true;
            bw1Var.y3 = true;
            bw1Var.z3 = true;
            bw1Var.B3 = true;
            bw1Var.A3 = true;
        }
        if (tla.o() == 0) {
            int i3 = bw1.Md;
            rt7.e().k(rt7.l1, 512);
        }
        rt7.e().k(rt7.n1, new Object[0]);
        mf2 mf2Var = bw1Var.xa;
        if (mf2Var != null && mf2Var.d()) {
            bw1Var.xa.setHiddenByScroll(true);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        bw1 bw1Var = this.d;
        bw1Var.A0.invalidate();
        if (i2 < 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        int K0 = bw1Var.C0.K0();
        z17 z17Var = null;
        if (((i2 != 0 && bw1Var.Ra && recyclerView.getScrollState() == 2) || recyclerView.getScrollState() == 1) && bw1Var.b5 != 0) {
            if (this.b && !bw1Var.c5) {
                if (!bw1Var.A0.W1 && K0 != -1) {
                    int M0 = bw1Var.C0.M0();
                    e97 e97Var = null;
                    while (true) {
                        if (M0 >= K0) {
                            View m = bw1Var.C0.m(M0);
                            if (m instanceof ld2) {
                                e97Var = ((ld2) m).getMessageObject();
                            } else if (m instanceof em1) {
                                e97Var = ((em1) m).getMessageObject();
                            }
                            if (e97Var != null && bw1Var.b5 == e97Var.f1()) {
                                z4 = true;
                                break;
                            }
                            M0--;
                        } else {
                            z4 = false;
                            break;
                        }
                    }
                    if (!z4 && e97Var != null && e97Var.f1() < bw1Var.b5) {
                        bw1Var.b5 = 0;
                    }
                }
            } else {
                bw1Var.b5 = 0;
            }
        }
        if (recyclerView.getScrollState() == 1) {
            bw1Var.c5 = false;
            if (!bw1Var.R4 && i2 != 0) {
                bw1Var.R4 = true;
            }
        }
        if (i2 != 0) {
            bw1Var.m1.getClass();
            bw1Var.G7(true);
            if (bw1Var.y3 && !bw1Var.u3) {
                if (bw1Var.e8 != Integer.MAX_VALUE) {
                    bw1Var.db();
                    bw1Var.Hd(false);
                }
                bw1Var.hc(true);
            }
        }
        if (bw1Var.R7() && i2 != 0 && bw1Var.z3 && !bw1Var.u3) {
            if (bw1Var.e8 != Integer.MAX_VALUE) {
                bw1Var.db();
                bw1Var.Hd(false);
            }
            bw1Var.ic(true);
        }
        bw1Var.m5(true);
        if (K0 != -1) {
            bw1Var.D0.b();
            if (K0 == 0 && bw1Var.W6[0]) {
                if (i2 >= 0) {
                    bw1Var.F9 = false;
                    bw1Var.ed();
                }
            } else {
                z17[] z17VarArr = bw1Var.y1.e;
                if (1 < z17VarArr.length) {
                    z17Var = z17VarArr[1];
                }
                if (z17Var != null && ((dn0) z17Var.c).f) {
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
                            bw1Var.F9 = true;
                            bw1Var.ed();
                            bw1Var.z1 = true;
                        }
                    }
                } else if (bw1Var.z1 && z3) {
                    float f2 = this.a + i2;
                    this.a = f2;
                    if (f2 < (-i3)) {
                        bw1Var.F9 = false;
                        bw1Var.ed();
                        this.a = 0.0f;
                    }
                }
            }
        }
        bw1Var.P7();
        bw1Var.w9.F();
        ArrayList arrayList = bw1Var.Wa.G;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            if (!((xx3) arrayList.get(i4)).c) {
                ((xx3) arrayList.get(i4)).b -= i2;
            }
        }
        jb9 jb9Var = jb9.B;
        if (jb9Var != null) {
            jb9Var.r -= i2;
            if (i2 != 0) {
                jb9Var.u = true;
            }
        }
        bw1Var.u5(false);
        ok5 ok5Var = bw1Var.M1;
        if (ok5Var != null) {
            if (ok5Var.W) {
                ok5Var.f(true);
            } else if (!bw1Var.Tc) {
                bw1Var.Sc = System.currentTimeMillis();
                pl.r(new bq1(bw1Var, (byte) 6));
                pl.f3(new bq1(bw1Var, (byte) 6), 2000L);
            }
        }
        zt1 zt1Var = bw1Var.Q1;
        if (zt1Var != null && zt1Var.W) {
            zt1Var.f(true);
        }
        ok5 ok5Var2 = bw1Var.O1;
        if (ok5Var2 != null && ok5Var2.W) {
            ok5Var2.f(true);
        } else {
            pl.r(new bq1(bw1Var, (byte) 7));
            pl.f3(new bq1(bw1Var, (byte) 7), 2000L);
        }
        ok5 ok5Var3 = bw1Var.P1;
        if (ok5Var3 != null) {
            ok5Var3.f(true);
        }
        ns1 ns1Var = bw1Var.a0;
        if (ns1Var != null) {
            ns1Var.L0();
        }
        r2b r2bVar = bw1Var.ud;
        if (r2bVar != null) {
            r2bVar.invalidate();
        }
        kw1 kw1Var = bw1Var.Oc;
        if (kw1Var != null && kw1Var.b > 0) {
            int childCount = kw1Var.a.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = kw1Var.a.getChildAt(i5);
                if (childAt instanceof ld2) {
                    z2 = kw1Var.a(((ld2) childAt).getMessageObject());
                } else if (childAt instanceof em1) {
                    z2 = kw1Var.a(((em1) childAt).getMessageObject());
                } else {
                    z2 = false;
                }
                if (z2) {
                    return;
                }
            }
            kw1Var.b(0, 0L);
        }
    }
}
