package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class ks1 extends xg9 {
    public boolean b;
    public final gw1 d;
    public float a = 0.0f;
    public final int c = bm.M(100.0f);

    public ks1(gw1 gw1Var) {
        this.d = gw1Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        gw1 gw1Var = this.d;
        if (i == 0) {
            yd2 yd2Var = gw1Var.E2;
            if (yd2Var != null) {
                gw1Var.pc(yd2Var, -1, gw1Var.F2, gw1Var.G2);
                gw1Var.E2 = null;
            }
            gw1Var.y3 = false;
            gw1Var.z3 = false;
            gw1Var.A3 = false;
            gw1Var.B3 = false;
            gw1Var.B7(true);
            gw1Var.C7(true);
            if (joa.o() == 0) {
                int i2 = gw1.Pd;
                uv7.e().k(uv7.m1, 512);
            }
            uv7.e().k(uv7.o1, new Object[0]);
            gw1Var.A0.setOverScrollMode(0);
            gw1Var.w9.U();
            gw1Var.Hd(false);
            gw1Var.Ua = false;
            return;
        }
        xm5 xm5Var = gw1Var.N1;
        if (xm5Var != null && xm5Var.W) {
            xm5Var.f(true);
        }
        jo joVar = gw1Var.l3;
        if (joVar != null && joVar.getVisibility() == 0 && gw1Var.U7()) {
            bm.w1(gw1Var.getParentActivity().getCurrentFocus());
        }
        gw1Var.Va();
        if (i == 2) {
            gw1Var.R4 = true;
            gw1Var.A3 = true;
        } else if (i == 1) {
            gw1Var.E2 = null;
            gw1Var.R4 = true;
            gw1Var.y3 = true;
            gw1Var.z3 = true;
            gw1Var.B3 = true;
            gw1Var.A3 = true;
        }
        if (joa.o() == 0) {
            int i3 = gw1.Pd;
            uv7.e().k(uv7.l1, 512);
        }
        uv7.e().k(uv7.n1, new Object[0]);
        dg2 dg2Var = gw1Var.Aa;
        if (dg2Var != null && dg2Var.d()) {
            gw1Var.Aa.setHiddenByScroll(true);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        gw1 gw1Var = this.d;
        gw1Var.A0.invalidate();
        if (i2 < 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        int K0 = gw1Var.C0.K0();
        y37 y37Var = null;
        if (((i2 != 0 && gw1Var.Ua && recyclerView.getScrollState() == 2) || recyclerView.getScrollState() == 1) && gw1Var.b5 != 0) {
            if (this.b && !gw1Var.c5) {
                if (!gw1Var.A0.W1 && K0 != -1) {
                    int M0 = gw1Var.C0.M0();
                    db7 db7Var = null;
                    while (true) {
                        if (M0 >= K0) {
                            View m = gw1Var.C0.m(M0);
                            if (f7e.c(m)) {
                                db7Var = f7e.a(m);
                            }
                            if (db7Var != null && gw1Var.b5 == db7Var.f1()) {
                                z4 = true;
                                break;
                            }
                            M0--;
                        } else {
                            z4 = false;
                            break;
                        }
                    }
                    if (!z4 && db7Var != null && db7Var.f1() < gw1Var.b5) {
                        gw1Var.b5 = 0;
                    }
                }
            } else {
                gw1Var.b5 = 0;
            }
        }
        if (recyclerView.getScrollState() == 1) {
            gw1Var.c5 = false;
            if (!gw1Var.R4 && i2 != 0) {
                gw1Var.R4 = true;
            }
        }
        if (i2 != 0) {
            gw1Var.D7(true);
            if (gw1Var.y3 && !gw1Var.u3) {
                if (gw1Var.e8 != Integer.MAX_VALUE) {
                    gw1Var.ab();
                    gw1Var.Hd(false);
                }
                gw1Var.gc(true);
            }
        }
        if (gw1Var.O7() && i2 != 0 && gw1Var.z3 && !gw1Var.u3) {
            if (gw1Var.e8 != Integer.MAX_VALUE) {
                gw1Var.ab();
                gw1Var.Hd(false);
            }
            gw1Var.hc(true);
        }
        gw1Var.l5(true);
        if (K0 != -1) {
            gw1Var.D0.b();
            if (K0 == 0 && gw1Var.W6[0]) {
                if (i2 >= 0) {
                    gw1Var.F9 = false;
                    gw1Var.ed();
                }
            } else {
                y37[] y37VarArr = gw1Var.y1.e;
                if (1 < y37VarArr.length) {
                    y37Var = y37VarArr[1];
                }
                if (y37Var != null && ((on0) y37Var.c).f) {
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
                            gw1Var.F9 = true;
                            gw1Var.ed();
                            gw1Var.z1 = true;
                        }
                    }
                } else if (gw1Var.z1 && z3) {
                    float f2 = this.a + i2;
                    this.a = f2;
                    if (f2 < (-i3)) {
                        gw1Var.F9 = false;
                        gw1Var.ed();
                        this.a = 0.0f;
                    }
                }
            }
        }
        gw1Var.M7();
        gw1Var.w9.F();
        ArrayList arrayList = gw1Var.Za.G;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            if (!((uy3) arrayList.get(i4)).c) {
                ((uy3) arrayList.get(i4)).b -= i2;
            }
        }
        wd9 wd9Var = wd9.B;
        if (wd9Var != null) {
            wd9Var.r -= i2;
            if (i2 != 0) {
                wd9Var.u = true;
            }
        }
        gw1Var.t5(false);
        xm5 xm5Var = gw1Var.M1;
        if (xm5Var != null) {
            if (xm5Var.W) {
                xm5Var.f(true);
            } else if (!gw1Var.Wc) {
                gw1Var.Vc = System.currentTimeMillis();
                bm.r(new iq1(gw1Var, (byte) 6));
                bm.g3(new iq1(gw1Var, (byte) 6), 2000L);
            }
        }
        fu1 fu1Var = gw1Var.Q1;
        if (fu1Var != null && fu1Var.W) {
            fu1Var.f(true);
        }
        xm5 xm5Var2 = gw1Var.O1;
        if (xm5Var2 != null && xm5Var2.W) {
            xm5Var2.f(true);
        } else {
            bm.r(new iq1(gw1Var, (byte) 7));
            bm.g3(new iq1(gw1Var, (byte) 7), 2000L);
        }
        xm5 xm5Var3 = gw1Var.P1;
        if (xm5Var3 != null) {
            xm5Var3.f(true);
        }
        ws1 ws1Var = gw1Var.a0;
        if (ws1Var != null) {
            ws1Var.L0();
        }
        j5b j5bVar = gw1Var.xd;
        if (j5bVar != null) {
            j5bVar.invalidate();
        }
        qw1 qw1Var = gw1Var.Rc;
        if (qw1Var != null && qw1Var.b > 0) {
            int childCount = qw1Var.a.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = qw1Var.a.getChildAt(i5);
                if (childAt instanceof yd2) {
                    z2 = qw1Var.a(((yd2) childAt).getMessageObject());
                } else if (childAt instanceof lm1) {
                    z2 = qw1Var.a(((lm1) childAt).getMessageObject());
                } else {
                    z2 = false;
                }
                if (z2) {
                    return;
                }
            }
            qw1Var.b(0, 0L);
        }
    }
}
