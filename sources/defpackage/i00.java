package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class i00 implements Runnable {
    public final byte a;
    public final wu1 b;

    public i00(wu1 wu1Var, byte b) {
        this.a = b;
        this.b = wu1Var;
    }

    @Override
    public final void run() {
        hc2 hc2Var;
        z77 messageObject;
        a79[] a79VarArr;
        byte b = this.a;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                wu1Var.Vc();
                return;
            case 1:
                wu1Var.Ma("");
                return;
            case 2:
                pm.F2(wu1Var.d1);
                return;
            case 3:
                wu1Var.Lc = true;
                wu1Var.Ad(true);
                return;
            case 4:
                ms1 ms1Var = wu1Var.fc;
                if (ms1Var != null) {
                    ms1Var.requestLayout();
                    return;
                }
                return;
            case 5:
                wu1Var.nc(false, true);
                return;
            case 6:
                wu1Var.P9();
                return;
            case 7:
                wu1Var.k8 = Integer.MAX_VALUE;
                wu1Var.m8 = false;
                wu1Var.n8 = 0L;
                wu1Var.o8 = null;
                wu1Var.p8 = null;
                wu1Var.q8 = null;
                wu1Var.r8 = -1;
                wu1Var.l8 = false;
                wu1Var.be(false);
                wu1Var.t8 = null;
                return;
            case 8:
                wu1Var.Qa(null, wu1Var.P8);
                wu1Var.P8 = null;
                return;
            case 9:
                wu1Var.getNotificationCenter().j(wu1Var.oa);
                return;
            case 10:
                wu1Var.o9();
                return;
            case 11:
                om1 om1Var = new om1(wu1Var, (byte) 9);
                if (q9g.z()) {
                    om1Var.run();
                    return;
                }
                o6a o6aVar = new o6a(om1Var, (byte) 26);
                q9g.h.add(o6aVar);
                pm.i3(o6aVar, 150L);
                return;
            case 12:
                wu1Var.d5();
                return;
            case 13:
                wu1Var.Zc(true);
                return;
            case 14:
                pm.e0(wu1Var.E0, new un0((byte) 4));
                nt1 nt1Var = wu1Var.H0;
                if (nt1Var != null) {
                    nt1Var.J(true);
                    return;
                }
                return;
            case 15:
                pm.e0(wu1Var.E0, new un0((byte) 5));
                nt1 nt1Var2 = wu1Var.H0;
                if (nt1Var2 != null) {
                    nt1Var2.J(false);
                    return;
                }
                return;
            case 16:
                wu1Var.xd();
                return;
            case 17:
                wu1Var.s5();
                return;
            case 18:
                wu1Var.e0.v1();
                return;
            case 19:
                wu1Var.s9();
                return;
            case 20:
                wu1 wu1Var2 = this.b;
                int i = wu1Var2.Ac;
                if (i != 0) {
                    wu1Var2.k(i, wu1Var2.Bc, wu1Var2.Cc, wu1Var2.Dc ? 1 : 0, wu1Var2.Ec, wu1Var2.Fc);
                    wu1Var2.Ac = 0;
                    return;
                }
                return;
            case 21:
                xr1 xr1Var = wu1Var.e0;
                if (xr1Var != null && wu1Var.wc != 5) {
                    xr1Var.v1();
                    return;
                }
                return;
            case 22:
                sd2 sd2Var = ((sd2[]) wu1Var.g0.b)[0];
                kpa kpaVar = sd2Var.d;
                kpa kpaVar2 = sd2Var.e;
                wu1Var.Y1 = !wu1Var.Y1;
                kpaVar.setPivotX(0.0f);
                kpaVar2.setPivotX(0.0f);
                if (wu1Var.Y1) {
                    kpaVar.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    kpaVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                } else {
                    kpaVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    kpaVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                }
                pm.i3(wu1Var.Z1, 6000L);
                return;
            case 23:
                if (!wu1Var.E3 && wu1Var.E0 != null && wu1Var.getParentActivity() != null && wu1Var.fragmentView != null) {
                    xvf xvfVar = wu1Var.O2;
                    if (xvfVar != null) {
                        if (xvfVar.c0) {
                            return;
                        }
                    } else {
                        st1 st1Var = wu1Var.q1;
                        int indexOfChild = st1Var.indexOfChild(wu1Var.Y);
                        if (indexOfChild != -1) {
                            xvf xvfVar2 = new xvf(wu1Var.getParentActivity());
                            wu1Var.O2 = xvfVar2;
                            xvfVar2.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
                            wu1Var.O2.l(wu1Var.P, null);
                            st1Var.addView(wu1Var.O2, indexOfChild + 1, g2i.e(-1, 150, 55));
                        } else {
                            return;
                        }
                    }
                    int childCount = wu1Var.E0.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = wu1Var.E0.getChildAt(i2);
                        if ((childAt instanceof hc2) && (messageObject = (hc2Var = (hc2) childAt).getMessageObject()) != null && messageObject.c4() && messageObject.D4()) {
                            xvf xvfVar3 = wu1Var.O2;
                            int[] iArr = (int[]) xvfVar3.q1;
                            if (xvfVar3.getParent() instanceof View) {
                                hc2Var.getLocationInWindow(iArr);
                                int i3 = iArr[0];
                                int i4 = iArr[1];
                                ((View) xvfVar3.getParent()).getLocationInWindow(iArr);
                                float f = i4 - iArr[1];
                                if (f > pm.M(80.0f)) {
                                    for (a79 a79Var : (a79[]) xvfVar3.p1) {
                                        a79Var.J(0, false, false);
                                        a79Var.start();
                                    }
                                    xvfVar3.z(pm.M(5.0f) + hc2Var.getChecksX() + (i3 - iArr[0]), f + hc2Var.getChecksY() + pm.M(6.0f), true);
                                    wu1Var.getMessagesController().A4(0L, "NEWCOMER_TICKS");
                                    return;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    return;
                }
                return;
            case 24:
                wu1Var.showDialog(new gq8((e) wu1Var, 2, false));
                return;
            case 25:
                wu1Var.p9();
                return;
            case 26:
                j41.b0(wu1Var).I(2131623982, rf6.M0(2131753245, null), rf6.M0(2131753246, null)).j();
                return;
            case 27:
                wu1Var.t5(false);
                return;
            case 28:
                wu1Var.S9();
                return;
            default:
                wu1Var.ba();
                return;
        }
    }
}
