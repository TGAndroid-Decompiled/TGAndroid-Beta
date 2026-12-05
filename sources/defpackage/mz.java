package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class mz implements Runnable {
    public final byte a;
    public final bw1 b;

    public mz(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override
    public final void run() {
        ld2 ld2Var;
        e97 messageObject;
        u89[] u89VarArr;
        byte b = this.a;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                bw1Var.Dc();
                return;
            case 1:
                bw1Var.Ba("");
                return;
            case 2:
                pl.D2(bw1Var.Z0);
                return;
            case 3:
                bw1Var.zc = true;
                bw1Var.gd(true);
                return;
            case 4:
                ht1 ht1Var = bw1Var.Vb;
                if (ht1Var != null) {
                    ht1Var.requestLayout();
                    return;
                }
                return;
            case 5:
                bw1Var.Xb(false, true);
                return;
            case 6:
                bw1Var.E9();
                return;
            case 7:
                bw1Var.e8 = Integer.MAX_VALUE;
                bw1Var.g8 = false;
                bw1Var.h8 = 0L;
                bw1Var.i8 = null;
                bw1Var.j8 = null;
                bw1Var.k8 = null;
                bw1Var.l8 = -1;
                bw1Var.f8 = false;
                bw1Var.Hd(false);
                bw1Var.n8 = null;
                return;
            case 8:
                bw1Var.Fa(null, bw1Var.J8);
                bw1Var.J8 = null;
                return;
            case 9:
                bw1Var.getNotificationCenter().j(bw1Var.ea);
                return;
            case 10:
                bw1Var.d9();
                return;
            case 11:
                hn1 hn1Var = new hn1(bw1Var, (byte) 9);
                if (t8d.A()) {
                    hn1Var.run();
                    return;
                }
                wqa wqaVar = new wqa(hn1Var, (byte) 20);
                t8d.h.add(wqaVar);
                pl.f3(wqaVar, 150L);
                return;
            case 12:
                bw1Var.W4();
                return;
            case 13:
                bw1Var.Hc(true);
                return;
            case 14:
                pl.e0(bw1Var.A0, new zm0((byte) 4));
                ku1 ku1Var = bw1Var.D0;
                if (ku1Var != null) {
                    ku1Var.J(true);
                    return;
                }
                return;
            case 15:
                pl.e0(bw1Var.A0, new zm0((byte) 5));
                ku1 ku1Var2 = bw1Var.D0;
                if (ku1Var2 != null) {
                    ku1Var2.J(false);
                    return;
                }
                return;
            case 16:
                bw1Var.dd();
                return;
            case 17:
                bw1Var.l5();
                return;
            case 18:
                bw1Var.h9();
                return;
            case 19:
                bw1Var.a0.n1();
                return;
            case 20:
                bw1 bw1Var2 = this.b;
                int i = bw1Var2.oc;
                if (i != 0) {
                    bw1Var2.k(i, bw1Var2.pc, bw1Var2.qc, bw1Var2.rc ? 1 : 0, bw1Var2.sc, bw1Var2.tc);
                    bw1Var2.oc = 0;
                    return;
                }
                return;
            case 21:
                if (!bw1Var.A3 && bw1Var.A0 != null && bw1Var.getParentActivity() != null && bw1Var.fragmentView != null) {
                    puc pucVar = bw1Var.K2;
                    if (pucVar != null) {
                        if (pucVar.W) {
                            return;
                        }
                    } else {
                        pu1 pu1Var = bw1Var.m1;
                        int indexOfChild = pu1Var.indexOfChild(bw1Var.U);
                        if (indexOfChild != -1) {
                            puc pucVar2 = new puc(bw1Var.getParentActivity());
                            bw1Var.K2 = pucVar2;
                            pucVar2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
                            bw1Var.K2.l(bw1Var.L);
                            pu1Var.addView(bw1Var.K2, indexOfChild + 1, j0f.e(-1, 150, 55));
                        } else {
                            return;
                        }
                    }
                    int childCount = bw1Var.A0.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = bw1Var.A0.getChildAt(i2);
                        if ((childAt instanceof ld2) && (messageObject = (ld2Var = (ld2) childAt).getMessageObject()) != null && messageObject.P3() && messageObject.q4()) {
                            puc pucVar3 = bw1Var.K2;
                            int[] iArr = (int[]) pucVar3.n1;
                            if (pucVar3.getParent() instanceof View) {
                                ld2Var.getLocationInWindow(iArr);
                                int i3 = iArr[0];
                                int i4 = iArr[1];
                                ((View) pucVar3.getParent()).getLocationInWindow(iArr);
                                float f = i4 - iArr[1];
                                if (f > pl.M(80.0f)) {
                                    for (u89 u89Var : (u89[]) pucVar3.m1) {
                                        u89Var.J(0, false, false);
                                        u89Var.start();
                                    }
                                    pucVar3.x(pl.M(5.0f) + ld2Var.getChecksX() + (i3 - iArr[0]), f + ld2Var.getChecksY() + pl.M(6.0f), true);
                                    bw1Var.getMessagesController().w4(0L, "NEWCOMER_TICKS");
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
                bw1Var.e9();
                return;
            case 23:
                ns1 ns1Var = bw1Var.a0;
                if (ns1Var != null && bw1Var.mc != 5) {
                    ns1Var.n1();
                    return;
                }
                return;
            case 24:
                we2 we2Var = ((we2[]) bw1Var.c0.b)[0];
                gta gtaVar = we2Var.d;
                gta gtaVar2 = we2Var.e;
                bw1Var.U1 = !bw1Var.U1;
                gtaVar.setPivotX(0.0f);
                gtaVar2.setPivotX(0.0f);
                if (bw1Var.U1) {
                    gtaVar.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    gtaVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                } else {
                    gtaVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    gtaVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                }
                pl.f3(bw1Var.V1, 6000L);
                return;
            case 25:
                c41.b0(bw1Var).I(2131623982, ag6.M0(2131753275, null), ag6.M0(2131753276, null)).j();
                return;
            case 26:
                bw1Var.m5(false);
                return;
            case 27:
                bw1Var.H9();
                return;
            case 28:
                bw1Var.Q9();
                return;
            default:
                if (bw1Var.getUserConfig().p()) {
                    bw1Var.Kc = null;
                    bw1Var.Ad(true);
                    c41.b0(bw1Var).c(ag6.M0(2131754481, null)).j();
                    bw1Var.getMessagesController().n0(true);
                    return;
                }
                bw1Var.showDialog(new mr8((e) bw1Var, 3, true));
                return;
        }
    }
}
