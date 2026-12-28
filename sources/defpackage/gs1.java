package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class gs1 extends ag9 {
    public boolean b;
    public final yv1 d;
    public float a = 0.0f;
    public final int c = nm.M(100.0f);

    public gs1(yv1 yv1Var) {
        this.d = yv1Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        yv1 yv1Var = this.d;
        if (i == 0) {
            od2 od2Var = yv1Var.I2;
            if (od2Var != null) {
                yv1Var.Fc(od2Var, -1, yv1Var.J2, yv1Var.K2);
                yv1Var.I2 = null;
            }
            yv1Var.C3 = false;
            yv1Var.D3 = false;
            yv1Var.E3 = false;
            yv1Var.F3 = false;
            yv1Var.N7(true);
            yv1Var.O7(true);
            if (fna.o() == 0) {
                int i2 = yv1.Yd;
                yv7.e().k(yv7.m1, 512);
            }
            yv7.e().k(yv7.o1, new Object[0]);
            yv1Var.E0.setOverScrollMode(0);
            yv1Var.D9.U();
            yv1Var.Zd(false);
            yv1Var.bb = false;
            return;
        }
        ym5 ym5Var = yv1Var.R1;
        if (ym5Var != null && ym5Var.c0) {
            ym5Var.f(true);
        }
        vo voVar = yv1Var.p3;
        if (voVar != null && voVar.getVisibility() == 0 && yv1Var.g8()) {
            nm.x1(yv1Var.getParentActivity().getCurrentFocus());
        }
        yv1Var.jb();
        if (i == 2) {
            yv1Var.W4 = true;
            yv1Var.E3 = true;
        } else if (i == 1) {
            yv1Var.I2 = null;
            yv1Var.W4 = true;
            yv1Var.C3 = true;
            yv1Var.D3 = true;
            yv1Var.F3 = true;
            yv1Var.E3 = true;
        }
        if (fna.o() == 0) {
            int i3 = yv1.Yd;
            yv7.e().k(yv7.l1, 512);
        }
        yv7.e().k(yv7.n1, new Object[0]);
        rf2 rf2Var = yv1Var.Ha;
        if (rf2Var != null && rf2Var.d()) {
            yv1Var.Ha.setHiddenByScroll(true);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        yv1 yv1Var = this.d;
        yv1Var.E0.invalidate();
        if (i2 < 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        int K0 = yv1Var.G0.K0();
        w37 w37Var = null;
        if (((i2 != 0 && yv1Var.bb && recyclerView.getScrollState() == 2) || recyclerView.getScrollState() == 1) && yv1Var.g5 != 0) {
            if (this.b && !yv1Var.h5) {
                if (!yv1Var.E0.Z1 && K0 != -1) {
                    int M0 = yv1Var.G0.M0();
                    xa7 xa7Var = null;
                    while (true) {
                        if (M0 >= K0) {
                            View m = yv1Var.G0.m(M0);
                            if (hwg.c(m)) {
                                xa7Var = hwg.a(m);
                            }
                            if (xa7Var != null && yv1Var.g5 == xa7Var.j1()) {
                                z4 = true;
                                break;
                            }
                            M0--;
                        } else {
                            z4 = false;
                            break;
                        }
                    }
                    if (!z4 && xa7Var != null && xa7Var.j1() < yv1Var.g5) {
                        yv1Var.g5 = 0;
                    }
                }
            } else {
                yv1Var.g5 = 0;
            }
        }
        if (recyclerView.getScrollState() == 1) {
            yv1Var.h5 = false;
            if (!yv1Var.W4 && i2 != 0) {
                yv1Var.W4 = true;
            }
        }
        if (i2 != 0) {
            yv1Var.P7(true);
            if (yv1Var.C3 && !yv1Var.y3) {
                if (yv1Var.k8 != Integer.MAX_VALUE) {
                    yv1Var.ob();
                    yv1Var.Zd(false);
                }
                yv1Var.wc(true);
            }
        }
        if (yv1Var.a8() && i2 != 0 && yv1Var.D3 && !yv1Var.y3) {
            if (yv1Var.k8 != Integer.MAX_VALUE) {
                yv1Var.ob();
                yv1Var.Zd(false);
            }
            yv1Var.xc(true);
        }
        yv1Var.t5(true);
        if (K0 != -1) {
            yv1Var.H0.b();
            if (K0 == 0 && yv1Var.b7[0]) {
                if (i2 >= 0) {
                    yv1Var.M9 = false;
                    yv1Var.wd();
                }
            } else {
                w37[] w37VarArr = yv1Var.C1.e;
                if (1 < w37VarArr.length) {
                    w37Var = w37VarArr[1];
                }
                if (w37Var != null && ((fo0) w37Var.c).f) {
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
                            yv1Var.M9 = true;
                            yv1Var.wd();
                            yv1Var.D1 = true;
                        }
                    }
                } else if (yv1Var.D1 && z3) {
                    float f2 = this.a + i2;
                    this.a = f2;
                    if (f2 < (-i3)) {
                        yv1Var.M9 = false;
                        yv1Var.wd();
                        this.a = 0.0f;
                    }
                }
            }
        }
        yv1Var.Y7();
        yv1Var.D9.F();
        ArrayList arrayList = yv1Var.gb.J;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            if (!((qz3) arrayList.get(i4)).c) {
                ((qz3) arrayList.get(i4)).b -= i2;
            }
        }
        ed9 ed9Var = ed9.B;
        if (ed9Var != null) {
            ed9Var.r -= i2;
            if (i2 != 0) {
                ed9Var.u = true;
            }
        }
        yv1Var.B5(false);
        ym5 ym5Var = yv1Var.Q1;
        if (ym5Var != null) {
            if (ym5Var.c0) {
                ym5Var.f(true);
            } else if (!yv1Var.fd) {
                yv1Var.ed = System.currentTimeMillis();
                nm.r(new kq1(yv1Var, (byte) 7));
                nm.i3(new kq1(yv1Var, (byte) 7), 2000L);
            }
        }
        zt1 zt1Var = yv1Var.U1;
        if (zt1Var != null && zt1Var.c0) {
            zt1Var.f(true);
        }
        ym5 ym5Var2 = yv1Var.S1;
        if (ym5Var2 != null && ym5Var2.c0) {
            ym5Var2.f(true);
        } else {
            nm.r(new kq1(yv1Var, (byte) 8));
            nm.i3(new kq1(yv1Var, (byte) 8), 2000L);
        }
        ym5 ym5Var3 = yv1Var.T1;
        if (ym5Var3 != null) {
            ym5Var3.f(true);
        }
        rs1 rs1Var = yv1Var.e0;
        if (rs1Var != null) {
            rs1Var.P0();
        }
        q3b q3bVar = yv1Var.Gd;
        if (q3bVar != null) {
            q3bVar.invalidate();
        }
        hw1 hw1Var = yv1Var.ad;
        if (hw1Var != null && hw1Var.b > 0) {
            int childCount = hw1Var.a.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = hw1Var.a.getChildAt(i5);
                if (childAt instanceof od2) {
                    z2 = hw1Var.a(((od2) childAt).getMessageObject());
                } else if (childAt instanceof om1) {
                    z2 = hw1Var.a(((om1) childAt).getMessageObject());
                } else {
                    z2 = false;
                }
                if (z2) {
                    return;
                }
            }
            hw1Var.b(0, 0L);
        }
    }
}
