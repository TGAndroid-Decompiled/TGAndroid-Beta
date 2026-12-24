package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class d10 implements Runnable {
    public final byte a;
    public final yx1 b;

    public d10(yx1 yx1Var, byte b) {
        this.a = b;
        this.b = yx1Var;
    }

    @Override
    public final void run() {
        eg2 eg2Var;
        fi7 messageObject;
        vj9[] vj9VarArr;
        byte b = this.a;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                yx1Var.Pc();
                return;
            case 1:
                yx1Var.Ia("");
                return;
            case 2:
                cn.F2(yx1Var.d1);
                return;
            case 3:
                yx1Var.Kc = true;
                yx1Var.td(true);
                return;
            case 4:
                dv1 dv1Var = yx1Var.ec;
                if (dv1Var != null) {
                    dv1Var.requestLayout();
                    return;
                }
                return;
            case 5:
                yx1Var.hc(false, true);
                return;
            case 6:
                yx1Var.L9();
                return;
            case 7:
                yx1Var.j8 = Integer.MAX_VALUE;
                yx1Var.l8 = false;
                yx1Var.m8 = 0L;
                yx1Var.n8 = null;
                yx1Var.o8 = null;
                yx1Var.p8 = null;
                yx1Var.q8 = -1;
                yx1Var.k8 = false;
                yx1Var.Ud(false);
                yx1Var.s8 = null;
                return;
            case 8:
                yx1Var.Ma(null, yx1Var.O8);
                yx1Var.O8 = null;
                return;
            case 9:
                yx1Var.getNotificationCenter().j(yx1Var.na);
                return;
            case 10:
                yx1Var.k9();
                return;
            case 11:
                xo1 xo1Var = new xo1(yx1Var, (byte) 10);
                if (ood.z()) {
                    xo1Var.run();
                    return;
                }
                l3b l3bVar = new l3b(xo1Var, (byte) 20);
                ood.h.add(l3bVar);
                cn.h3(l3bVar, 150L);
                return;
            case 12:
                yx1Var.c5();
                return;
            case 13:
                yx1Var.Tc(true);
                return;
            case 14:
                cn.e0(yx1Var.E0, new ap0((byte) 4));
                gw1 gw1Var = yx1Var.H0;
                if (gw1Var != null) {
                    gw1Var.J(true);
                    return;
                }
                return;
            case 15:
                cn.e0(yx1Var.E0, new ap0((byte) 5));
                gw1 gw1Var2 = yx1Var.H0;
                if (gw1Var2 != null) {
                    gw1Var2.J(false);
                    return;
                }
                return;
            case 16:
                yx1Var.qd();
                return;
            case 17:
                yx1Var.r5();
                return;
            case 18:
                yx1Var.e0.u1();
                return;
            case 19:
                yx1Var.o9();
                return;
            case 20:
                yx1 yx1Var2 = this.b;
                int i = yx1Var2.zc;
                if (i != 0) {
                    yx1Var2.l(i, yx1Var2.Ac, yx1Var2.Bc, yx1Var2.Cc ? 1 : 0, yx1Var2.Dc, yx1Var2.Ec);
                    yx1Var2.zc = 0;
                    return;
                }
                return;
            case 21:
                if (!yx1Var.E3 && yx1Var.E0 != null && yx1Var.getParentActivity() != null && yx1Var.fragmentView != null) {
                    had hadVar = yx1Var.O2;
                    if (hadVar != null) {
                        if (hadVar.c0) {
                            return;
                        }
                    } else {
                        lw1 lw1Var = yx1Var.q1;
                        int indexOfChild = lw1Var.indexOfChild(yx1Var.Y);
                        if (indexOfChild != -1) {
                            had hadVar2 = new had(yx1Var.getParentActivity());
                            yx1Var.O2 = hadVar2;
                            hadVar2.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
                            yx1Var.O2.l(yx1Var.P, null);
                            lw1Var.addView(yx1Var.O2, indexOfChild + 1, mgf.e(-1, 150, 55));
                        } else {
                            return;
                        }
                    }
                    int childCount = yx1Var.E0.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = yx1Var.E0.getChildAt(i2);
                        if ((childAt instanceof eg2) && (messageObject = (eg2Var = (eg2) childAt).getMessageObject()) != null && messageObject.a4() && messageObject.B4()) {
                            had hadVar3 = yx1Var.O2;
                            int[] iArr = (int[]) hadVar3.q1;
                            if (hadVar3.getParent() instanceof View) {
                                eg2Var.getLocationInWindow(iArr);
                                int i3 = iArr[0];
                                int i4 = iArr[1];
                                ((View) hadVar3.getParent()).getLocationInWindow(iArr);
                                float f = i4 - iArr[1];
                                if (f > cn.M(80.0f)) {
                                    for (vj9 vj9Var : (vj9[]) hadVar3.p1) {
                                        vj9Var.J(0, false, false);
                                        vj9Var.start();
                                    }
                                    hadVar3.z(cn.M(5.0f) + eg2Var.getChecksX() + (i3 - iArr[0]), f + eg2Var.getChecksY() + cn.M(6.0f), true);
                                    yx1Var.getMessagesController().A4(0L, "NEWCOMER_TICKS");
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
            case 22:
                yx1Var.showDialog(new z19((e) yx1Var, 2, false));
                return;
            case 23:
                yx1Var.l9();
                return;
            case 24:
                lu1 lu1Var = yx1Var.e0;
                if (lu1Var != null && yx1Var.vc != 5) {
                    lu1Var.u1();
                    return;
                }
                return;
            case 25:
                th2 th2Var = ((th2[]) yx1Var.g0.b)[0];
                p5b p5bVar = th2Var.d;
                p5b p5bVar2 = th2Var.e;
                yx1Var.Y1 = !yx1Var.Y1;
                p5bVar.setPivotX(0.0f);
                p5bVar2.setPivotX(0.0f);
                if (yx1Var.Y1) {
                    p5bVar.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    p5bVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                } else {
                    p5bVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    p5bVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                }
                cn.h3(yx1Var.Z1, 6000L);
                return;
            case 26:
                d61.b0(yx1Var).I(2131623982, xo6.M0(2131753245, null), xo6.M0(2131753246, null)).j();
                return;
            case 27:
                yx1Var.s5(false);
                return;
            case 28:
                yx1Var.O9();
                return;
            default:
                yx1Var.X9();
                return;
        }
    }
}
