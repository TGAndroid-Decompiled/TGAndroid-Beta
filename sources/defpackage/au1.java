package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class au1 extends lp9 {
    public boolean b;
    public final yx1 d;
    public float a = 0.0f;
    public final int c = cn.M(100.0f);

    public au1(yx1 yx1Var) {
        this.d = yx1Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        yx1 yx1Var = this.d;
        if (i == 0) {
            eg2 eg2Var = yx1Var.I2;
            if (eg2Var != null) {
                yx1Var.Bc(eg2Var, -1, yx1Var.J2, yx1Var.K2);
                yx1Var.I2 = null;
            }
            yx1Var.C3 = false;
            yx1Var.D3 = false;
            yx1Var.E3 = false;
            yx1Var.F3 = false;
            yx1Var.K7(true);
            yx1Var.L7(true);
            if (yxa.o() == 0) {
                int i2 = yx1.Xd;
                j38.e().k(j38.m1, 512);
            }
            j38.e().k(j38.o1, new Object[0]);
            yx1Var.E0.setOverScrollMode(0);
            yx1Var.C9.U();
            yx1Var.Ud(false);
            yx1Var.ab = false;
            return;
        }
        ws5 ws5Var = yx1Var.R1;
        if (ws5Var != null && ws5Var.c0) {
            ws5Var.f(true);
        }
        kp kpVar = yx1Var.p3;
        if (kpVar != null && kpVar.getVisibility() == 0 && yx1Var.c8()) {
            cn.x1(yx1Var.getParentActivity().getCurrentFocus());
        }
        yx1Var.fb();
        if (i == 2) {
            yx1Var.V4 = true;
            yx1Var.E3 = true;
        } else if (i == 1) {
            yx1Var.I2 = null;
            yx1Var.V4 = true;
            yx1Var.C3 = true;
            yx1Var.D3 = true;
            yx1Var.F3 = true;
            yx1Var.E3 = true;
        }
        if (yxa.o() == 0) {
            int i3 = yx1.Xd;
            j38.e().k(j38.l1, 512);
        }
        j38.e().k(j38.n1, new Object[0]);
        ji2 ji2Var = yx1Var.Ga;
        if (ji2Var != null && ji2Var.d()) {
            yx1Var.Ga.setHiddenByScroll(true);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        yx1 yx1Var = this.d;
        yx1Var.E0.invalidate();
        if (i2 < 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        int K0 = yx1Var.G0.K0();
        bb7 bb7Var = null;
        if (((i2 != 0 && yx1Var.ab && recyclerView.getScrollState() == 2) || recyclerView.getScrollState() == 1) && yx1Var.f5 != 0) {
            if (this.b && !yx1Var.g5) {
                if (!yx1Var.E0.Z1 && K0 != -1) {
                    int M0 = yx1Var.G0.M0();
                    fi7 fi7Var = null;
                    while (true) {
                        if (M0 >= K0) {
                            View m = yx1Var.G0.m(M0);
                            if (rke.c(m)) {
                                fi7Var = rke.a(m);
                            }
                            if (fi7Var != null && yx1Var.f5 == fi7Var.i1()) {
                                z4 = true;
                                break;
                            }
                            M0--;
                        } else {
                            z4 = false;
                            break;
                        }
                    }
                    if (!z4 && fi7Var != null && fi7Var.i1() < yx1Var.f5) {
                        yx1Var.f5 = 0;
                    }
                }
            } else {
                yx1Var.f5 = 0;
            }
        }
        if (recyclerView.getScrollState() == 1) {
            yx1Var.g5 = false;
            if (!yx1Var.V4 && i2 != 0) {
                yx1Var.V4 = true;
            }
        }
        if (i2 != 0) {
            yx1Var.M7(true);
            if (yx1Var.C3 && !yx1Var.y3) {
                if (yx1Var.j8 != Integer.MAX_VALUE) {
                    yx1Var.kb();
                    yx1Var.Ud(false);
                }
                yx1Var.sc(true);
            }
        }
        if (yx1Var.X7() && i2 != 0 && yx1Var.D3 && !yx1Var.y3) {
            if (yx1Var.j8 != Integer.MAX_VALUE) {
                yx1Var.kb();
                yx1Var.Ud(false);
            }
            yx1Var.tc(true);
        }
        yx1Var.s5(true);
        if (K0 != -1) {
            yx1Var.H0.b();
            if (K0 == 0 && yx1Var.a7[0]) {
                if (i2 >= 0) {
                    yx1Var.L9 = false;
                    yx1Var.rd();
                }
            } else {
                bb7[] bb7VarArr = yx1Var.C1.e;
                if (1 < bb7VarArr.length) {
                    bb7Var = bb7VarArr[1];
                }
                if (bb7Var != null && ((fp0) bb7Var.c).f) {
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
                            yx1Var.L9 = true;
                            yx1Var.rd();
                            yx1Var.D1 = true;
                        }
                    }
                } else if (yx1Var.D1 && z3) {
                    float f2 = this.a + i2;
                    this.a = f2;
                    if (f2 < (-i3)) {
                        yx1Var.L9 = false;
                        yx1Var.rd();
                        this.a = 0.0f;
                    }
                }
            }
        }
        yx1Var.V7();
        yx1Var.C9.F();
        ArrayList arrayList = yx1Var.fb.J;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            if (!((x24) arrayList.get(i4)).c) {
                ((x24) arrayList.get(i4)).b -= i2;
            }
        }
        lm9 lm9Var = lm9.B;
        if (lm9Var != null) {
            lm9Var.r -= i2;
            if (i2 != 0) {
                lm9Var.u = true;
            }
        }
        yx1Var.A5(false);
        ws5 ws5Var = yx1Var.Q1;
        if (ws5Var != null) {
            if (ws5Var.c0) {
                ws5Var.f(true);
            } else if (!yx1Var.ed) {
                yx1Var.dd = System.currentTimeMillis();
                cn.r(new bs1(yx1Var, (byte) 7));
                cn.h3(new bs1(yx1Var, (byte) 7), 2000L);
            }
        }
        vv1 vv1Var = yx1Var.U1;
        if (vv1Var != null && vv1Var.c0) {
            vv1Var.f(true);
        }
        ws5 ws5Var2 = yx1Var.S1;
        if (ws5Var2 != null && ws5Var2.c0) {
            ws5Var2.f(true);
        } else {
            cn.r(new bs1(yx1Var, (byte) 8));
            cn.h3(new bs1(yx1Var, (byte) 8), 2000L);
        }
        ws5 ws5Var3 = yx1Var.T1;
        if (ws5Var3 != null) {
            ws5Var3.f(true);
        }
        lu1 lu1Var = yx1Var.e0;
        if (lu1Var != null) {
            lu1Var.P0();
        }
        afb afbVar = yx1Var.Fd;
        if (afbVar != null) {
            afbVar.invalidate();
        }
        iy1 iy1Var = yx1Var.Zc;
        if (iy1Var != null && iy1Var.b > 0) {
            int childCount = iy1Var.a.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = iy1Var.a.getChildAt(i5);
                if (childAt instanceof eg2) {
                    z2 = iy1Var.a(((eg2) childAt).getMessageObject());
                } else if (childAt instanceof fo1) {
                    z2 = iy1Var.a(((fo1) childAt).getMessageObject());
                } else {
                    z2 = false;
                }
                if (z2) {
                    return;
                }
            }
            iy1Var.b(0, 0L);
        }
    }
}
