package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class nr1 extends hc9 {
    public boolean b;
    public final wu1 d;
    public float a = 0.0f;
    public final int c = pm.M(100.0f);

    public nr1(wu1 wu1Var) {
        this.d = wu1Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        wu1 wu1Var = this.d;
        if (i == 0) {
            hc2 hc2Var = wu1Var.I2;
            if (hc2Var != null) {
                wu1Var.Hc(hc2Var, -1, wu1Var.J2, wu1Var.K2);
                wu1Var.I2 = null;
            }
            wu1Var.C3 = false;
            wu1Var.D3 = false;
            wu1Var.E3 = false;
            wu1Var.F3 = false;
            wu1Var.N7(true);
            wu1Var.O7(true);
            if (oia.o() == 0) {
                int i2 = wu1.Yd;
                ws7.e().k(ws7.m1, 512);
            }
            ws7.e().k(ws7.o1, new Object[0]);
            wu1Var.E0.setOverScrollMode(0);
            wu1Var.D9.U();
            wu1Var.be(false);
            wu1Var.bb = false;
            return;
        }
        wj5 wj5Var = wu1Var.R1;
        if (wj5Var != null && wj5Var.c0) {
            wj5Var.f(true);
        }
        xo xoVar = wu1Var.p3;
        if (xoVar != null && xoVar.getVisibility() == 0 && wu1Var.g8()) {
            pm.x1(wu1Var.getParentActivity().getCurrentFocus());
        }
        wu1Var.jb();
        if (i == 2) {
            wu1Var.W4 = true;
            wu1Var.E3 = true;
        } else if (i == 1) {
            wu1Var.I2 = null;
            wu1Var.W4 = true;
            wu1Var.C3 = true;
            wu1Var.D3 = true;
            wu1Var.F3 = true;
            wu1Var.E3 = true;
        }
        if (oia.o() == 0) {
            int i3 = wu1.Yd;
            ws7.e().k(ws7.l1, 512);
        }
        ws7.e().k(ws7.n1, new Object[0]);
        ie2 ie2Var = wu1Var.Ha;
        if (ie2Var != null && ie2Var.d()) {
            wu1Var.Ha.setHiddenByScroll(true);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        wu1 wu1Var = this.d;
        wu1Var.E0.invalidate();
        if (i2 < 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        int K0 = wu1Var.G0.K0();
        f17 f17Var = null;
        if (((i2 != 0 && wu1Var.bb && recyclerView.getScrollState() == 2) || recyclerView.getScrollState() == 1) && wu1Var.g5 != 0) {
            if (this.b && !wu1Var.h5) {
                if (!wu1Var.E0.Z1 && K0 != -1) {
                    int M0 = wu1Var.G0.M0();
                    z77 z77Var = null;
                    while (true) {
                        if (M0 >= K0) {
                            View m = wu1Var.G0.m(M0);
                            if (mmh.c(m)) {
                                z77Var = mmh.a(m);
                            }
                            if (z77Var != null && wu1Var.g5 == z77Var.j1()) {
                                z4 = true;
                                break;
                            }
                            M0--;
                        } else {
                            z4 = false;
                            break;
                        }
                    }
                    if (!z4 && z77Var != null && z77Var.j1() < wu1Var.g5) {
                        wu1Var.g5 = 0;
                    }
                }
            } else {
                wu1Var.g5 = 0;
            }
        }
        if (recyclerView.getScrollState() == 1) {
            wu1Var.h5 = false;
            if (!wu1Var.W4 && i2 != 0) {
                wu1Var.W4 = true;
            }
        }
        if (i2 != 0) {
            wu1Var.P7(true);
            if (wu1Var.C3 && !wu1Var.y3) {
                if (wu1Var.k8 != Integer.MAX_VALUE) {
                    wu1Var.ob();
                    wu1Var.be(false);
                }
                wu1Var.yc(true);
            }
        }
        if (wu1Var.a8() && i2 != 0 && wu1Var.D3 && !wu1Var.y3) {
            if (wu1Var.k8 != Integer.MAX_VALUE) {
                wu1Var.ob();
                wu1Var.be(false);
            }
            wu1Var.zc(true);
        }
        wu1Var.t5(true);
        if (K0 != -1) {
            wu1Var.H0.b();
            if (K0 == 0 && wu1Var.b7[0]) {
                if (i2 >= 0) {
                    wu1Var.M9 = false;
                    wu1Var.yd();
                }
            } else {
                f17[] f17VarArr = wu1Var.C1.e;
                if (1 < f17VarArr.length) {
                    f17Var = f17VarArr[1];
                }
                if (f17Var != null && ((zn0) f17Var.c).f) {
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
                            wu1Var.M9 = true;
                            wu1Var.yd();
                            wu1Var.D1 = true;
                        }
                    }
                } else if (wu1Var.D1 && z3) {
                    float f2 = this.a + i2;
                    this.a = f2;
                    if (f2 < (-i3)) {
                        wu1Var.M9 = false;
                        wu1Var.yd();
                        this.a = 0.0f;
                    }
                }
            }
        }
        wu1Var.Y7();
        wu1Var.D9.F();
        ArrayList arrayList = wu1Var.gb.J;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            if (!((ay3) arrayList.get(i4)).c) {
                ((ay3) arrayList.get(i4)).b -= i2;
            }
        }
        l99 l99Var = l99.B;
        if (l99Var != null) {
            l99Var.r -= i2;
            if (i2 != 0) {
                l99Var.u = true;
            }
        }
        wu1Var.B5(false);
        wj5 wj5Var = wu1Var.Q1;
        if (wj5Var != null) {
            if (wj5Var.c0) {
                wj5Var.f(true);
            } else if (!wu1Var.fd) {
                wu1Var.ed = System.currentTimeMillis();
                pm.r(new tp1(wu1Var, (byte) 7));
                pm.i3(new tp1(wu1Var, (byte) 7), 2000L);
            }
        }
        dt1 dt1Var = wu1Var.U1;
        if (dt1Var != null && dt1Var.c0) {
            dt1Var.f(true);
        }
        wj5 wj5Var2 = wu1Var.S1;
        if (wj5Var2 != null && wj5Var2.c0) {
            wj5Var2.f(true);
        } else {
            pm.r(new tp1(wu1Var, (byte) 8));
            pm.i3(new tp1(wu1Var, (byte) 8), 2000L);
        }
        wj5 wj5Var3 = wu1Var.T1;
        if (wj5Var3 != null) {
            wj5Var3.f(true);
        }
        xr1 xr1Var = wu1Var.e0;
        if (xr1Var != null) {
            xr1Var.P0();
        }
        nya nyaVar = wu1Var.Gd;
        if (nyaVar != null) {
            nyaVar.invalidate();
        }
        fv1 fv1Var = wu1Var.ad;
        if (fv1Var != null && fv1Var.b > 0) {
            int childCount = fv1Var.a.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = fv1Var.a.getChildAt(i5);
                if (childAt instanceof hc2) {
                    z2 = fv1Var.a(((hc2) childAt).getMessageObject());
                } else if (childAt instanceof wl1) {
                    z2 = fv1Var.a(((wl1) childAt).getMessageObject());
                } else {
                    z2 = false;
                }
                if (z2) {
                    return;
                }
            }
            fv1Var.b(0, 0L);
        }
    }
}
