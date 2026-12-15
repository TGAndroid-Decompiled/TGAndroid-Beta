package defpackage;

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class ms7 implements Runnable {
    public final byte a;
    public final nt7 b;

    public ms7(nt7 nt7Var, byte b) {
        this.a = b;
        this.b = nt7Var;
    }

    @Override
    public final void run() {
        ncd ncdVar;
        int i;
        zp6 zp6Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        long j;
        boolean z5;
        jt7[] jt7VarArr;
        ot7 ad;
        pt7[] pt7VarArr;
        byte b = this.a;
        boolean z6 = false;
        boolean z7 = true;
        nt7 nt7Var = this.b;
        switch (b) {
            case 0:
                nt7Var.y0();
                return;
            case 1:
                nt7Var.S = null;
                nt7Var.t1(2, true);
                return;
            case 2:
                LaunchActivity launchActivity = LaunchActivity.I1;
                if (launchActivity != null) {
                    ncdVar = launchActivity.g1;
                } else {
                    ncdVar = null;
                }
                if ((ncdVar == null || ncdVar.c <= 0) && nt7Var.P != (i = nt7Var.Q)) {
                    nt7Var.P = i;
                    nt7Var.a2(false);
                    return;
                }
                return;
            case 3:
                nt7Var.T1();
                return;
            case 4:
                nt7Var.m1();
                return;
            case 5:
                nt7Var.f2();
                nt7Var.W1(0);
                nt7Var.c2(0, true);
                nt7Var.E1(0);
                nt7Var.C1(0);
                return;
            case 6:
                nt7Var.f2();
                nt7Var.W1(1);
                nt7Var.c2(1, true);
                nt7Var.E1(1);
                nt7Var.C1(1);
                return;
            case 7:
                nt7Var.getClass();
                nt7Var.showDialog(new st8((e) nt7Var, 3, true));
                return;
            case 8:
                nt7Var.K0();
                return;
            case 9:
                jt7[] jt7VarArr2 = nt7Var.b;
                ne4 ne4Var = nt7Var.b0;
                de4[] de4VarArr = nt7Var.Z;
                if (nt7Var.getParentLayout() != null) {
                    zp6Var = null;
                    for (e eVar : nt7Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof zp6) {
                            zp6Var = (zp6) eVar;
                        }
                    }
                } else {
                    zp6Var = null;
                }
                if (zp6Var != null && zp6Var.d0() == nt7Var) {
                    z = true;
                } else {
                    z = false;
                }
                if (ee4.e(zp6Var) && !ee4.b(nt7Var)) {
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
                ne4Var.c(z2, z3, z4, ee4.l(nt7Var));
                if (!z && nt7Var.d0) {
                    ne4Var.b();
                }
                if (z && !nt7Var.d0) {
                    for (pt7 pt7Var : nt7Var.s0) {
                        if (pt7Var != null) {
                            pt7Var.h = false;
                        }
                    }
                }
                nt7Var.d0 = z;
                int i2 = 0;
                boolean z8 = false;
                while (i2 < de4VarArr.length) {
                    if (z2 && ee4.d(jt7VarArr2[i2].g)) {
                        z5 = z7;
                    } else {
                        z5 = z6;
                    }
                    z8 |= z5;
                    if (z5) {
                        pt7 h0 = nt7Var.h0(i2);
                        ?? r12 = jt7VarArr2[i2].g;
                        if (h0 != null && r12 != 0) {
                            int paddingTop = r12.getPaddingTop();
                            int height = r12.getHeight() - r12.getPaddingBottom();
                            for (int i3 = z6; i3 < r12.getChildCount(); i3++) {
                                View childAt = r12.getChildAt(i3);
                                if ((childAt instanceof pc4) && childAt.getHeight() > 0) {
                                    pc4 pc4Var = (pc4) childAt;
                                    boolean z9 = z7;
                                    if (!pc4Var.P) {
                                        jt7VarArr = jt7VarArr2;
                                        if (((Math.min(height, childAt.getBottom()) - Math.max(paddingTop, childAt.getTop())) << 1) >= childAt.getHeight() && (ad = pc4Var.getAd()) != null && !ad.k) {
                                            ad.k = z9;
                                            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
                                            tL_messages_viewSponsoredMessage.random_id = ad.b.random_id;
                                            ConnectionsManager.getInstance(h0.a).sendRequest(tL_messages_viewSponsoredMessage, null);
                                        }
                                        jt7VarArr2 = jt7VarArr;
                                        z7 = true;
                                    }
                                }
                                jt7VarArr = jt7VarArr2;
                                jt7VarArr2 = jt7VarArr;
                                z7 = true;
                            }
                        }
                    }
                    nt7Var.e2(i2);
                    de4VarArr[i2].a.b(z5);
                    de4VarArr[i2].a.c();
                    i2++;
                    jt7VarArr2 = jt7VarArr2;
                    z6 = false;
                    z7 = true;
                }
                ms7 ms7Var = nt7Var.a0;
                if (!z8 && !z3) {
                    j = 400;
                } else {
                    j = 100;
                }
                bm.g3(ms7Var, j);
                return;
            case 10:
                jt7[] jt7VarArr3 = nt7Var.b;
                if (nt7Var.w0) {
                    nt7Var.w0 = false;
                    nt7Var.Z1(jt7VarArr3[0]);
                    nt7Var.Z1(jt7VarArr3[1]);
                    return;
                }
                return;
            case 11:
                nt7Var.o1();
                return;
            case 12:
                nt7Var.n0(false);
                return;
            case 13:
                if (nt7Var.q0) {
                    nt7Var.q0 = false;
                    nt7Var.p0 = false;
                    nt7Var.Z1(nt7Var.b[0]);
                    return;
                }
                return;
            case 14:
                nt7Var.getClass();
                nt7Var.presentFragment(new mu7(new yl4(nt7Var, (byte) 20)));
                return;
            case 15:
                nt7Var.m0(true);
                return;
            case 16:
                nt7Var.m0(false);
                return;
            case 17:
                jt7[] jt7VarArr4 = nt7Var.b;
                if (nt7Var.i0 != 0) {
                    nt7Var.i0 = (byte) 0;
                    nt7Var.Z1(jt7VarArr4[1]);
                    HashSet hashSet = nt7Var.n0;
                    if (hashSet != null) {
                        if (hashSet.equals(nt7Var.V1())) {
                            nt7Var.n0 = null;
                            return;
                        }
                        it7 it7Var = jt7VarArr4[1].g;
                        if (it7Var == null) {
                            nt7Var.n0 = null;
                            return;
                        }
                        it7Var.animate().cancel();
                        it7Var.animate().alpha(0.0f).setDuration(160L).setInterpolator(f73.g).withEndAction(new gl7(nt7Var, it7Var, (byte) 11)).start();
                        return;
                    }
                    return;
                }
                return;
            default:
                nt7Var.I.setVisibility(8);
                return;
        }
    }
}
