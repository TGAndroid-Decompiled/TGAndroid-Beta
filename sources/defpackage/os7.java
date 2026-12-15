package defpackage;

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class os7 implements Runnable {
    public final byte a;
    public final pt7 b;

    public os7(pt7 pt7Var, byte b) {
        this.a = b;
        this.b = pt7Var;
    }

    @Override
    public final void run() {
        pcd pcdVar;
        int i;
        bq6 bq6Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        long j;
        boolean z5;
        lt7[] lt7VarArr;
        qt7 ad;
        rt7[] rt7VarArr;
        byte b = this.a;
        boolean z6 = false;
        boolean z7 = true;
        pt7 pt7Var = this.b;
        switch (b) {
            case 0:
                pt7Var.y0();
                return;
            case 1:
                pt7Var.S = null;
                pt7Var.t1(2, true);
                return;
            case 2:
                LaunchActivity launchActivity = LaunchActivity.I1;
                if (launchActivity != null) {
                    pcdVar = launchActivity.g1;
                } else {
                    pcdVar = null;
                }
                if ((pcdVar == null || pcdVar.c <= 0) && pt7Var.P != (i = pt7Var.Q)) {
                    pt7Var.P = i;
                    pt7Var.a2(false);
                    return;
                }
                return;
            case 3:
                pt7Var.T1();
                return;
            case 4:
                pt7Var.m1();
                return;
            case 5:
                pt7Var.f2();
                pt7Var.W1(0);
                pt7Var.c2(0, true);
                pt7Var.E1(0);
                pt7Var.C1(0);
                return;
            case 6:
                pt7Var.f2();
                pt7Var.W1(1);
                pt7Var.c2(1, true);
                pt7Var.E1(1);
                pt7Var.C1(1);
                return;
            case 7:
                pt7Var.getClass();
                pt7Var.showDialog(new ut8((e) pt7Var, 3, true));
                return;
            case 8:
                pt7Var.K0();
                return;
            case 9:
                lt7[] lt7VarArr2 = pt7Var.b;
                ne4 ne4Var = pt7Var.b0;
                de4[] de4VarArr = pt7Var.Z;
                if (pt7Var.getParentLayout() != null) {
                    bq6Var = null;
                    for (e eVar : pt7Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof bq6) {
                            bq6Var = (bq6) eVar;
                        }
                    }
                } else {
                    bq6Var = null;
                }
                if (bq6Var != null && bq6Var.d0() == pt7Var) {
                    z = true;
                } else {
                    z = false;
                }
                if (ee4.e(bq6Var) && !ee4.b(pt7Var)) {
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
                ne4Var.c(z2, z3, z4, ee4.l(pt7Var));
                if (!z && pt7Var.d0) {
                    ne4Var.b();
                }
                if (z && !pt7Var.d0) {
                    for (rt7 rt7Var : pt7Var.s0) {
                        if (rt7Var != null) {
                            rt7Var.h = false;
                        }
                    }
                }
                pt7Var.d0 = z;
                int i2 = 0;
                boolean z8 = false;
                while (i2 < de4VarArr.length) {
                    if (z2 && ee4.d(lt7VarArr2[i2].g)) {
                        z5 = z7;
                    } else {
                        z5 = z6;
                    }
                    z8 |= z5;
                    if (z5) {
                        rt7 h0 = pt7Var.h0(i2);
                        ?? r12 = lt7VarArr2[i2].g;
                        if (h0 != null && r12 != 0) {
                            int paddingTop = r12.getPaddingTop();
                            int height = r12.getHeight() - r12.getPaddingBottom();
                            for (int i3 = z6; i3 < r12.getChildCount(); i3++) {
                                View childAt = r12.getChildAt(i3);
                                if ((childAt instanceof pc4) && childAt.getHeight() > 0) {
                                    pc4 pc4Var = (pc4) childAt;
                                    boolean z9 = z7;
                                    if (!pc4Var.P) {
                                        lt7VarArr = lt7VarArr2;
                                        if (((Math.min(height, childAt.getBottom()) - Math.max(paddingTop, childAt.getTop())) << 1) >= childAt.getHeight() && (ad = pc4Var.getAd()) != null && !ad.k) {
                                            ad.k = z9;
                                            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
                                            tL_messages_viewSponsoredMessage.random_id = ad.b.random_id;
                                            ConnectionsManager.getInstance(h0.a).sendRequest(tL_messages_viewSponsoredMessage, null);
                                        }
                                        lt7VarArr2 = lt7VarArr;
                                        z7 = true;
                                    }
                                }
                                lt7VarArr = lt7VarArr2;
                                lt7VarArr2 = lt7VarArr;
                                z7 = true;
                            }
                        }
                    }
                    pt7Var.e2(i2);
                    de4VarArr[i2].a.b(z5);
                    de4VarArr[i2].a.c();
                    i2++;
                    lt7VarArr2 = lt7VarArr2;
                    z6 = false;
                    z7 = true;
                }
                os7 os7Var = pt7Var.a0;
                if (!z8 && !z3) {
                    j = 400;
                } else {
                    j = 100;
                }
                bm.g3(os7Var, j);
                return;
            case 10:
                lt7[] lt7VarArr3 = pt7Var.b;
                if (pt7Var.w0) {
                    pt7Var.w0 = false;
                    pt7Var.Z1(lt7VarArr3[0]);
                    pt7Var.Z1(lt7VarArr3[1]);
                    return;
                }
                return;
            case 11:
                pt7Var.o1();
                return;
            case 12:
                pt7Var.n0(false);
                return;
            case 13:
                if (pt7Var.q0) {
                    pt7Var.q0 = false;
                    pt7Var.p0 = false;
                    pt7Var.Z1(pt7Var.b[0]);
                    return;
                }
                return;
            case 14:
                pt7Var.getClass();
                pt7Var.presentFragment(new ou7(new yl4(pt7Var, (byte) 20)));
                return;
            case 15:
                pt7Var.m0(true);
                return;
            case 16:
                pt7Var.m0(false);
                return;
            case 17:
                lt7[] lt7VarArr4 = pt7Var.b;
                if (pt7Var.i0 != 0) {
                    pt7Var.i0 = (byte) 0;
                    pt7Var.Z1(lt7VarArr4[1]);
                    HashSet hashSet = pt7Var.n0;
                    if (hashSet != null) {
                        if (hashSet.equals(pt7Var.V1())) {
                            pt7Var.n0 = null;
                            return;
                        }
                        kt7 kt7Var = lt7VarArr4[1].g;
                        if (kt7Var == null) {
                            pt7Var.n0 = null;
                            return;
                        }
                        kt7Var.animate().cancel();
                        kt7Var.animate().alpha(0.0f).setDuration(160L).setInterpolator(f73.g).withEndAction(new il7(pt7Var, kt7Var, (byte) 11)).start();
                        return;
                    }
                    return;
                }
                return;
            default:
                pt7Var.I.setVisibility(8);
                return;
        }
    }
}
