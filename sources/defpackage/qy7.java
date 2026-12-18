package defpackage;

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class qy7 implements Runnable {
    public final byte a;
    public final pz7 b;

    public qy7(pz7 pz7Var, byte b) {
        this.a = b;
        this.b = pz7Var;
    }

    @Override
    public final void run() {
        and andVar;
        int i;
        iv6 iv6Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        long j;
        boolean z5;
        lz7[] lz7VarArr;
        qz7 ad;
        rz7[] rz7VarArr;
        byte b = this.a;
        boolean z6 = false;
        boolean z7 = true;
        pz7 pz7Var = this.b;
        switch (b) {
            case 0:
                pz7Var.F0();
                return;
            case 1:
                pz7Var.V = null;
                pz7Var.A1(2, true);
                return;
            case 2:
                LaunchActivity launchActivity = LaunchActivity.L1;
                if (launchActivity != null) {
                    andVar = launchActivity.j1;
                } else {
                    andVar = null;
                }
                if ((andVar == null || andVar.c <= 0) && pz7Var.S != (i = pz7Var.T)) {
                    pz7Var.S = i;
                    pz7Var.h2(false);
                    return;
                }
                return;
            case 3:
                pz7Var.a2();
                return;
            case 4:
                pz7Var.t1();
                return;
            case 5:
                pz7Var.m2();
                pz7Var.d2(0);
                pz7Var.j2(0, true);
                pz7Var.L1(0);
                pz7Var.J1(0);
                return;
            case 6:
                pz7Var.m2();
                pz7Var.d2(1);
                pz7Var.j2(1, true);
                pz7Var.L1(1);
                pz7Var.J1(1);
                return;
            case 7:
                pz7Var.getClass();
                pz7Var.showDialog(new m09((e) pz7Var, 3, true));
                return;
            case 8:
                pz7Var.R0();
                return;
            case 9:
                lz7[] lz7VarArr2 = pz7Var.b;
                ai4 ai4Var = pz7Var.e0;
                ph4[] ph4VarArr = pz7Var.c0;
                if (pz7Var.getParentLayout() != null) {
                    iv6Var = null;
                    for (e eVar : pz7Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof iv6) {
                            iv6Var = (iv6) eVar;
                        }
                    }
                } else {
                    iv6Var = null;
                }
                if (iv6Var != null && iv6Var.j0() == pz7Var) {
                    z = true;
                } else {
                    z = false;
                }
                if (qh4.e(iv6Var) && !qh4.b(pz7Var)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z && z2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (PhotoViewer.C0() && PhotoViewer.q0().V0()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                ai4Var.c(z2, z3, z4, qh4.l(pz7Var));
                if (!z && pz7Var.g0) {
                    ai4Var.b();
                }
                if (z && !pz7Var.g0) {
                    for (rz7 rz7Var : pz7Var.v0) {
                        if (rz7Var != null) {
                            rz7Var.h = false;
                        }
                    }
                }
                pz7Var.g0 = z;
                int i2 = 0;
                boolean z8 = false;
                while (i2 < ph4VarArr.length) {
                    if (z2 && qh4.d(lz7VarArr2[i2].g)) {
                        z5 = z7;
                    } else {
                        z5 = z6;
                    }
                    z8 |= z5;
                    if (z5) {
                        rz7 n0 = pz7Var.n0(i2);
                        ?? r12 = lz7VarArr2[i2].g;
                        if (n0 != null && r12 != 0) {
                            int paddingTop = r12.getPaddingTop();
                            int height = r12.getHeight() - r12.getPaddingBottom();
                            for (int i3 = z6; i3 < r12.getChildCount(); i3++) {
                                View childAt = r12.getChildAt(i3);
                                if ((childAt instanceof cg4) && childAt.getHeight() > 0) {
                                    cg4 cg4Var = (cg4) childAt;
                                    boolean z9 = z7;
                                    if (!cg4Var.S) {
                                        lz7VarArr = lz7VarArr2;
                                        if (((Math.min(height, childAt.getBottom()) - Math.max(paddingTop, childAt.getTop())) << 1) >= childAt.getHeight() && (ad = cg4Var.getAd()) != null && !ad.k) {
                                            ad.k = z9;
                                            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
                                            tL_messages_viewSponsoredMessage.random_id = ad.b.random_id;
                                            ConnectionsManager.getInstance(n0.a).sendRequest(tL_messages_viewSponsoredMessage, null);
                                        }
                                        lz7VarArr2 = lz7VarArr;
                                        z7 = true;
                                    }
                                }
                                lz7VarArr = lz7VarArr2;
                                lz7VarArr2 = lz7VarArr;
                                z7 = true;
                            }
                        }
                    }
                    pz7Var.l2(i2);
                    ph4VarArr[i2].a.b(z5);
                    ph4VarArr[i2].a.c();
                    i2++;
                    lz7VarArr2 = lz7VarArr2;
                    z6 = false;
                    z7 = true;
                }
                qy7 qy7Var = pz7Var.d0;
                if (!z8 && !z3) {
                    j = 400;
                } else {
                    j = 100;
                }
                cm.g3(qy7Var, j);
                return;
            case 10:
                lz7[] lz7VarArr3 = pz7Var.b;
                if (pz7Var.z0) {
                    pz7Var.z0 = false;
                    pz7Var.g2(lz7VarArr3[0]);
                    pz7Var.g2(lz7VarArr3[1]);
                    return;
                }
                return;
            case 11:
                pz7Var.v1();
                return;
            case 12:
                pz7Var.t0(false);
                return;
            case 13:
                if (pz7Var.t0) {
                    pz7Var.t0 = false;
                    pz7Var.s0 = false;
                    pz7Var.g2(pz7Var.b[0]);
                    return;
                }
                return;
            case 14:
                pz7Var.getClass();
                pz7Var.presentFragment(new o08(new ah3(pz7Var)));
                return;
            case 15:
                pz7Var.s0(true);
                return;
            case 16:
                pz7Var.s0(false);
                return;
            case 17:
                lz7[] lz7VarArr4 = pz7Var.b;
                if (pz7Var.l0 != 0) {
                    pz7Var.l0 = (byte) 0;
                    pz7Var.g2(lz7VarArr4[1]);
                    HashSet hashSet = pz7Var.q0;
                    if (hashSet != null) {
                        if (hashSet.equals(pz7Var.c2())) {
                            pz7Var.q0 = null;
                            return;
                        }
                        kz7 kz7Var = lz7VarArr4[1].g;
                        if (kz7Var == null) {
                            pz7Var.q0 = null;
                            return;
                        }
                        kz7Var.animate().cancel();
                        kz7Var.animate().alpha(0.0f).setDuration(160L).setInterpolator(i83.g).withEndAction(new dq7(pz7Var, kz7Var, (byte) 21)).start();
                        return;
                    }
                    return;
                }
                return;
            default:
                pz7Var.L.setVisibility(8);
                return;
        }
    }
}
