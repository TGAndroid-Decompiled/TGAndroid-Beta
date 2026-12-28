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
        od2 od2Var;
        xa7 messageObject;
        pa9[] pa9VarArr;
        byte b = this.a;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                yv1Var.Tc();
                return;
            case 1:
                yv1Var.Ma("");
                return;
            case 2:
                nm.F2(yv1Var.d1);
                return;
            case 3:
                yv1Var.Lc = true;
                yv1Var.yd(true);
                return;
            case 4:
                it1 it1Var = yv1Var.fc;
                if (it1Var != null) {
                    it1Var.requestLayout();
                    return;
                }
                return;
            case 5:
                yv1Var.lc(false, true);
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
                yv1Var.Zd(false);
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
                gn1 gn1Var = new gn1(yv1Var, (byte) 10);
                if (fyf.z()) {
                    gn1Var.run();
                    return;
                }
                uaa uaaVar = new uaa(gn1Var, (byte) 24);
                fyf.h.add(uaaVar);
                nm.i3(uaaVar, 150L);
                return;
            case 12:
                yv1Var.d5();
                return;
            case 13:
                yv1Var.Xc(true);
                return;
            case 14:
                nm.e0(yv1Var.E0, new ao0((byte) 4));
                ku1 ku1Var = yv1Var.H0;
                if (ku1Var != null) {
                    ku1Var.J(true);
                    return;
                }
                return;
            case 15:
                nm.e0(yv1Var.E0, new ao0((byte) 5));
                ku1 ku1Var2 = yv1Var.H0;
                if (ku1Var2 != null) {
                    ku1Var2.J(false);
                    return;
                }
                return;
            case 16:
                yv1Var.vd();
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
                rs1 rs1Var = yv1Var.e0;
                if (rs1Var != null && yv1Var.wc != 5) {
                    rs1Var.u1();
                    return;
                }
                return;
            case 22:
                bf2 bf2Var = ((bf2[]) yv1Var.g0.b)[0];
                hua huaVar = bf2Var.d;
                hua huaVar2 = bf2Var.e;
                yv1Var.Y1 = !yv1Var.Y1;
                huaVar.setPivotX(0.0f);
                huaVar2.setPivotX(0.0f);
                if (yv1Var.Y1) {
                    huaVar.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    huaVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                } else {
                    huaVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    huaVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                }
                nm.i3(yv1Var.Z1, 6000L);
                return;
            case 23:
                if (!yv1Var.E3 && yv1Var.E0 != null && yv1Var.getParentActivity() != null && yv1Var.fragmentView != null) {
                    zjf zjfVar = yv1Var.O2;
                    if (zjfVar != null) {
                        if (zjfVar.c0) {
                            return;
                        }
                    } else {
                        pu1 pu1Var = yv1Var.q1;
                        int indexOfChild = pu1Var.indexOfChild(yv1Var.Y);
                        if (indexOfChild != -1) {
                            zjf zjfVar2 = new zjf(yv1Var.getParentActivity());
                            yv1Var.O2 = zjfVar2;
                            zjfVar2.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
                            yv1Var.O2.l(yv1Var.P, null);
                            pu1Var.addView(yv1Var.O2, indexOfChild + 1, nqh.e(-1, 150, 55));
                        } else {
                            return;
                        }
                    }
                    int childCount = yv1Var.E0.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = yv1Var.E0.getChildAt(i2);
                        if ((childAt instanceof od2) && (messageObject = (od2Var = (od2) childAt).getMessageObject()) != null && messageObject.b4() && messageObject.C4()) {
                            zjf zjfVar3 = yv1Var.O2;
                            int[] iArr = (int[]) zjfVar3.q1;
                            if (zjfVar3.getParent() instanceof View) {
                                od2Var.getLocationInWindow(iArr);
                                int i3 = iArr[0];
                                int i4 = iArr[1];
                                ((View) zjfVar3.getParent()).getLocationInWindow(iArr);
                                float f = i4 - iArr[1];
                                if (f > nm.M(80.0f)) {
                                    for (pa9 pa9Var : (pa9[]) zjfVar3.p1) {
                                        pa9Var.J(0, false, false);
                                        pa9Var.start();
                                    }
                                    zjfVar3.z(nm.M(5.0f) + od2Var.getChecksX() + (i3 - iArr[0]), f + od2Var.getChecksY() + nm.M(6.0f), true);
                                    yv1Var.getMessagesController().C4(0L, "NEWCOMER_TICKS");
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
                yv1Var.showDialog(new lt8((e) yv1Var, 2, false));
                return;
            case 25:
                yv1Var.p9();
                return;
            case 26:
                u41.b0(yv1Var).I(2131623982, ki6.M0(2131753245, null), ki6.M0(2131753246, null)).j();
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
