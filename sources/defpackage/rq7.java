package defpackage;

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class rq7 implements Runnable {
    public final byte a;
    public final rr7 b;

    public rq7(rr7 rr7Var, byte b) {
        this.a = b;
        this.b = rr7Var;
    }

    @Override
    public final void run() {
        x9d x9dVar;
        int i;
        wn6 wn6Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        long j;
        boolean z5;
        nr7[] nr7VarArr;
        sr7 ad;
        tr7[] tr7VarArr;
        byte b = this.a;
        boolean z6 = false;
        boolean z7 = true;
        rr7 rr7Var = this.b;
        switch (b) {
            case 0:
                rr7Var.v0();
                return;
            case 1:
                rr7Var.S = null;
                rr7Var.q1(2, true);
                return;
            case 2:
                LaunchActivity launchActivity = LaunchActivity.H1;
                if (launchActivity != null) {
                    x9dVar = launchActivity.g1;
                } else {
                    x9dVar = null;
                }
                if ((x9dVar == null || x9dVar.c <= 0) && rr7Var.P != (i = rr7Var.Q)) {
                    rr7Var.P = i;
                    rr7Var.W1(false);
                    return;
                }
                return;
            case 3:
                rr7Var.b2();
                rr7Var.S1(0);
                rr7Var.Y1(0, true);
                rr7Var.A1(0);
                rr7Var.y1(0);
                return;
            case 4:
                rr7Var.b2();
                rr7Var.S1(1);
                rr7Var.Y1(1, true);
                rr7Var.A1(1);
                rr7Var.y1(1);
                return;
            case 5:
                rr7Var.P1();
                return;
            case 6:
                rr7Var.j1();
                return;
            case 7:
                rr7Var.getClass();
                rr7Var.showDialog(new tr8((e) rr7Var, 3, true));
                return;
            case 8:
                rr7Var.G0();
                return;
            case 9:
                nr7[] nr7VarArr2 = rr7Var.b;
                if (rr7Var.w0) {
                    rr7Var.w0 = false;
                    rr7Var.V1(nr7VarArr2[0]);
                    rr7Var.V1(nr7VarArr2[1]);
                    return;
                }
                return;
            case 10:
                rr7Var.l1();
                return;
            case 11:
                rr7Var.l0(false);
                return;
            case 12:
                nr7[] nr7VarArr3 = rr7Var.b;
                td4 td4Var = rr7Var.b0;
                jd4[] jd4VarArr = rr7Var.Z;
                if (rr7Var.getParentLayout() != null) {
                    wn6Var = null;
                    for (e eVar : rr7Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof wn6) {
                            wn6Var = (wn6) eVar;
                        }
                    }
                } else {
                    wn6Var = null;
                }
                if (wn6Var != null && wn6Var.c0() == rr7Var) {
                    z = true;
                } else {
                    z = false;
                }
                if (kd4.e(wn6Var) && !kd4.b(rr7Var)) {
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
                td4Var.c(z2, z3, z4, kd4.l(rr7Var));
                if (!z && rr7Var.d0) {
                    td4Var.b();
                }
                if (z && !rr7Var.d0) {
                    for (tr7 tr7Var : rr7Var.s0) {
                        if (tr7Var != null) {
                            tr7Var.h = false;
                        }
                    }
                }
                rr7Var.d0 = z;
                int i2 = 0;
                boolean z8 = false;
                while (i2 < jd4VarArr.length) {
                    if (z2 && kd4.d(nr7VarArr3[i2].g)) {
                        z5 = z7;
                    } else {
                        z5 = z6;
                    }
                    z8 |= z5;
                    if (z5) {
                        tr7 g0 = rr7Var.g0(i2);
                        ?? r12 = nr7VarArr3[i2].g;
                        if (g0 != null && r12 != 0) {
                            int paddingTop = r12.getPaddingTop();
                            int height = r12.getHeight() - r12.getPaddingBottom();
                            for (int i3 = z6; i3 < r12.getChildCount(); i3++) {
                                View childAt = r12.getChildAt(i3);
                                if ((childAt instanceof vb4) && childAt.getHeight() > 0) {
                                    vb4 vb4Var = (vb4) childAt;
                                    boolean z9 = z7;
                                    if (!vb4Var.P) {
                                        nr7VarArr = nr7VarArr3;
                                        if (((Math.min(height, childAt.getBottom()) - Math.max(paddingTop, childAt.getTop())) << 1) >= childAt.getHeight() && (ad = vb4Var.getAd()) != null && !ad.k) {
                                            ad.k = z9;
                                            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
                                            tL_messages_viewSponsoredMessage.random_id = ad.b.random_id;
                                            ConnectionsManager.getInstance(g0.a).sendRequest(tL_messages_viewSponsoredMessage, null);
                                        }
                                        nr7VarArr3 = nr7VarArr;
                                        z7 = true;
                                    }
                                }
                                nr7VarArr = nr7VarArr3;
                                nr7VarArr3 = nr7VarArr;
                                z7 = true;
                            }
                        }
                    }
                    rr7Var.a2(i2);
                    jd4VarArr[i2].a.b(z5);
                    jd4VarArr[i2].a.c();
                    i2++;
                    nr7VarArr3 = nr7VarArr3;
                    z6 = false;
                    z7 = true;
                }
                rq7 rq7Var = rr7Var.a0;
                if (!z8 && !z3) {
                    j = 400;
                } else {
                    j = 100;
                }
                ul.f3(rq7Var, j);
                return;
            case 13:
                if (rr7Var.q0) {
                    rr7Var.q0 = false;
                    rr7Var.p0 = false;
                    rr7Var.V1(rr7Var.b[0]);
                    return;
                }
                return;
            case 14:
                rr7Var.getClass();
                rr7Var.presentFragment(new ss7(new xu4(rr7Var, (byte) 16)));
                return;
            case 15:
                rr7Var.k0(true);
                return;
            case 16:
                rr7Var.k0(false);
                return;
            case 17:
                nr7[] nr7VarArr4 = rr7Var.b;
                if (rr7Var.i0 != 0) {
                    rr7Var.i0 = (byte) 0;
                    rr7Var.V1(nr7VarArr4[1]);
                    HashSet hashSet = rr7Var.n0;
                    if (hashSet != null) {
                        if (hashSet.equals(rr7Var.R1())) {
                            rr7Var.n0 = null;
                            return;
                        }
                        mr7 mr7Var = nr7VarArr4[1].g;
                        if (mr7Var == null) {
                            rr7Var.n0 = null;
                            return;
                        }
                        mr7Var.animate().cancel();
                        mr7Var.animate().alpha(0.0f).setDuration(160L).setInterpolator(n63.g).withEndAction(new sj7(rr7Var, mr7Var, (byte) 8)).start();
                        return;
                    }
                    return;
                }
                return;
            default:
                rr7Var.I.setVisibility(8);
                return;
        }
    }
}
