package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class er1 extends da9 {
    public boolean b;
    public final cv1 d;
    public float a = 0.0f;
    public final int c = gl.M(100.0f);

    public er1(cv1 cv1Var) {
        this.d = cv1Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        cv1 cv1Var = this.d;
        if (i == 0) {
            ec2 ec2Var = cv1Var.E2;
            if (ec2Var != null) {
                cv1Var.pc(ec2Var, -1, cv1Var.F2, cv1Var.G2);
                cv1Var.E2 = null;
            }
            cv1Var.y3 = false;
            cv1Var.z3 = false;
            cv1Var.A3 = false;
            cv1Var.B3 = false;
            cv1Var.E7(true);
            cv1Var.F7(true);
            if (kha.o() == 0) {
                int i2 = cv1.Bd;
                ep7.e().k(ep7.k1, 512);
            }
            ep7.e().k(ep7.m1, new Object[0]);
            cv1Var.A0.setOverScrollMode(0);
            cv1Var.v9.U();
            cv1Var.Fd(false);
            cv1Var.Qa = false;
            return;
        }
        jh5 jh5Var = cv1Var.N1;
        if (jh5Var != null && jh5Var.W) {
            jh5Var.f(true);
        }
        hn hnVar = cv1Var.l3;
        if (hnVar != null && hnVar.getVisibility() == 0 && cv1Var.X7()) {
            gl.u1(cv1Var.getParentActivity().getCurrentFocus());
        }
        cv1Var.xb = 0;
        cv1Var.yb = Integer.MIN_VALUE;
        if (i == 2) {
            cv1Var.R4 = true;
            cv1Var.A3 = true;
        } else if (i == 1) {
            cv1Var.E2 = null;
            cv1Var.R4 = true;
            cv1Var.y3 = true;
            cv1Var.z3 = true;
            cv1Var.B3 = true;
            cv1Var.A3 = true;
        }
        if (kha.o() == 0) {
            int i3 = cv1.Bd;
            ep7.e().k(ep7.j1, 512);
        }
        ep7.e().k(ep7.l1, new Object[0]);
        fe2 fe2Var = cv1Var.wa;
        if (fe2Var != null && fe2Var.d()) {
            cv1Var.wa.setHiddenByScroll(true);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        cv1 cv1Var = this.d;
        cv1Var.A0.invalidate();
        if (i2 < 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        int K0 = cv1Var.C0.K0();
        vy6 vy6Var = null;
        if (((i2 != 0 && cv1Var.Qa && recyclerView.getScrollState() == 2) || recyclerView.getScrollState() == 1) && cv1Var.b5 != 0) {
            if (this.b && !cv1Var.c5) {
                if (!cv1Var.A0.W1 && K0 != -1) {
                    int M0 = cv1Var.C0.M0();
                    y57 y57Var = null;
                    while (true) {
                        if (M0 >= K0) {
                            View m = cv1Var.C0.m(M0);
                            if (m instanceof ec2) {
                                y57Var = ((ec2) m).getMessageObject();
                            } else if (m instanceof fl1) {
                                y57Var = ((fl1) m).getMessageObject();
                            }
                            if (y57Var != null && cv1Var.b5 == y57Var.e1()) {
                                z4 = true;
                                break;
                            }
                            M0--;
                        } else {
                            z4 = false;
                            break;
                        }
                    }
                    if (!z4 && y57Var != null && y57Var.e1() < cv1Var.b5) {
                        cv1Var.b5 = 0;
                    }
                }
            } else {
                cv1Var.b5 = 0;
            }
        }
        if (recyclerView.getScrollState() == 1) {
            cv1Var.c5 = false;
            if (!cv1Var.R4 && i2 != 0) {
                cv1Var.R4 = true;
            }
        }
        if (i2 != 0) {
            cv1Var.m1.getClass();
            cv1Var.G7(true);
            if (cv1Var.y3 && !cv1Var.u3) {
                if (cv1Var.d8 != Integer.MAX_VALUE) {
                    cv1Var.cb();
                    cv1Var.Fd(false);
                }
                cv1Var.gc(true);
            }
        }
        if (cv1Var.R7() && i2 != 0 && cv1Var.z3 && !cv1Var.u3) {
            if (cv1Var.d8 != Integer.MAX_VALUE) {
                cv1Var.cb();
                cv1Var.Fd(false);
            }
            cv1Var.hc(true);
        }
        cv1Var.l5(true);
        if (K0 != -1) {
            cv1Var.D0.b();
            if (K0 == 0 && cv1Var.W6[0]) {
                if (i2 >= 0) {
                    cv1Var.E9 = false;
                    cv1Var.cd();
                }
            } else {
                vy6[] vy6VarArr = cv1Var.y1.e;
                if (1 < vy6VarArr.length) {
                    vy6Var = vy6VarArr[1];
                }
                if (vy6Var != null && ((fm0) vy6Var.c).f) {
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
                            cv1Var.E9 = true;
                            cv1Var.cd();
                            cv1Var.z1 = true;
                        }
                    }
                } else if (cv1Var.z1 && z3) {
                    float f2 = this.a + i2;
                    this.a = f2;
                    if (f2 < (-i3)) {
                        cv1Var.E9 = false;
                        cv1Var.cd();
                        this.a = 0.0f;
                    }
                }
            }
        }
        cv1Var.P7();
        cv1Var.v9.F();
        ArrayList arrayList = cv1Var.Va.G;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            if (!((bw3) arrayList.get(i4)).c) {
                ((bw3) arrayList.get(i4)).b -= i2;
            }
        }
        a79 a79Var = a79.B;
        if (a79Var != null) {
            a79Var.r -= i2;
            if (i2 != 0) {
                a79Var.u = true;
            }
        }
        cv1Var.t5(false);
        jh5 jh5Var = cv1Var.M1;
        if (jh5Var != null) {
            if (jh5Var.W) {
                jh5Var.f(true);
            } else if (!cv1Var.Lc) {
                cv1Var.Kc = System.currentTimeMillis();
                gl.r(new bp1(cv1Var, (byte) 5));
                gl.e3(new bp1(cv1Var, (byte) 5), 2000L);
            }
        }
        at1 at1Var = cv1Var.Q1;
        if (at1Var != null && at1Var.W) {
            at1Var.f(true);
        }
        jh5 jh5Var2 = cv1Var.O1;
        if (jh5Var2 != null && jh5Var2.W) {
            jh5Var2.f(true);
        } else {
            gl.r(new bp1(cv1Var, (byte) 6));
            gl.e3(new bp1(cv1Var, (byte) 6), 2000L);
        }
        jh5 jh5Var3 = cv1Var.P1;
        if (jh5Var3 != null) {
            jh5Var3.f(true);
        }
        pr1 pr1Var = cv1Var.a0;
        if (pr1Var != null) {
            pr1Var.M0();
        }
        zxa zxaVar = cv1Var.md;
        if (zxaVar != null) {
            zxaVar.invalidate();
        }
        lv1 lv1Var = cv1Var.Gc;
        if (lv1Var != null && lv1Var.b > 0) {
            int childCount = lv1Var.a.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = lv1Var.a.getChildAt(i5);
                if (childAt instanceof ec2) {
                    z2 = lv1Var.a(((ec2) childAt).getMessageObject());
                } else if (childAt instanceof fl1) {
                    z2 = lv1Var.a(((fl1) childAt).getMessageObject());
                } else {
                    z2 = false;
                }
                if (z2) {
                    return;
                }
            }
            lv1Var.b(0, 0L);
        }
    }
}
