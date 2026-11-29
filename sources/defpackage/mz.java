package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class mz implements Runnable {
    public final byte a;
    public final zv1 b;

    public mz(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override
    public final void run() {
        bd2 bd2Var;
        s67 messageObject;
        q49[] q49VarArr;
        byte b = this.a;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.Ec();
                return;
            case 1:
                zv1Var.Ca("");
                return;
            case 2:
                zv1Var.tc = true;
                zv1Var.gd(true);
                return;
            case 3:
                gt1 gt1Var = zv1Var.Nb;
                if (gt1Var != null) {
                    gt1Var.requestLayout();
                    return;
                }
                return;
            case 4:
                zv1Var.F9();
                return;
            case 5:
                zv1Var.d8 = Integer.MAX_VALUE;
                zv1Var.f8 = false;
                zv1Var.g8 = 0L;
                zv1Var.h8 = null;
                zv1Var.i8 = null;
                zv1Var.j8 = null;
                zv1Var.k8 = -1;
                zv1Var.e8 = false;
                zv1Var.Hd(false);
                zv1Var.m8 = null;
                return;
            case 6:
                FrameLayout.LayoutParams e = dve.e(-1, -2, 87);
                e.bottomMargin = zv1Var.a0.getMeasuredHeight();
                zv1Var.m1.addView(zv1Var.N1, e);
                zv1Var.N1.setTranslationY(-hm.n);
                zv1Var.N1.p(0.0f, zv1Var.a0.getEmojiButton().getX() + hm.L(22.0f));
                zv1Var.N1.w();
                return;
            case 7:
                zv1Var.Xb(false, true);
                return;
            case 8:
                zv1Var.getNotificationCenter().j(zv1Var.da);
                return;
            case 9:
                zv1Var.e9();
                return;
            case 10:
                hn1 hn1Var = new hn1(zv1Var, (byte) 13);
                if (r3d.A()) {
                    hn1Var.run();
                    return;
                }
                mpa mpaVar = new mpa(hn1Var, (byte) 18);
                r3d.h.add(mpaVar);
                hm.d3(mpaVar, 150L);
                return;
            case 11:
                zv1Var.W4();
                return;
            case 12:
                zv1Var.Ga(null, zv1Var.I8);
                zv1Var.I8 = null;
                return;
            case 13:
                hm.d0(zv1Var.A0, new bn0((byte) 5));
                iu1 iu1Var = zv1Var.D0;
                if (iu1Var != null) {
                    iu1Var.J(true);
                    return;
                }
                return;
            case 14:
                hm.d0(zv1Var.A0, new bn0((byte) 4));
                iu1 iu1Var2 = zv1Var.D0;
                if (iu1Var2 != null) {
                    iu1Var2.J(false);
                    return;
                }
                return;
            case 15:
                zv1Var.dd();
                return;
            case 16:
                zv1Var.l5();
                return;
            case 17:
                zv1Var.a0.q1();
                return;
            case 18:
                zv1 zv1Var2 = this.b;
                int i = zv1Var2.ic;
                if (i != 0) {
                    zv1Var2.J(i, zv1Var2.jc, zv1Var2.lc ? 1 : 0, zv1Var2.nc, zv1Var2.kc, zv1Var2.mc);
                    zv1Var2.ic = 0;
                    return;
                }
                return;
            case 19:
                if (!zv1Var.A3 && zv1Var.A0 != null && zv1Var.getParentActivity() != null && zv1Var.fragmentView != null) {
                    aqc aqcVar = zv1Var.K2;
                    if (aqcVar != null) {
                        if (aqcVar.W) {
                            return;
                        }
                    } else {
                        nu1 nu1Var = zv1Var.m1;
                        int indexOfChild = nu1Var.indexOfChild(zv1Var.U);
                        if (indexOfChild != -1) {
                            aqc aqcVar2 = new aqc(zv1Var.getParentActivity());
                            zv1Var.K2 = aqcVar2;
                            aqcVar2.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
                            zv1Var.K2.l(zv1Var.L);
                            nu1Var.addView(zv1Var.K2, indexOfChild + 1, dve.e(-1, 150, 55));
                        } else {
                            return;
                        }
                    }
                    int childCount = zv1Var.A0.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = zv1Var.A0.getChildAt(i2);
                        if ((childAt instanceof bd2) && (messageObject = (bd2Var = (bd2) childAt).getMessageObject()) != null && messageObject.O3() && messageObject.p4()) {
                            aqc aqcVar3 = zv1Var.K2;
                            int[] iArr = (int[]) aqcVar3.Z0;
                            if (aqcVar3.getParent() instanceof View) {
                                bd2Var.getLocationInWindow(iArr);
                                int i3 = iArr[0];
                                int i4 = iArr[1];
                                ((View) aqcVar3.getParent()).getLocationInWindow(iArr);
                                float f = i4 - iArr[1];
                                if (f > hm.L(80.0f)) {
                                    for (q49 q49Var : (q49[]) aqcVar3.Y0) {
                                        q49Var.I(0, false, false);
                                        q49Var.start();
                                    }
                                    aqcVar3.x(hm.L(5.0f) + bd2Var.getChecksX() + (i3 - iArr[0]), f + bd2Var.getChecksY() + hm.L(6.0f), true);
                                    zv1Var.getMessagesController().w4(0L, "NEWCOMER_TICKS");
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
                zv1Var.f9();
                return;
            case 21:
                zv1Var.i9();
                return;
            case 22:
                ns1 ns1Var = zv1Var.a0;
                if (ns1Var != null && zv1Var.ec != 5) {
                    ns1Var.q1();
                    return;
                }
                return;
            case 23:
                me2 me2Var = ((me2[]) zv1Var.c0.b)[0];
                yoa yoaVar = me2Var.d;
                yoa yoaVar2 = me2Var.e;
                zv1Var.U1 = !zv1Var.U1;
                yoaVar.setPivotX(0.0f);
                yoaVar2.setPivotX(0.0f);
                if (zv1Var.U1) {
                    yoaVar.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    yoaVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                } else {
                    yoaVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    yoaVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                }
                hm.d3(zv1Var.V1, 6000L);
                return;
            case 24:
                d41.b0(zv1Var).I(2131623982, nd6.M0(2131753251, null), nd6.M0(2131753252, null)).j();
                return;
            case 25:
                zv1Var.m5(false);
                return;
            case 26:
                zv1Var.R9();
                return;
            case 27:
                if (zv1Var.getUserConfig().p()) {
                    zv1Var.Ec = null;
                    zv1Var.Ad(true);
                    d41.b0(zv1Var).c(nd6.M0(2131754481, null)).j();
                    zv1Var.getMessagesController().n0(true);
                    return;
                }
                zv1Var.showDialog(new jn8((e) zv1Var, 3, true));
                return;
            case 28:
                hm.B2(zv1Var.Z0);
                return;
            default:
                zv1Var.I9();
                return;
        }
    }
}
