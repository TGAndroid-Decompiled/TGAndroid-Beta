package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class cs1 extends na9 {
    public boolean b;
    public final zv1 d;
    public float a = 0.0f;
    public final int c = hm.L(100.0f);

    public cs1(zv1 zv1Var) {
        this.d = zv1Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        zv1 zv1Var = this.d;
        if (i == 0) {
            bd2 bd2Var = zv1Var.E2;
            if (bd2Var != null) {
                zv1Var.rc(bd2Var, -1, zv1Var.F2, zv1Var.G2);
                zv1Var.E2 = null;
            }
            zv1Var.y3 = false;
            zv1Var.z3 = false;
            zv1Var.A3 = false;
            zv1Var.B3 = false;
            zv1Var.F7(true);
            zv1Var.G7(true);
            if (rha.o() == 0) {
                int i2 = zv1.Dd;
                op7.e().k(op7.k1, 512);
            }
            op7.e().k(op7.m1, new Object[0]);
            zv1Var.A0.setOverScrollMode(0);
            zv1Var.v9.U();
            zv1Var.Hd(false);
            zv1Var.Qa = false;
            return;
        }
        ei5 ei5Var = zv1Var.N1;
        if (ei5Var != null && ei5Var.W) {
            ei5Var.f(true);
        }
        jo joVar = zv1Var.l3;
        if (joVar != null && joVar.getVisibility() == 0 && zv1Var.Y7()) {
            hm.t1(zv1Var.getParentActivity().getCurrentFocus());
        }
        zv1Var.xb = 0;
        zv1Var.yb = Integer.MIN_VALUE;
        if (i == 2) {
            zv1Var.R4 = true;
            zv1Var.A3 = true;
        } else if (i == 1) {
            zv1Var.E2 = null;
            zv1Var.R4 = true;
            zv1Var.y3 = true;
            zv1Var.z3 = true;
            zv1Var.B3 = true;
            zv1Var.A3 = true;
        }
        if (rha.o() == 0) {
            int i3 = zv1.Dd;
            op7.e().k(op7.j1, 512);
        }
        op7.e().k(op7.l1, new Object[0]);
        cf2 cf2Var = zv1Var.wa;
        if (cf2Var != null && cf2Var.d()) {
            zv1Var.wa.setHiddenByScroll(true);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        zv1 zv1Var = this.d;
        zv1Var.A0.invalidate();
        if (i2 < 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        int K0 = zv1Var.C0.K0();
        oz6 oz6Var = null;
        if (((i2 != 0 && zv1Var.Qa && recyclerView.getScrollState() == 2) || recyclerView.getScrollState() == 1) && zv1Var.b5 != 0) {
            if (this.b && !zv1Var.c5) {
                if (!zv1Var.A0.W1 && K0 != -1) {
                    int M0 = zv1Var.C0.M0();
                    s67 s67Var = null;
                    while (true) {
                        if (M0 >= K0) {
                            View m = zv1Var.C0.m(M0);
                            if (m instanceof bd2) {
                                s67Var = ((bd2) m).getMessageObject();
                            } else if (m instanceof dm1) {
                                s67Var = ((dm1) m).getMessageObject();
                            }
                            if (s67Var != null && zv1Var.b5 == s67Var.e1()) {
                                z4 = true;
                                break;
                            }
                            M0--;
                        } else {
                            z4 = false;
                            break;
                        }
                    }
                    if (!z4 && s67Var != null && s67Var.e1() < zv1Var.b5) {
                        zv1Var.b5 = 0;
                    }
                }
            } else {
                zv1Var.b5 = 0;
            }
        }
        if (recyclerView.getScrollState() == 1) {
            zv1Var.c5 = false;
            if (!zv1Var.R4 && i2 != 0) {
                zv1Var.R4 = true;
            }
        }
        if (i2 != 0) {
            zv1Var.m1.getClass();
            zv1Var.H7(true);
            if (zv1Var.y3 && !zv1Var.u3) {
                if (zv1Var.d8 != Integer.MAX_VALUE) {
                    zv1Var.db();
                    zv1Var.Hd(false);
                }
                zv1Var.ic(true);
            }
        }
        if (zv1Var.S7() && i2 != 0 && zv1Var.z3 && !zv1Var.u3) {
            if (zv1Var.d8 != Integer.MAX_VALUE) {
                zv1Var.db();
                zv1Var.Hd(false);
            }
            zv1Var.jc(true);
        }
        zv1Var.m5(true);
        if (K0 != -1) {
            zv1Var.D0.b();
            if (K0 == 0 && zv1Var.W6[0]) {
                if (i2 >= 0) {
                    zv1Var.E9 = false;
                    zv1Var.ed();
                }
            } else {
                oz6[] oz6VarArr = zv1Var.y1.e;
                if (1 < oz6VarArr.length) {
                    oz6Var = oz6VarArr[1];
                }
                if (oz6Var != null && ((fn0) oz6Var.c).f) {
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
                            zv1Var.E9 = true;
                            zv1Var.ed();
                            zv1Var.z1 = true;
                        }
                    }
                } else if (zv1Var.z1 && z3) {
                    float f2 = this.a + i2;
                    this.a = f2;
                    if (f2 < (-i3)) {
                        zv1Var.E9 = false;
                        zv1Var.ed();
                        this.a = 0.0f;
                    }
                }
            }
        }
        zv1Var.Q7();
        zv1Var.v9.F();
        ArrayList arrayList = zv1Var.Va.G;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            if (!((xw3) arrayList.get(i4)).c) {
                ((xw3) arrayList.get(i4)).b -= i2;
            }
        }
        h79 h79Var = h79.B;
        if (h79Var != null) {
            h79Var.r -= i2;
            if (i2 != 0) {
                h79Var.u = true;
            }
        }
        zv1Var.u5(false);
        ei5 ei5Var = zv1Var.M1;
        if (ei5Var != null) {
            if (ei5Var.W) {
                ei5Var.f(true);
            } else if (!zv1Var.Nc) {
                zv1Var.Mc = System.currentTimeMillis();
                hm.r(new zp1(zv1Var, (byte) 5));
                hm.d3(new zp1(zv1Var, (byte) 5), 2000L);
            }
        }
        yt1 yt1Var = zv1Var.Q1;
        if (yt1Var != null && yt1Var.W) {
            yt1Var.f(true);
        }
        ei5 ei5Var2 = zv1Var.O1;
        if (ei5Var2 != null && ei5Var2.W) {
            ei5Var2.f(true);
        } else {
            hm.r(new zp1(zv1Var, (byte) 6));
            hm.d3(new zp1(zv1Var, (byte) 6), 2000L);
        }
        ei5 ei5Var3 = zv1Var.P1;
        if (ei5Var3 != null) {
            ei5Var3.f(true);
        }
        ns1 ns1Var = zv1Var.a0;
        if (ns1Var != null) {
            ns1Var.M0();
        }
        gya gyaVar = zv1Var.od;
        if (gyaVar != null) {
            gyaVar.invalidate();
        }
        iw1 iw1Var = zv1Var.Ic;
        if (iw1Var != null && iw1Var.b > 0) {
            int childCount = iw1Var.a.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = iw1Var.a.getChildAt(i5);
                if (childAt instanceof bd2) {
                    z2 = iw1Var.a(((bd2) childAt).getMessageObject());
                } else if (childAt instanceof dm1) {
                    z2 = iw1Var.a(((dm1) childAt).getMessageObject());
                } else {
                    z2 = false;
                }
                if (z2) {
                    return;
                }
            }
            iw1Var.b(0, 0L);
        }
    }
}
