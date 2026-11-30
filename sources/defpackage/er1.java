package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class er1 extends kb9 {
    public boolean b;
    public final cv1 d;
    public float a = 0.0f;
    public final int c = hl.M(100.0f);

    public er1(cv1 cv1Var) {
        this.d = cv1Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        cv1 cv1Var = this.d;
        if (i == 0) {
            fc2 fc2Var = cv1Var.E2;
            if (fc2Var != null) {
                cv1Var.pc(fc2Var, -1, cv1Var.F2, cv1Var.G2);
                cv1Var.E2 = null;
            }
            cv1Var.y3 = false;
            cv1Var.z3 = false;
            cv1Var.A3 = false;
            cv1Var.B3 = false;
            cv1Var.D7(true);
            cv1Var.E7(true);
            if (qia.o() == 0) {
                int i2 = cv1.Ed;
                lq7.e().k(lq7.k1, 512);
            }
            lq7.e().k(lq7.m1, new Object[0]);
            cv1Var.A0.setOverScrollMode(0);
            cv1Var.w9.U();
            cv1Var.Fd(false);
            cv1Var.Ra = false;
            return;
        }
        ni5 ni5Var = cv1Var.N1;
        if (ni5Var != null && ni5Var.W) {
            ni5Var.f(true);
        }
        in inVar = cv1Var.l3;
        if (inVar != null && inVar.getVisibility() == 0 && cv1Var.W7()) {
            hl.u1(cv1Var.getParentActivity().getCurrentFocus());
        }
        cv1Var.Xa();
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
        if (qia.o() == 0) {
            int i3 = cv1.Ed;
            lq7.e().k(lq7.j1, 512);
        }
        lq7.e().k(lq7.l1, new Object[0]);
        ge2 ge2Var = cv1Var.xa;
        if (ge2Var != null && ge2Var.d()) {
            cv1Var.xa.setHiddenByScroll(true);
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
        wz6 wz6Var = null;
        if (((i2 != 0 && cv1Var.Ra && recyclerView.getScrollState() == 2) || recyclerView.getScrollState() == 1) && cv1Var.b5 != 0) {
            if (this.b && !cv1Var.c5) {
                if (!cv1Var.A0.W1 && K0 != -1) {
                    int M0 = cv1Var.C0.M0();
                    a77 a77Var = null;
                    while (true) {
                        if (M0 >= K0) {
                            View m = cv1Var.C0.m(M0);
                            if (m instanceof fc2) {
                                a77Var = ((fc2) m).getMessageObject();
                            } else if (m instanceof fl1) {
                                a77Var = ((fl1) m).getMessageObject();
                            }
                            if (a77Var != null && cv1Var.b5 == a77Var.e1()) {
                                z4 = true;
                                break;
                            }
                            M0--;
                        } else {
                            z4 = false;
                            break;
                        }
                    }
                    if (!z4 && a77Var != null && a77Var.e1() < cv1Var.b5) {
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
            cv1Var.F7(true);
            if (cv1Var.y3 && !cv1Var.u3) {
                if (cv1Var.e8 != Integer.MAX_VALUE) {
                    cv1Var.cb();
                    cv1Var.Fd(false);
                }
                cv1Var.gc(true);
            }
        }
        if (cv1Var.Q7() && i2 != 0 && cv1Var.z3 && !cv1Var.u3) {
            if (cv1Var.e8 != Integer.MAX_VALUE) {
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
                    cv1Var.F9 = false;
                    cv1Var.cd();
                }
            } else {
                wz6[] wz6VarArr = cv1Var.y1.e;
                if (1 < wz6VarArr.length) {
                    wz6Var = wz6VarArr[1];
                }
                if (wz6Var != null && ((fm0) wz6Var.c).f) {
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
                            cv1Var.F9 = true;
                            cv1Var.cd();
                            cv1Var.z1 = true;
                        }
                    }
                } else if (cv1Var.z1 && z3) {
                    float f2 = this.a + i2;
                    this.a = f2;
                    if (f2 < (-i3)) {
                        cv1Var.F9 = false;
                        cv1Var.cd();
                        this.a = 0.0f;
                    }
                }
            }
        }
        cv1Var.O7();
        cv1Var.w9.F();
        ArrayList arrayList = cv1Var.Wa.G;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            if (!((ew3) arrayList.get(i4)).c) {
                ((ew3) arrayList.get(i4)).b -= i2;
            }
        }
        g89 g89Var = g89.B;
        if (g89Var != null) {
            g89Var.r -= i2;
            if (i2 != 0) {
                g89Var.u = true;
            }
        }
        cv1Var.t5(false);
        ni5 ni5Var = cv1Var.M1;
        if (ni5Var != null) {
            if (ni5Var.W) {
                ni5Var.f(true);
            } else if (!cv1Var.Oc) {
                cv1Var.Nc = System.currentTimeMillis();
                hl.r(new bp1(cv1Var, (byte) 5));
                hl.e3(new bp1(cv1Var, (byte) 5), 2000L);
            }
        }
        at1 at1Var = cv1Var.Q1;
        if (at1Var != null && at1Var.W) {
            at1Var.f(true);
        }
        ni5 ni5Var2 = cv1Var.O1;
        if (ni5Var2 != null && ni5Var2.W) {
            ni5Var2.f(true);
        } else {
            hl.r(new bp1(cv1Var, (byte) 6));
            hl.e3(new bp1(cv1Var, (byte) 6), 2000L);
        }
        ni5 ni5Var3 = cv1Var.P1;
        if (ni5Var3 != null) {
            ni5Var3.f(true);
        }
        pr1 pr1Var = cv1Var.a0;
        if (pr1Var != null) {
            pr1Var.M0();
        }
        gza gzaVar = cv1Var.pd;
        if (gzaVar != null) {
            gzaVar.invalidate();
        }
        lv1 lv1Var = cv1Var.Jc;
        if (lv1Var != null && lv1Var.b > 0) {
            int childCount = lv1Var.a.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = lv1Var.a.getChildAt(i5);
                if (childAt instanceof fc2) {
                    z2 = lv1Var.a(((fc2) childAt).getMessageObject());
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
