package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class ds1 extends si9 {
    public boolean b;
    public final zv1 d;
    public float a = 0.0f;
    public final int c = bm.M(100.0f);

    public ds1(zv1 zv1Var) {
        this.d = zv1Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        zv1 zv1Var = this.d;
        if (i == 0) {
            yd2 yd2Var = zv1Var.F2;
            if (yd2Var != null) {
                zv1Var.sc(yd2Var, -1, zv1Var.G2, zv1Var.H2);
                zv1Var.F2 = null;
            }
            zv1Var.z3 = false;
            zv1Var.A3 = false;
            zv1Var.B3 = false;
            zv1Var.C3 = false;
            zv1Var.C7(true);
            zv1Var.D7(true);
            if (hqa.o() == 0) {
                int i2 = zv1.Sd;
                xw7.e().k(xw7.m1, 512);
            }
            xw7.e().k(xw7.o1, new Object[0]);
            zv1Var.B0.setOverScrollMode(0);
            zv1Var.y9.U();
            zv1Var.Ld(false);
            zv1Var.Wa = false;
            return;
        }
        in5 in5Var = zv1Var.O1;
        if (in5Var != null && in5Var.W) {
            in5Var.f(true);
        }
        jo joVar = zv1Var.m3;
        if (joVar != null && joVar.getVisibility() == 0 && zv1Var.V7()) {
            bm.x1(zv1Var.getParentActivity().getCurrentFocus());
        }
        zv1Var.Xa();
        if (i == 2) {
            zv1Var.S4 = true;
            zv1Var.B3 = true;
        } else if (i == 1) {
            zv1Var.F2 = null;
            zv1Var.S4 = true;
            zv1Var.z3 = true;
            zv1Var.A3 = true;
            zv1Var.C3 = true;
            zv1Var.B3 = true;
        }
        if (hqa.o() == 0) {
            int i3 = zv1.Sd;
            xw7.e().k(xw7.l1, 512);
        }
        xw7.e().k(xw7.n1, new Object[0]);
        dg2 dg2Var = zv1Var.Ca;
        if (dg2Var != null && dg2Var.d()) {
            zv1Var.Ca.setHiddenByScroll(true);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        zv1 zv1Var = this.d;
        zv1Var.B0.invalidate();
        if (i2 < 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        int K0 = zv1Var.D0.K0();
        b57 b57Var = null;
        if (((i2 != 0 && zv1Var.Wa && recyclerView.getScrollState() == 2) || recyclerView.getScrollState() == 1) && zv1Var.c5 != 0) {
            if (this.b && !zv1Var.d5) {
                if (!zv1Var.B0.W1 && K0 != -1) {
                    int M0 = zv1Var.D0.M0();
                    fc7 fc7Var = null;
                    while (true) {
                        if (M0 >= K0) {
                            View m = zv1Var.D0.m(M0);
                            if (hae.c(m)) {
                                fc7Var = hae.a(m);
                            }
                            if (fc7Var != null && zv1Var.c5 == fc7Var.i1()) {
                                z4 = true;
                                break;
                            }
                            M0--;
                        } else {
                            z4 = false;
                            break;
                        }
                    }
                    if (!z4 && fc7Var != null && fc7Var.i1() < zv1Var.c5) {
                        zv1Var.c5 = 0;
                    }
                }
            } else {
                zv1Var.c5 = 0;
            }
        }
        if (recyclerView.getScrollState() == 1) {
            zv1Var.d5 = false;
            if (!zv1Var.S4 && i2 != 0) {
                zv1Var.S4 = true;
            }
        }
        if (i2 != 0) {
            zv1Var.E7(true);
            if (zv1Var.z3 && !zv1Var.v3) {
                if (zv1Var.g8 != Integer.MAX_VALUE) {
                    zv1Var.cb();
                    zv1Var.Ld(false);
                }
                zv1Var.jc(true);
            }
        }
        if (zv1Var.P7() && i2 != 0 && zv1Var.A3 && !zv1Var.v3) {
            if (zv1Var.g8 != Integer.MAX_VALUE) {
                zv1Var.cb();
                zv1Var.Ld(false);
            }
            zv1Var.kc(true);
        }
        zv1Var.l5(true);
        if (K0 != -1) {
            zv1Var.E0.b();
            if (K0 == 0 && zv1Var.X6[0]) {
                if (i2 >= 0) {
                    zv1Var.H9 = false;
                    zv1Var.id();
                }
            } else {
                b57[] b57VarArr = zv1Var.z1.e;
                if (1 < b57VarArr.length) {
                    b57Var = b57VarArr[1];
                }
                if (b57Var != null && ((mn0) b57Var.c).f) {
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
                            zv1Var.H9 = true;
                            zv1Var.id();
                            zv1Var.A1 = true;
                        }
                    }
                } else if (zv1Var.A1 && z3) {
                    float f2 = this.a + i2;
                    this.a = f2;
                    if (f2 < (-i3)) {
                        zv1Var.H9 = false;
                        zv1Var.id();
                        this.a = 0.0f;
                    }
                }
            }
        }
        zv1Var.N7();
        zv1Var.y9.F();
        ArrayList arrayList = zv1Var.bb.G;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            if (!((vy3) arrayList.get(i4)).c) {
                ((vy3) arrayList.get(i4)).b -= i2;
            }
        }
        rf9 rf9Var = rf9.B;
        if (rf9Var != null) {
            rf9Var.r -= i2;
            if (i2 != 0) {
                rf9Var.u = true;
            }
        }
        zv1Var.t5(false);
        in5 in5Var = zv1Var.N1;
        if (in5Var != null) {
            if (in5Var.W) {
                in5Var.f(true);
            } else if (!zv1Var.Zc) {
                zv1Var.Yc = System.currentTimeMillis();
                bm.r(new eq1(zv1Var, (byte) 7));
                bm.h3(new eq1(zv1Var, (byte) 7), 2000L);
            }
        }
        yt1 yt1Var = zv1Var.R1;
        if (yt1Var != null && yt1Var.W) {
            yt1Var.f(true);
        }
        in5 in5Var2 = zv1Var.P1;
        if (in5Var2 != null && in5Var2.W) {
            in5Var2.f(true);
        } else {
            bm.r(new eq1(zv1Var, (byte) 8));
            bm.h3(new eq1(zv1Var, (byte) 8), 2000L);
        }
        in5 in5Var3 = zv1Var.Q1;
        if (in5Var3 != null) {
            in5Var3.f(true);
        }
        ps1 ps1Var = zv1Var.b0;
        if (ps1Var != null) {
            ps1Var.M0();
        }
        d7b d7bVar = zv1Var.Ad;
        if (d7bVar != null) {
            d7bVar.invalidate();
        }
        jw1 jw1Var = zv1Var.Uc;
        if (jw1Var != null && jw1Var.b > 0) {
            int childCount = jw1Var.a.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = jw1Var.a.getChildAt(i5);
                if (childAt instanceof yd2) {
                    z2 = jw1Var.a(((yd2) childAt).getMessageObject());
                } else if (childAt instanceof im1) {
                    z2 = jw1Var.a(((im1) childAt).getMessageObject());
                } else {
                    z2 = false;
                }
                if (z2) {
                    return;
                }
            }
            jw1Var.b(0, 0L);
        }
    }
}
