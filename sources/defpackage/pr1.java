package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class pr1 extends lc9 {
    public boolean b;
    public final ov1 d;
    public float a = 0.0f;
    public final int c = gl.M(100.0f);

    public pr1(ov1 ov1Var) {
        this.d = ov1Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        ov1 ov1Var = this.d;
        if (i == 0) {
            yc2 yc2Var = ov1Var.E2;
            if (yc2Var != null) {
                ov1Var.oc(yc2Var, -1, ov1Var.F2, ov1Var.G2);
                ov1Var.E2 = null;
            }
            ov1Var.y3 = false;
            ov1Var.z3 = false;
            ov1Var.A3 = false;
            ov1Var.B3 = false;
            ov1Var.D7(true);
            ov1Var.E7(true);
            if (sja.o() == 0) {
                int i2 = ov1.Ed;
                kr7.e().k(kr7.k1, 512);
            }
            kr7.e().k(kr7.m1, new Object[0]);
            ov1Var.A0.setOverScrollMode(0);
            ov1Var.w9.U();
            ov1Var.Ed(false);
            ov1Var.Ra = false;
            return;
        }
        kj5 kj5Var = ov1Var.N1;
        if (kj5Var != null && kj5Var.W) {
            kj5Var.f(true);
        }
        hn hnVar = ov1Var.l3;
        if (hnVar != null && hnVar.getVisibility() == 0 && ov1Var.W7()) {
            gl.u1(ov1Var.getParentActivity().getCurrentFocus());
        }
        ov1Var.Xa();
        if (i == 2) {
            ov1Var.R4 = true;
            ov1Var.A3 = true;
        } else if (i == 1) {
            ov1Var.E2 = null;
            ov1Var.R4 = true;
            ov1Var.y3 = true;
            ov1Var.z3 = true;
            ov1Var.B3 = true;
            ov1Var.A3 = true;
        }
        if (sja.o() == 0) {
            int i3 = ov1.Ed;
            kr7.e().k(kr7.j1, 512);
        }
        kr7.e().k(kr7.l1, new Object[0]);
        ze2 ze2Var = ov1Var.xa;
        if (ze2Var != null && ze2Var.d()) {
            ov1Var.xa.setHiddenByScroll(true);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        ov1 ov1Var = this.d;
        ov1Var.A0.invalidate();
        if (i2 < 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        int K0 = ov1Var.C0.K0();
        u07 u07Var = null;
        if (((i2 != 0 && ov1Var.Ra && recyclerView.getScrollState() == 2) || recyclerView.getScrollState() == 1) && ov1Var.b5 != 0) {
            if (this.b && !ov1Var.c5) {
                if (!ov1Var.A0.W1 && K0 != -1) {
                    int M0 = ov1Var.C0.M0();
                    z77 z77Var = null;
                    while (true) {
                        if (M0 >= K0) {
                            View m = ov1Var.C0.m(M0);
                            if (m instanceof yc2) {
                                z77Var = ((yc2) m).getMessageObject();
                            } else if (m instanceof rl1) {
                                z77Var = ((rl1) m).getMessageObject();
                            }
                            if (z77Var != null && ov1Var.b5 == z77Var.e1()) {
                                z4 = true;
                                break;
                            }
                            M0--;
                        } else {
                            z4 = false;
                            break;
                        }
                    }
                    if (!z4 && z77Var != null && z77Var.e1() < ov1Var.b5) {
                        ov1Var.b5 = 0;
                    }
                }
            } else {
                ov1Var.b5 = 0;
            }
        }
        if (recyclerView.getScrollState() == 1) {
            ov1Var.c5 = false;
            if (!ov1Var.R4 && i2 != 0) {
                ov1Var.R4 = true;
            }
        }
        if (i2 != 0) {
            ov1Var.m1.getClass();
            ov1Var.F7(true);
            if (ov1Var.y3 && !ov1Var.u3) {
                if (ov1Var.e8 != Integer.MAX_VALUE) {
                    ov1Var.cb();
                    ov1Var.Ed(false);
                }
                ov1Var.fc(true);
            }
        }
        if (ov1Var.Q7() && i2 != 0 && ov1Var.z3 && !ov1Var.u3) {
            if (ov1Var.e8 != Integer.MAX_VALUE) {
                ov1Var.cb();
                ov1Var.Ed(false);
            }
            ov1Var.gc(true);
        }
        ov1Var.l5(true);
        if (K0 != -1) {
            ov1Var.D0.b();
            if (K0 == 0 && ov1Var.W6[0]) {
                if (i2 >= 0) {
                    ov1Var.F9 = false;
                    ov1Var.bd();
                }
            } else {
                u07[] u07VarArr = ov1Var.y1.e;
                if (1 < u07VarArr.length) {
                    u07Var = u07VarArr[1];
                }
                if (u07Var != null && ((qm0) u07Var.c).f) {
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
                            ov1Var.F9 = true;
                            ov1Var.bd();
                            ov1Var.z1 = true;
                        }
                    }
                } else if (ov1Var.z1 && z3) {
                    float f2 = this.a + i2;
                    this.a = f2;
                    if (f2 < (-i3)) {
                        ov1Var.F9 = false;
                        ov1Var.bd();
                        this.a = 0.0f;
                    }
                }
            }
        }
        ov1Var.O7();
        ov1Var.w9.F();
        ArrayList arrayList = ov1Var.Wa.G;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            if (!((cx3) arrayList.get(i4)).c) {
                ((cx3) arrayList.get(i4)).b -= i2;
            }
        }
        g99 g99Var = g99.B;
        if (g99Var != null) {
            g99Var.r -= i2;
            if (i2 != 0) {
                g99Var.u = true;
            }
        }
        ov1Var.t5(false);
        kj5 kj5Var = ov1Var.M1;
        if (kj5Var != null) {
            if (kj5Var.W) {
                kj5Var.f(true);
            } else if (!ov1Var.Oc) {
                ov1Var.Nc = System.currentTimeMillis();
                gl.r(new np1(ov1Var, (byte) 5));
                gl.e3(new np1(ov1Var, (byte) 5), 2000L);
            }
        }
        mt1 mt1Var = ov1Var.Q1;
        if (mt1Var != null && mt1Var.W) {
            mt1Var.f(true);
        }
        kj5 kj5Var2 = ov1Var.O1;
        if (kj5Var2 != null && kj5Var2.W) {
            kj5Var2.f(true);
        } else {
            gl.r(new np1(ov1Var, (byte) 6));
            gl.e3(new np1(ov1Var, (byte) 6), 2000L);
        }
        kj5 kj5Var3 = ov1Var.P1;
        if (kj5Var3 != null) {
            kj5Var3.f(true);
        }
        as1 as1Var = ov1Var.a0;
        if (as1Var != null) {
            as1Var.M0();
        }
        h0b h0bVar = ov1Var.pd;
        if (h0bVar != null) {
            h0bVar.invalidate();
        }
        xv1 xv1Var = ov1Var.Jc;
        if (xv1Var != null && xv1Var.b > 0) {
            int childCount = xv1Var.a.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = xv1Var.a.getChildAt(i5);
                if (childAt instanceof yc2) {
                    z2 = xv1Var.a(((yc2) childAt).getMessageObject());
                } else if (childAt instanceof rl1) {
                    z2 = xv1Var.a(((rl1) childAt).getMessageObject());
                } else {
                    z2 = false;
                }
                if (z2) {
                    return;
                }
            }
            xv1Var.b(0, 0L);
        }
    }
}
