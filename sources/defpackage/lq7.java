package defpackage;

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class lq7 implements Runnable {
    public final byte a;
    public final lr7 b;

    public lq7(lr7 lr7Var, byte b) {
        this.a = b;
        this.b = lr7Var;
    }

    @Override
    public final void run() {
        r9d r9dVar;
        int i;
        qn6 qn6Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        long j;
        boolean z5;
        hr7[] hr7VarArr;
        mr7 ad;
        nr7[] nr7VarArr;
        byte b = this.a;
        boolean z6 = false;
        boolean z7 = true;
        lr7 lr7Var = this.b;
        switch (b) {
            case 0:
                lr7Var.v0();
                return;
            case 1:
                lr7Var.S = null;
                lr7Var.n1(2, true);
                return;
            case 2:
                LaunchActivity launchActivity = LaunchActivity.H1;
                if (launchActivity != null) {
                    r9dVar = launchActivity.g1;
                } else {
                    r9dVar = null;
                }
                if ((r9dVar == null || r9dVar.c <= 0) && lr7Var.P != (i = lr7Var.Q)) {
                    lr7Var.P = i;
                    lr7Var.U1(false);
                    return;
                }
                return;
            case 3:
                lr7Var.Z1();
                lr7Var.P1(0);
                lr7Var.W1(0, true);
                lr7Var.x1(0);
                lr7Var.v1(0);
                return;
            case 4:
                lr7Var.Z1();
                lr7Var.P1(1);
                lr7Var.W1(1, true);
                lr7Var.x1(1);
                lr7Var.v1(1);
                return;
            case 5:
                lr7Var.M1();
                return;
            case 6:
                lr7Var.g1();
                return;
            case 7:
                hr7[] hr7VarArr2 = lr7Var.b;
                pd4 pd4Var = lr7Var.b0;
                fd4[] fd4VarArr = lr7Var.Z;
                if (lr7Var.getParentLayout() != null) {
                    qn6Var = null;
                    for (e eVar : lr7Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof qn6) {
                            qn6Var = (qn6) eVar;
                        }
                    }
                } else {
                    qn6Var = null;
                }
                if (qn6Var != null && qn6Var.c0() == lr7Var) {
                    z = true;
                } else {
                    z = false;
                }
                if (gd4.e(qn6Var) && !gd4.b(lr7Var)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z && z2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (PhotoViewer.C0() && PhotoViewer.r0().V0()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                pd4Var.c(z2, z3, z4, gd4.l(lr7Var));
                if (!z && lr7Var.d0) {
                    pd4Var.b();
                }
                if (z && !lr7Var.d0) {
                    for (nr7 nr7Var : lr7Var.s0) {
                        if (nr7Var != null) {
                            nr7Var.h = false;
                        }
                    }
                }
                lr7Var.d0 = z;
                int i2 = 0;
                boolean z8 = false;
                while (i2 < fd4VarArr.length) {
                    if (z2 && gd4.d(hr7VarArr2[i2].g)) {
                        z5 = z7;
                    } else {
                        z5 = z6;
                    }
                    z8 |= z5;
                    if (z5) {
                        nr7 g0 = lr7Var.g0(i2);
                        ?? r12 = hr7VarArr2[i2].g;
                        if (g0 != null && r12 != 0) {
                            int paddingTop = r12.getPaddingTop();
                            int height = r12.getHeight() - r12.getPaddingBottom();
                            for (int i3 = z6; i3 < r12.getChildCount(); i3++) {
                                View childAt = r12.getChildAt(i3);
                                if ((childAt instanceof rb4) && childAt.getHeight() > 0) {
                                    rb4 rb4Var = (rb4) childAt;
                                    boolean z9 = z7;
                                    if (!rb4Var.P) {
                                        hr7VarArr = hr7VarArr2;
                                        if (((Math.min(height, childAt.getBottom()) - Math.max(paddingTop, childAt.getTop())) << 1) >= childAt.getHeight() && (ad = rb4Var.getAd()) != null && !ad.k) {
                                            ad.k = z9;
                                            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
                                            tL_messages_viewSponsoredMessage.random_id = ad.b.random_id;
                                            ConnectionsManager.getInstance(g0.a).sendRequest(tL_messages_viewSponsoredMessage, null);
                                        }
                                        hr7VarArr2 = hr7VarArr;
                                        z7 = true;
                                    }
                                }
                                hr7VarArr = hr7VarArr2;
                                hr7VarArr2 = hr7VarArr;
                                z7 = true;
                            }
                        }
                    }
                    lr7Var.Y1(i2);
                    fd4VarArr[i2].a.b(z5);
                    fd4VarArr[i2].a.c();
                    i2++;
                    hr7VarArr2 = hr7VarArr2;
                    z6 = false;
                    z7 = true;
                }
                lq7 lq7Var = lr7Var.a0;
                if (!z8 && !z3) {
                    j = 400;
                } else {
                    j = 100;
                }
                pl.f3(lq7Var, j);
                return;
            case 8:
                lr7Var.getClass();
                lr7Var.showDialog(new mr8((e) lr7Var, 3, true));
                return;
            case 9:
                lr7Var.G0();
                return;
            case 10:
                hr7[] hr7VarArr3 = lr7Var.b;
                if (lr7Var.w0) {
                    lr7Var.w0 = false;
                    lr7Var.T1(hr7VarArr3[0]);
                    lr7Var.T1(hr7VarArr3[1]);
                    return;
                }
                return;
            case 11:
                lr7Var.i1();
                return;
            case 12:
                lr7Var.l0(false);
                return;
            case 13:
                if (lr7Var.q0) {
                    lr7Var.q0 = false;
                    lr7Var.p0 = false;
                    lr7Var.T1(lr7Var.b[0]);
                    return;
                }
                return;
            case 14:
                lr7Var.getClass();
                lr7Var.presentFragment(new ls7(new qj4(lr7Var, (byte) 19)));
                return;
            case 15:
                lr7Var.k0(true);
                return;
            case 16:
                lr7Var.k0(false);
                return;
            case 17:
                hr7[] hr7VarArr4 = lr7Var.b;
                if (lr7Var.i0 != 0) {
                    lr7Var.i0 = (byte) 0;
                    lr7Var.T1(hr7VarArr4[1]);
                    HashSet hashSet = lr7Var.n0;
                    if (hashSet != null) {
                        if (hashSet.equals(lr7Var.O1())) {
                            lr7Var.n0 = null;
                            return;
                        }
                        gr7 gr7Var = hr7VarArr4[1].g;
                        if (gr7Var == null) {
                            lr7Var.n0 = null;
                            return;
                        }
                        gr7Var.animate().cancel();
                        gr7Var.animate().alpha(0.0f).setDuration(160L).setInterpolator(j63.g).withEndAction(new mj7(lr7Var, gr7Var, (byte) 8)).start();
                        return;
                    }
                    return;
                }
                return;
            default:
                lr7Var.I.setVisibility(8);
                return;
        }
    }
}
