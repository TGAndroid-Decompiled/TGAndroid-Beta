package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class lz implements Runnable {
    public final byte a;
    public final bw1 b;

    public lz(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override
    public final void run() {
        ld2 ld2Var;
        t87 messageObject;
        l79[] l79VarArr;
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
                bw1Var.uc = true;
                bw1Var.fd(true);
                return;
            case 3:
                ht1 ht1Var = bw1Var.Qb;
                if (ht1Var != null) {
                    ht1Var.requestLayout();
                    return;
                }
                return;
            case 4:
                bw1Var.E9();
                return;
            case 5:
                bw1Var.e8 = Integer.MAX_VALUE;
                bw1Var.g8 = false;
                bw1Var.h8 = 0L;
                bw1Var.i8 = null;
                bw1Var.j8 = null;
                bw1Var.k8 = null;
                bw1Var.l8 = -1;
                bw1Var.f8 = false;
                bw1Var.Gd(false);
                bw1Var.n8 = null;
                return;
            case 6:
                FrameLayout.LayoutParams e = tye.e(-1, -2, 87);
                e.bottomMargin = bw1Var.a0.getMeasuredHeight();
                bw1Var.m1.addView(bw1Var.N1, e);
                bw1Var.N1.setTranslationY(-ol.n);
                bw1Var.N1.p(0.0f, bw1Var.a0.getEmojiButton().getX() + ol.M(22.0f));
                bw1Var.N1.w();
                return;
            case 7:
                bw1Var.Wb(false, true);
                return;
            case 8:
                bw1Var.getNotificationCenter().j(bw1Var.ea);
                return;
            case 9:
                bw1Var.d9();
                return;
            case 10:
                in1 in1Var = new in1(bw1Var, (byte) 13);
                if (c7d.A()) {
                    in1Var.run();
                    return;
                }
                ppa ppaVar = new ppa(in1Var, (byte) 20);
                c7d.h.add(ppaVar);
                ol.e3(ppaVar, 150L);
                return;
            case 11:
                bw1Var.W4();
                return;
            case 12:
                bw1Var.Fa(null, bw1Var.J8);
                bw1Var.J8 = null;
                return;
            case 13:
                ol.e0(bw1Var.A0, new ym0((byte) 5));
                ku1 ku1Var = bw1Var.D0;
                if (ku1Var != null) {
                    ku1Var.J(true);
                    return;
                }
                return;
            case 14:
                ol.e0(bw1Var.A0, new ym0((byte) 4));
                ku1 ku1Var2 = bw1Var.D0;
                if (ku1Var2 != null) {
                    ku1Var2.J(false);
                    return;
                }
                return;
            case 15:
                bw1Var.cd();
                return;
            case 16:
                bw1Var.l5();
                return;
            case 17:
                bw1Var.a0.o1();
                return;
            case 18:
                bw1 bw1Var2 = this.b;
                int i = bw1Var2.jc;
                if (i != 0) {
                    bw1Var2.k(i, bw1Var2.kc, bw1Var2.lc, bw1Var2.mc ? 1 : 0, bw1Var2.nc, bw1Var2.oc);
                    bw1Var2.jc = 0;
                    return;
                }
                return;
            case 19:
                if (!bw1Var.A3 && bw1Var.A0 != null && bw1Var.getParentActivity() != null && bw1Var.fragmentView != null) {
                    atc atcVar = bw1Var.K2;
                    if (atcVar != null) {
                        if (atcVar.W) {
                            return;
                        }
                    } else {
                        pu1 pu1Var = bw1Var.m1;
                        int indexOfChild = pu1Var.indexOfChild(bw1Var.U);
                        if (indexOfChild != -1) {
                            atc atcVar2 = new atc(bw1Var.getParentActivity());
                            bw1Var.K2 = atcVar2;
                            atcVar2.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
                            bw1Var.K2.l(bw1Var.L);
                            pu1Var.addView(bw1Var.K2, indexOfChild + 1, tye.e(-1, 150, 55));
                        } else {
                            return;
                        }
                    }
                    int childCount = bw1Var.A0.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = bw1Var.A0.getChildAt(i2);
                        if ((childAt instanceof ld2) && (messageObject = (ld2Var = (ld2) childAt).getMessageObject()) != null && messageObject.O3() && messageObject.p4()) {
                            atc atcVar3 = bw1Var.K2;
                            int[] iArr = (int[]) atcVar3.Z0;
                            if (atcVar3.getParent() instanceof View) {
                                ld2Var.getLocationInWindow(iArr);
                                int i3 = iArr[0];
                                int i4 = iArr[1];
                                ((View) atcVar3.getParent()).getLocationInWindow(iArr);
                                float f = i4 - iArr[1];
                                if (f > ol.M(80.0f)) {
                                    for (l79 l79Var : (l79[]) atcVar3.Y0) {
                                        l79Var.I(0, false, false);
                                        l79Var.start();
                                    }
                                    atcVar3.x(ol.M(5.0f) + ld2Var.getChecksX() + (i3 - iArr[0]), f + ld2Var.getChecksY() + ol.M(6.0f), true);
                                    bw1Var.getMessagesController().u4(0L, "NEWCOMER_TICKS");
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
            case 20:
                bw1Var.e9();
                return;
            case 21:
                bw1Var.h9();
                return;
            case 22:
                ns1 ns1Var = bw1Var.a0;
                if (ns1Var != null && bw1Var.hc != 5) {
                    ns1Var.o1();
                    return;
                }
                return;
            case 23:
                we2 we2Var = ((we2[]) bw1Var.c0.b)[0];
                ura uraVar = we2Var.d;
                ura uraVar2 = we2Var.e;
                bw1Var.U1 = !bw1Var.U1;
                uraVar.setPivotX(0.0f);
                uraVar2.setPivotX(0.0f);
                if (bw1Var.U1) {
                    uraVar.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    uraVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                } else {
                    uraVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    uraVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                }
                ol.e3(bw1Var.V1, 6000L);
                return;
            case 24:
                b41.b0(bw1Var).I(2131623982, pf6.M0(2131753275, null), pf6.M0(2131753276, null)).j();
                return;
            case 25:
                bw1Var.m5(false);
                return;
            case 26:
                bw1Var.Q9();
                return;
            case 27:
                if (bw1Var.getUserConfig().p()) {
                    bw1Var.Fc = null;
                    bw1Var.zd(true);
                    b41.b0(bw1Var).c(pf6.M0(2131754481, null)).j();
                    bw1Var.getMessagesController().n0(true);
                    return;
                }
                bw1Var.showDialog(new dq8((e) bw1Var, 3, true));
                return;
            case 28:
                ol.C2(bw1Var.Z0);
                return;
            default:
                bw1Var.H9();
                return;
        }
    }
}
