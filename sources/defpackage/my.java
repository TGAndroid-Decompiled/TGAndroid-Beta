package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class my implements Runnable {
    public final byte a;
    public final cv1 b;

    public my(cv1 cv1Var, byte b) {
        this.a = b;
        this.b = cv1Var;
    }

    @Override
    public final void run() {
        ec2 ec2Var;
        y57 messageObject;
        j49[] j49VarArr;
        byte b = this.a;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                cv1Var.Cc();
                return;
            case 1:
                cv1Var.Ba("");
                return;
            case 2:
                cv1Var.rc = true;
                cv1Var.ed(true);
                return;
            case 3:
                is1 is1Var = cv1Var.Nb;
                if (is1Var != null) {
                    is1Var.requestLayout();
                    return;
                }
                return;
            case 4:
                cv1Var.E9();
                return;
            case 5:
                cv1Var.d8 = Integer.MAX_VALUE;
                cv1Var.f8 = false;
                cv1Var.g8 = 0L;
                cv1Var.h8 = null;
                cv1Var.i8 = null;
                cv1Var.j8 = null;
                cv1Var.k8 = -1;
                cv1Var.e8 = false;
                cv1Var.Fd(false);
                cv1Var.m8 = null;
                return;
            case 6:
                FrameLayout.LayoutParams e = que.e(-1, -2, 87);
                e.bottomMargin = cv1Var.a0.getMeasuredHeight();
                cv1Var.m1.addView(cv1Var.N1, e);
                cv1Var.N1.setTranslationY(-gl.n);
                cv1Var.N1.p(0.0f, cv1Var.a0.getEmojiButton().getX() + gl.M(22.0f));
                cv1Var.N1.w();
                return;
            case 7:
                cv1Var.Vb(false, true);
                return;
            case 8:
                cv1Var.getNotificationCenter().j(cv1Var.da);
                return;
            case 9:
                cv1Var.d9();
                return;
            case 10:
                jm1 jm1Var = new jm1(cv1Var, (byte) 13);
                if (h3d.A()) {
                    jm1Var.run();
                    return;
                }
                pxa pxaVar = new pxa(jm1Var, (byte) 17);
                h3d.h.add(pxaVar);
                gl.e3(pxaVar, 150L);
                return;
            case 11:
                cv1Var.V4();
                return;
            case 12:
                cv1Var.Fa(null, cv1Var.I8);
                cv1Var.I8 = null;
                return;
            case 13:
                gl.e0(cv1Var.A0, new bm0((byte) 5));
                lt1 lt1Var = cv1Var.D0;
                if (lt1Var != null) {
                    lt1Var.J(true);
                    return;
                }
                return;
            case 14:
                gl.e0(cv1Var.A0, new bm0((byte) 4));
                lt1 lt1Var2 = cv1Var.D0;
                if (lt1Var2 != null) {
                    lt1Var2.J(false);
                    return;
                }
                return;
            case 15:
                cv1Var.bd();
                return;
            case 16:
                cv1Var.k5();
                return;
            case 17:
                cv1Var.a0.o1();
                return;
            case 18:
                cv1 cv1Var2 = this.b;
                int i = cv1Var2.gc;
                if (i != 0) {
                    cv1Var2.I(i, cv1Var2.hc, cv1Var2.jc ? 1 : 0, cv1Var2.lc, cv1Var2.ic, cv1Var2.kc);
                    cv1Var2.gc = 0;
                    return;
                }
                return;
            case 19:
                if (!cv1Var.A3 && cv1Var.A0 != null && cv1Var.getParentActivity() != null && cv1Var.fragmentView != null) {
                    qpc qpcVar = cv1Var.K2;
                    if (qpcVar != null) {
                        if (qpcVar.W) {
                            return;
                        }
                    } else {
                        qt1 qt1Var = cv1Var.m1;
                        int indexOfChild = qt1Var.indexOfChild(cv1Var.U);
                        if (indexOfChild != -1) {
                            qpc qpcVar2 = new qpc(cv1Var.getParentActivity());
                            cv1Var.K2 = qpcVar2;
                            qpcVar2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                            cv1Var.K2.l(cv1Var.L);
                            qt1Var.addView(cv1Var.K2, indexOfChild + 1, que.e(-1, 150, 55));
                        } else {
                            return;
                        }
                    }
                    int childCount = cv1Var.A0.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = cv1Var.A0.getChildAt(i2);
                        if ((childAt instanceof ec2) && (messageObject = (ec2Var = (ec2) childAt).getMessageObject()) != null && messageObject.O3() && messageObject.p4()) {
                            qpc qpcVar3 = cv1Var.K2;
                            int[] iArr = (int[]) qpcVar3.Z0;
                            if (qpcVar3.getParent() instanceof View) {
                                ec2Var.getLocationInWindow(iArr);
                                int i3 = iArr[0];
                                int i4 = iArr[1];
                                ((View) qpcVar3.getParent()).getLocationInWindow(iArr);
                                float f = i4 - iArr[1];
                                if (f > gl.M(80.0f)) {
                                    for (j49 j49Var : (j49[]) qpcVar3.Y0) {
                                        j49Var.I(0, false, false);
                                        j49Var.start();
                                    }
                                    qpcVar3.x(gl.M(5.0f) + ec2Var.getChecksX() + (i3 - iArr[0]), f + ec2Var.getChecksY() + gl.M(6.0f), true);
                                    cv1Var.getMessagesController().v4(0L, "NEWCOMER_TICKS");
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
                cv1Var.e9();
                return;
            case 21:
                cv1Var.h9();
                return;
            case 22:
                pr1 pr1Var = cv1Var.a0;
                if (pr1Var != null && cv1Var.ec != 5) {
                    pr1Var.o1();
                    return;
                }
                return;
            case 23:
                od2 od2Var = ((od2[]) cv1Var.c0.b)[0];
                qoa qoaVar = od2Var.d;
                qoa qoaVar2 = od2Var.e;
                cv1Var.U1 = !cv1Var.U1;
                qoaVar.setPivotX(0.0f);
                qoaVar2.setPivotX(0.0f);
                if (cv1Var.U1) {
                    qoaVar.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    qoaVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                } else {
                    qoaVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    qoaVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                }
                gl.e3(cv1Var.V1, 6000L);
                return;
            case 24:
                e31.b0(cv1Var).I(2131623982, sc6.M0(2131753275, null), sc6.M0(2131753276, null)).j();
                return;
            case 25:
                cv1Var.l5(false);
                return;
            case 26:
                cv1Var.Q9();
                return;
            case 27:
                if (cv1Var.getUserConfig().p()) {
                    cv1Var.Cc = null;
                    cv1Var.yd(true);
                    e31.b0(cv1Var).c(sc6.M0(2131754481, null)).j();
                    cv1Var.getMessagesController().n0(true);
                    return;
                }
                cv1Var.showDialog(new an8((e) cv1Var, 3, true));
                return;
            case 28:
                gl.C2(cv1Var.Z0);
                return;
            default:
                cv1Var.H9();
                return;
        }
    }
}
