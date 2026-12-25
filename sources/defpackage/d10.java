package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class d10 implements Runnable {
    public final byte a;
    public final wx1 b;

    public d10(wx1 wx1Var, byte b) {
        this.a = b;
        this.b = wx1Var;
    }

    @Override
    public final void run() {
        dg2 dg2Var;
        qh7 messageObject;
        vi9[] vi9VarArr;
        byte b = this.a;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                wx1Var.Qc();
                return;
            case 1:
                wx1Var.Ja("");
                return;
            case 2:
                cn.F2(wx1Var.d1);
                return;
            case 3:
                wx1Var.Kc = true;
                wx1Var.ud(true);
                return;
            case 4:
                bv1 bv1Var = wx1Var.ec;
                if (bv1Var != null) {
                    bv1Var.requestLayout();
                    return;
                }
                return;
            case 5:
                wx1Var.ic(false, true);
                return;
            case 6:
                wx1Var.M9();
                return;
            case 7:
                wx1Var.j8 = Integer.MAX_VALUE;
                wx1Var.l8 = false;
                wx1Var.m8 = 0L;
                wx1Var.n8 = null;
                wx1Var.o8 = null;
                wx1Var.p8 = null;
                wx1Var.q8 = -1;
                wx1Var.k8 = false;
                wx1Var.Vd(false);
                wx1Var.s8 = null;
                return;
            case 8:
                wx1Var.Na(null, wx1Var.O8);
                wx1Var.O8 = null;
                return;
            case 9:
                wx1Var.getNotificationCenter().j(wx1Var.na);
                return;
            case 10:
                wx1Var.l9();
                return;
            case 11:
                vo1 vo1Var = new vo1(wx1Var, (byte) 10);
                if (gnd.z()) {
                    vo1Var.run();
                    return;
                }
                l2b l2bVar = new l2b(vo1Var, (byte) 20);
                gnd.h.add(l2bVar);
                cn.h3(l2bVar, 150L);
                return;
            case 12:
                wx1Var.c5();
                return;
            case 13:
                wx1Var.Uc(true);
                return;
            case 14:
                cn.e0(wx1Var.E0, new zo0((byte) 4));
                ew1 ew1Var = wx1Var.H0;
                if (ew1Var != null) {
                    ew1Var.J(true);
                    return;
                }
                return;
            case 15:
                cn.e0(wx1Var.E0, new zo0((byte) 5));
                ew1 ew1Var2 = wx1Var.H0;
                if (ew1Var2 != null) {
                    ew1Var2.J(false);
                    return;
                }
                return;
            case 16:
                wx1Var.rd();
                return;
            case 17:
                wx1Var.r5();
                return;
            case 18:
                wx1Var.e0.u1();
                return;
            case 19:
                wx1Var.p9();
                return;
            case 20:
                wx1 wx1Var2 = this.b;
                int i = wx1Var2.zc;
                if (i != 0) {
                    wx1Var2.l(i, wx1Var2.Ac, wx1Var2.Bc, wx1Var2.Cc ? 1 : 0, wx1Var2.Dc, wx1Var2.Ec);
                    wx1Var2.zc = 0;
                    return;
                }
                return;
            case 21:
                if (!wx1Var.E3 && wx1Var.E0 != null && wx1Var.getParentActivity() != null && wx1Var.fragmentView != null) {
                    v8d v8dVar = wx1Var.O2;
                    if (v8dVar != null) {
                        if (v8dVar.c0) {
                            return;
                        }
                    } else {
                        jw1 jw1Var = wx1Var.q1;
                        int indexOfChild = jw1Var.indexOfChild(wx1Var.Y);
                        if (indexOfChild != -1) {
                            v8d v8dVar2 = new v8d(wx1Var.getParentActivity());
                            wx1Var.O2 = v8dVar2;
                            v8dVar2.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
                            wx1Var.O2.l(wx1Var.P, null);
                            jw1Var.addView(wx1Var.O2, indexOfChild + 1, eff.e(-1, 150, 55));
                        } else {
                            return;
                        }
                    }
                    int childCount = wx1Var.E0.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = wx1Var.E0.getChildAt(i2);
                        if ((childAt instanceof dg2) && (messageObject = (dg2Var = (dg2) childAt).getMessageObject()) != null && messageObject.a4() && messageObject.B4()) {
                            v8d v8dVar3 = wx1Var.O2;
                            int[] iArr = (int[]) v8dVar3.q1;
                            if (v8dVar3.getParent() instanceof View) {
                                dg2Var.getLocationInWindow(iArr);
                                int i3 = iArr[0];
                                int i4 = iArr[1];
                                ((View) v8dVar3.getParent()).getLocationInWindow(iArr);
                                float f = i4 - iArr[1];
                                if (f > cn.M(80.0f)) {
                                    for (vi9 vi9Var : (vi9[]) v8dVar3.p1) {
                                        vi9Var.J(0, false, false);
                                        vi9Var.start();
                                    }
                                    v8dVar3.z(cn.M(5.0f) + dg2Var.getChecksX() + (i3 - iArr[0]), f + dg2Var.getChecksY() + cn.M(6.0f), true);
                                    wx1Var.getMessagesController().B4(0L, "NEWCOMER_TICKS");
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
                wx1Var.showDialog(new a19((e) wx1Var, 2, false));
                return;
            case 23:
                wx1Var.m9();
                return;
            case 24:
                ju1 ju1Var = wx1Var.e0;
                if (ju1Var != null && wx1Var.vc != 5) {
                    ju1Var.u1();
                    return;
                }
                return;
            case 25:
                rh2 rh2Var = ((rh2[]) wx1Var.g0.b)[0];
                q4b q4bVar = rh2Var.d;
                q4b q4bVar2 = rh2Var.e;
                wx1Var.Y1 = !wx1Var.Y1;
                q4bVar.setPivotX(0.0f);
                q4bVar2.setPivotX(0.0f);
                if (wx1Var.Y1) {
                    q4bVar.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    q4bVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                } else {
                    q4bVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    q4bVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                }
                cn.h3(wx1Var.Z1, 6000L);
                return;
            case 26:
                b61.b0(wx1Var).I(2131623982, uo6.M0(2131753245, null), uo6.M0(2131753246, null)).j();
                return;
            case 27:
                wx1Var.s5(false);
                return;
            case 28:
                wx1Var.P9();
                return;
            default:
                wx1Var.Y9();
                return;
        }
    }
}
