package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class is1 extends ue9 {
    public boolean b;
    public final gw1 d;
    public float a = 0.0f;
    public final int c = ul.M(100.0f);

    public is1(gw1 gw1Var) {
        this.d = gw1Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        gw1 gw1Var = this.d;
        if (i == 0) {
            qd2 qd2Var = gw1Var.E2;
            if (qd2Var != null) {
                gw1Var.rc(qd2Var, -1, gw1Var.F2, gw1Var.G2);
                gw1Var.E2 = null;
            }
            gw1Var.y3 = false;
            gw1Var.z3 = false;
            gw1Var.A3 = false;
            gw1Var.B3 = false;
            gw1Var.E7(true);
            gw1Var.F7(true);
            if (fma.o() == 0) {
                int i2 = gw1.Md;
                yt7.e().k(yt7.m1, 512);
            }
            yt7.e().k(yt7.o1, new Object[0]);
            gw1Var.A0.setOverScrollMode(0);
            gw1Var.w9.U();
            gw1Var.Id(false);
            gw1Var.Ra = false;
            return;
        }
        uk5 uk5Var = gw1Var.N1;
        if (uk5Var != null && uk5Var.W) {
            uk5Var.f(true);
        }
        ao aoVar = gw1Var.l3;
        if (aoVar != null && aoVar.getVisibility() == 0 && gw1Var.X7()) {
            ul.v1(gw1Var.getParentActivity().getCurrentFocus());
        }
        gw1Var.Ya();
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
        if (fma.o() == 0) {
            int i3 = gw1.Md;
            yt7.e().k(yt7.l1, 512);
        }
        yt7.e().k(yt7.n1, new Object[0]);
        rf2 rf2Var = gw1Var.xa;
        if (rf2Var != null && rf2Var.d()) {
            gw1Var.xa.setHiddenByScroll(true);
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
        f27 f27Var = null;
        if (((i2 != 0 && gw1Var.Ra && recyclerView.getScrollState() == 2) || recyclerView.getScrollState() == 1) && gw1Var.b5 != 0) {
            if (this.b && !gw1Var.c5) {
                if (!gw1Var.A0.W1 && K0 != -1) {
                    int M0 = gw1Var.C0.M0();
                    k97 k97Var = null;
                    while (true) {
                        if (M0 >= K0) {
                            View m = gw1Var.C0.m(M0);
                            if (m instanceof qd2) {
                                k97Var = ((qd2) m).getMessageObject();
                            } else if (m instanceof km1) {
                                k97Var = ((km1) m).getMessageObject();
                            }
                            if (k97Var != null && gw1Var.b5 == k97Var.f1()) {
                                z4 = true;
                                break;
                            }
                            M0--;
                        } else {
                            z4 = false;
                            break;
                        }
                    }
                    if (!z4 && k97Var != null && k97Var.f1() < gw1Var.b5) {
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
            gw1Var.G7(true);
            if (gw1Var.y3 && !gw1Var.u3) {
                if (gw1Var.e8 != Integer.MAX_VALUE) {
                    gw1Var.db();
                    gw1Var.Id(false);
                }
                gw1Var.ic(true);
            }
        }
        if (gw1Var.R7() && i2 != 0 && gw1Var.z3 && !gw1Var.u3) {
            if (gw1Var.e8 != Integer.MAX_VALUE) {
                gw1Var.db();
                gw1Var.Id(false);
            }
            gw1Var.jc(true);
        }
        gw1Var.m5(true);
        if (K0 != -1) {
            gw1Var.D0.b();
            if (K0 == 0 && gw1Var.W6[0]) {
                if (i2 >= 0) {
                    gw1Var.F9 = false;
                    gw1Var.fd();
                }
            } else {
                f27[] f27VarArr = gw1Var.y1.e;
                if (1 < f27VarArr.length) {
                    f27Var = f27VarArr[1];
                }
                if (f27Var != null && ((in0) f27Var.c).f) {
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
                            gw1Var.fd();
                            gw1Var.z1 = true;
                        }
                    }
                } else if (gw1Var.z1 && z3) {
                    float f2 = this.a + i2;
                    this.a = f2;
                    if (f2 < (-i3)) {
                        gw1Var.F9 = false;
                        gw1Var.fd();
                        this.a = 0.0f;
                    }
                }
            }
        }
        gw1Var.P7();
        gw1Var.w9.F();
        ArrayList arrayList = gw1Var.Wa.G;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            if (!((by3) arrayList.get(i4)).c) {
                ((by3) arrayList.get(i4)).b -= i2;
            }
        }
        sb9 sb9Var = sb9.B;
        if (sb9Var != null) {
            sb9Var.r -= i2;
            if (i2 != 0) {
                sb9Var.u = true;
            }
        }
        gw1Var.u5(false);
        uk5 uk5Var = gw1Var.M1;
        if (uk5Var != null) {
            if (uk5Var.W) {
                uk5Var.f(true);
            } else if (!gw1Var.Tc) {
                gw1Var.Sc = System.currentTimeMillis();
                ul.r(new hq1(gw1Var, (byte) 6));
                ul.f3(new hq1(gw1Var, (byte) 6), 2000L);
            }
        }
        eu1 eu1Var = gw1Var.Q1;
        if (eu1Var != null && eu1Var.W) {
            eu1Var.f(true);
        }
        uk5 uk5Var2 = gw1Var.O1;
        if (uk5Var2 != null && uk5Var2.W) {
            uk5Var2.f(true);
        } else {
            ul.r(new hq1(gw1Var, (byte) 7));
            ul.f3(new hq1(gw1Var, (byte) 7), 2000L);
        }
        uk5 uk5Var3 = gw1Var.P1;
        if (uk5Var3 != null) {
            uk5Var3.f(true);
        }
        ts1 ts1Var = gw1Var.a0;
        if (ts1Var != null) {
            ts1Var.L0();
        }
        a3b a3bVar = gw1Var.ud;
        if (a3bVar != null) {
            a3bVar.invalidate();
        }
        pw1 pw1Var = gw1Var.Oc;
        if (pw1Var != null && pw1Var.b > 0) {
            int childCount = pw1Var.a.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = pw1Var.a.getChildAt(i5);
                if (childAt instanceof qd2) {
                    z2 = pw1Var.a(((qd2) childAt).getMessageObject());
                } else if (childAt instanceof km1) {
                    z2 = pw1Var.a(((km1) childAt).getMessageObject());
                } else {
                    z2 = false;
                }
                if (z2) {
                    return;
                }
            }
            pw1Var.b(0, 0L);
        }
    }
}
