package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class ns1 extends yf9 {
    public boolean b;
    public final kw1 d;
    public float a = 0.0f;
    public final int c = bm.M(100.0f);

    public ns1(kw1 kw1Var) {
        this.d = kw1Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        kw1 kw1Var = this.d;
        if (i == 0) {
            vd2 vd2Var = kw1Var.E2;
            if (vd2Var != null) {
                kw1Var.rc(vd2Var, -1, kw1Var.F2, kw1Var.G2);
                kw1Var.E2 = null;
            }
            kw1Var.y3 = false;
            kw1Var.z3 = false;
            kw1Var.A3 = false;
            kw1Var.B3 = false;
            kw1Var.E7(true);
            kw1Var.F7(true);
            if (bna.o() == 0) {
                int i2 = kw1.Md;
                dv7.e().k(dv7.m1, 512);
            }
            dv7.e().k(dv7.o1, new Object[0]);
            kw1Var.A0.setOverScrollMode(0);
            kw1Var.w9.U();
            kw1Var.Id(false);
            kw1Var.Ra = false;
            return;
        }
        yl5 yl5Var = kw1Var.N1;
        if (yl5Var != null && yl5Var.W) {
            yl5Var.f(true);
        }
        io ioVar = kw1Var.l3;
        if (ioVar != null && ioVar.getVisibility() == 0 && kw1Var.X7()) {
            bm.w1(kw1Var.getParentActivity().getCurrentFocus());
        }
        kw1Var.Ya();
        if (i == 2) {
            kw1Var.R4 = true;
            kw1Var.A3 = true;
        } else if (i == 1) {
            kw1Var.E2 = null;
            kw1Var.R4 = true;
            kw1Var.y3 = true;
            kw1Var.z3 = true;
            kw1Var.B3 = true;
            kw1Var.A3 = true;
        }
        if (bna.o() == 0) {
            int i3 = kw1.Md;
            dv7.e().k(dv7.l1, 512);
        }
        dv7.e().k(dv7.n1, new Object[0]);
        vf2 vf2Var = kw1Var.xa;
        if (vf2Var != null && vf2Var.d()) {
            kw1Var.xa.setHiddenByScroll(true);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        kw1 kw1Var = this.d;
        kw1Var.A0.invalidate();
        if (i2 < 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        int K0 = kw1Var.C0.K0();
        j37 j37Var = null;
        if (((i2 != 0 && kw1Var.Ra && recyclerView.getScrollState() == 2) || recyclerView.getScrollState() == 1) && kw1Var.b5 != 0) {
            if (this.b && !kw1Var.c5) {
                if (!kw1Var.A0.W1 && K0 != -1) {
                    int M0 = kw1Var.C0.M0();
                    pa7 pa7Var = null;
                    while (true) {
                        if (M0 >= K0) {
                            View m = kw1Var.C0.m(M0);
                            if (m instanceof vd2) {
                                pa7Var = ((vd2) m).getMessageObject();
                            } else if (m instanceof pm1) {
                                pa7Var = ((pm1) m).getMessageObject();
                            }
                            if (pa7Var != null && kw1Var.b5 == pa7Var.f1()) {
                                z4 = true;
                                break;
                            }
                            M0--;
                        } else {
                            z4 = false;
                            break;
                        }
                    }
                    if (!z4 && pa7Var != null && pa7Var.f1() < kw1Var.b5) {
                        kw1Var.b5 = 0;
                    }
                }
            } else {
                kw1Var.b5 = 0;
            }
        }
        if (recyclerView.getScrollState() == 1) {
            kw1Var.c5 = false;
            if (!kw1Var.R4 && i2 != 0) {
                kw1Var.R4 = true;
            }
        }
        if (i2 != 0) {
            kw1Var.G7(true);
            if (kw1Var.y3 && !kw1Var.u3) {
                if (kw1Var.e8 != Integer.MAX_VALUE) {
                    kw1Var.db();
                    kw1Var.Id(false);
                }
                kw1Var.ic(true);
            }
        }
        if (kw1Var.R7() && i2 != 0 && kw1Var.z3 && !kw1Var.u3) {
            if (kw1Var.e8 != Integer.MAX_VALUE) {
                kw1Var.db();
                kw1Var.Id(false);
            }
            kw1Var.jc(true);
        }
        kw1Var.m5(true);
        if (K0 != -1) {
            kw1Var.D0.b();
            if (K0 == 0 && kw1Var.W6[0]) {
                if (i2 >= 0) {
                    kw1Var.F9 = false;
                    kw1Var.fd();
                }
            } else {
                j37[] j37VarArr = kw1Var.y1.e;
                if (1 < j37VarArr.length) {
                    j37Var = j37VarArr[1];
                }
                if (j37Var != null && ((nn0) j37Var.c).f) {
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
                            kw1Var.F9 = true;
                            kw1Var.fd();
                            kw1Var.z1 = true;
                        }
                    }
                } else if (kw1Var.z1 && z3) {
                    float f2 = this.a + i2;
                    this.a = f2;
                    if (f2 < (-i3)) {
                        kw1Var.F9 = false;
                        kw1Var.fd();
                        this.a = 0.0f;
                    }
                }
            }
        }
        kw1Var.P7();
        kw1Var.w9.F();
        ArrayList arrayList = kw1Var.Wa.G;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            if (!((gy3) arrayList.get(i4)).c) {
                ((gy3) arrayList.get(i4)).b -= i2;
            }
        }
        xc9 xc9Var = xc9.B;
        if (xc9Var != null) {
            xc9Var.r -= i2;
            if (i2 != 0) {
                xc9Var.u = true;
            }
        }
        kw1Var.u5(false);
        yl5 yl5Var = kw1Var.M1;
        if (yl5Var != null) {
            if (yl5Var.W) {
                yl5Var.f(true);
            } else if (!kw1Var.Tc) {
                kw1Var.Sc = System.currentTimeMillis();
                bm.r(new mq1(kw1Var, (byte) 6));
                bm.g3(new mq1(kw1Var, (byte) 6), 2000L);
            }
        }
        iu1 iu1Var = kw1Var.Q1;
        if (iu1Var != null && iu1Var.W) {
            iu1Var.f(true);
        }
        yl5 yl5Var2 = kw1Var.O1;
        if (yl5Var2 != null && yl5Var2.W) {
            yl5Var2.f(true);
        } else {
            bm.r(new mq1(kw1Var, (byte) 7));
            bm.g3(new mq1(kw1Var, (byte) 7), 2000L);
        }
        yl5 yl5Var3 = kw1Var.P1;
        if (yl5Var3 != null) {
            yl5Var3.f(true);
        }
        ys1 ys1Var = kw1Var.a0;
        if (ys1Var != null) {
            ys1Var.L0();
        }
        v3b v3bVar = kw1Var.ud;
        if (v3bVar != null) {
            v3bVar.invalidate();
        }
        tw1 tw1Var = kw1Var.Oc;
        if (tw1Var != null && tw1Var.b > 0) {
            int childCount = tw1Var.a.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = tw1Var.a.getChildAt(i5);
                if (childAt instanceof vd2) {
                    z2 = tw1Var.a(((vd2) childAt).getMessageObject());
                } else if (childAt instanceof pm1) {
                    z2 = tw1Var.a(((pm1) childAt).getMessageObject());
                } else {
                    z2 = false;
                }
                if (z2) {
                    return;
                }
            }
            tw1Var.b(0, 0L);
        }
    }
}
