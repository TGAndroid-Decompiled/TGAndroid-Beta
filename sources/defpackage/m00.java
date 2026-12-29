package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class m00 implements Runnable {
    public final byte a;
    public final yv1 b;

    public m00(yv1 yv1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
    }

    @Override
    public final void run() {
        pd2 pd2Var;
        dc7 messageObject;
        ic9[] ic9VarArr;
        byte b = this.a;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                yv1Var.Vc();
                return;
            case 1:
                yv1Var.Ma("");
                return;
            case 2:
                nm.F2(yv1Var.d1);
                return;
            case 3:
                yv1Var.Lc = true;
                yv1Var.Ad(true);
                return;
            case 4:
                kt1 kt1Var = yv1Var.fc;
                if (kt1Var != null) {
                    kt1Var.requestLayout();
                    return;
                }
                return;
            case 5:
                yv1Var.nc(false, true);
                return;
            case 6:
                yv1Var.P9();
                return;
            case 7:
                yv1Var.k8 = Integer.MAX_VALUE;
                yv1Var.m8 = false;
                yv1Var.n8 = 0L;
                yv1Var.o8 = null;
                yv1Var.p8 = null;
                yv1Var.q8 = null;
                yv1Var.r8 = -1;
                yv1Var.l8 = false;
                yv1Var.be(false);
                yv1Var.t8 = null;
                return;
            case 8:
                yv1Var.Qa(null, yv1Var.P8);
                yv1Var.P8 = null;
                return;
            case 9:
                yv1Var.getNotificationCenter().j(yv1Var.oa);
                return;
            case 10:
                yv1Var.o9();
                return;
            case 11:
                hn1 hn1Var = new hn1(yv1Var, (byte) 10);
                if (z1g.z()) {
                    hn1Var.run();
                    return;
                }
                oca ocaVar = new oca(hn1Var, (byte) 24);
                z1g.h.add(ocaVar);
                nm.i3(ocaVar, 150L);
                return;
            case 12:
                yv1Var.d5();
                return;
            case 13:
                yv1Var.Zc(true);
                return;
            case 14:
                nm.e0(yv1Var.E0, new ao0((byte) 4));
                lu1 lu1Var = yv1Var.H0;
                if (lu1Var != null) {
                    lu1Var.J(true);
                    return;
                }
                return;
            case 15:
                nm.e0(yv1Var.E0, new ao0((byte) 5));
                lu1 lu1Var2 = yv1Var.H0;
                if (lu1Var2 != null) {
                    lu1Var2.J(false);
                    return;
                }
                return;
            case 16:
                yv1Var.xd();
                return;
            case 17:
                yv1Var.s5();
                return;
            case 18:
                yv1Var.e0.u1();
                return;
            case 19:
                yv1Var.s9();
                return;
            case 20:
                yv1 yv1Var2 = this.b;
                int i = yv1Var2.Ac;
                if (i != 0) {
                    yv1Var2.l(i, yv1Var2.Bc, yv1Var2.Cc, yv1Var2.Dc ? 1 : 0, yv1Var2.Ec, yv1Var2.Fc);
                    yv1Var2.Ac = 0;
                    return;
                }
                return;
            case 21:
                ts1 ts1Var = yv1Var.e0;
                if (ts1Var != null && yv1Var.wc != 5) {
                    ts1Var.u1();
                    return;
                }
                return;
            case 22:
                cf2 cf2Var = ((cf2[]) yv1Var.g0.b)[0];
                bwa bwaVar = cf2Var.d;
                bwa bwaVar2 = cf2Var.e;
                yv1Var.Y1 = !yv1Var.Y1;
                bwaVar.setPivotX(0.0f);
                bwaVar2.setPivotX(0.0f);
                if (yv1Var.Y1) {
                    bwaVar.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    bwaVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                } else {
                    bwaVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    bwaVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                }
                nm.i3(yv1Var.Z1, 6000L);
                return;
            case 23:
                if (!yv1Var.E3 && yv1Var.E0 != null && yv1Var.getParentActivity() != null && yv1Var.fragmentView != null) {
                    unf unfVar = yv1Var.O2;
                    if (unfVar != null) {
                        if (unfVar.c0) {
                            return;
                        }
                    } else {
                        qu1 qu1Var = yv1Var.q1;
                        int indexOfChild = qu1Var.indexOfChild(yv1Var.Y);
                        if (indexOfChild != -1) {
                            unf unfVar2 = new unf(yv1Var.getParentActivity());
                            yv1Var.O2 = unfVar2;
                            unfVar2.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
                            yv1Var.O2.l(yv1Var.P, null);
                            qu1Var.addView(yv1Var.O2, indexOfChild + 1, euh.e(-1, 150, 55));
                        } else {
                            return;
                        }
                    }
                    int childCount = yv1Var.E0.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = yv1Var.E0.getChildAt(i2);
                        if ((childAt instanceof pd2) && (messageObject = (pd2Var = (pd2) childAt).getMessageObject()) != null && messageObject.c4() && messageObject.D4()) {
                            unf unfVar3 = yv1Var.O2;
                            int[] iArr = (int[]) unfVar3.q1;
                            if (unfVar3.getParent() instanceof View) {
                                pd2Var.getLocationInWindow(iArr);
                                int i3 = iArr[0];
                                int i4 = iArr[1];
                                ((View) unfVar3.getParent()).getLocationInWindow(iArr);
                                float f = i4 - iArr[1];
                                if (f > nm.M(80.0f)) {
                                    for (ic9 ic9Var : (ic9[]) unfVar3.p1) {
                                        ic9Var.J(0, false, false);
                                        ic9Var.start();
                                    }
                                    unfVar3.z(nm.M(5.0f) + pd2Var.getChecksX() + (i3 - iArr[0]), f + pd2Var.getChecksY() + nm.M(6.0f), true);
                                    yv1Var.getMessagesController().A4(0L, "NEWCOMER_TICKS");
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
                yv1Var.showDialog(new dv8((e) yv1Var, 2, false));
                return;
            case 25:
                yv1Var.p9();
                return;
            case 26:
                v41.b0(yv1Var).I(2131623982, fj6.M0(2131753245, null), fj6.M0(2131753246, null)).j();
                return;
            case 27:
                yv1Var.t5(false);
                return;
            case 28:
                yv1Var.S9();
                return;
            default:
                yv1Var.ba();
                return;
        }
    }
}
