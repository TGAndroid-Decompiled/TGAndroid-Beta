package defpackage;

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class mr7 implements Runnable {
    public final byte a;
    public final ms7 b;

    public mr7(ms7 ms7Var, byte b) {
        this.a = b;
        this.b = ms7Var;
    }

    @Override
    public final void run() {
        iad iadVar;
        int i;
        bp6 bp6Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        long j;
        boolean z5;
        is7[] is7VarArr;
        ns7 ad;
        os7[] os7VarArr;
        byte b = this.a;
        boolean z6 = false;
        boolean z7 = true;
        ms7 ms7Var = this.b;
        switch (b) {
            case 0:
                ms7Var.y0();
                return;
            case 1:
                ms7Var.S = null;
                ms7Var.u1(2, true);
                return;
            case 2:
                LaunchActivity launchActivity = LaunchActivity.I1;
                if (launchActivity != null) {
                    iadVar = launchActivity.g1;
                } else {
                    iadVar = null;
                }
                if ((iadVar == null || iadVar.c <= 0) && ms7Var.P != (i = ms7Var.Q)) {
                    ms7Var.P = i;
                    ms7Var.b2(false);
                    return;
                }
                return;
            case 3:
                ms7Var.U1();
                return;
            case 4:
                ms7Var.n1();
                return;
            case 5:
                ms7Var.g2();
                ms7Var.X1(0);
                ms7Var.d2(0, true);
                ms7Var.F1(0);
                ms7Var.D1(0);
                return;
            case 6:
                ms7Var.g2();
                ms7Var.X1(1);
                ms7Var.d2(1, true);
                ms7Var.F1(1);
                ms7Var.D1(1);
                return;
            case 7:
                ms7Var.getClass();
                ms7Var.showDialog(new os8((e) ms7Var, 3, true));
                return;
            case 8:
                ms7Var.K0();
                return;
            case 9:
                is7[] is7VarArr2 = ms7Var.b;
                wd4 wd4Var = ms7Var.b0;
                md4[] md4VarArr = ms7Var.Z;
                if (ms7Var.getParentLayout() != null) {
                    bp6Var = null;
                    for (e eVar : ms7Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof bp6) {
                            bp6Var = (bp6) eVar;
                        }
                    }
                } else {
                    bp6Var = null;
                }
                if (bp6Var != null && bp6Var.d0() == ms7Var) {
                    z = true;
                } else {
                    z = false;
                }
                if (nd4.e(bp6Var) && !nd4.b(ms7Var)) {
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
                wd4Var.c(z2, z3, z4, nd4.l(ms7Var));
                if (!z && ms7Var.d0) {
                    wd4Var.b();
                }
                if (z && !ms7Var.d0) {
                    for (os7 os7Var : ms7Var.s0) {
                        if (os7Var != null) {
                            os7Var.h = false;
                        }
                    }
                }
                ms7Var.d0 = z;
                int i2 = 0;
                boolean z8 = false;
                while (i2 < md4VarArr.length) {
                    if (z2 && nd4.d(is7VarArr2[i2].g)) {
                        z5 = z7;
                    } else {
                        z5 = z6;
                    }
                    z8 |= z5;
                    if (z5) {
                        os7 h0 = ms7Var.h0(i2);
                        ?? r12 = is7VarArr2[i2].g;
                        if (h0 != null && r12 != 0) {
                            int paddingTop = r12.getPaddingTop();
                            int height = r12.getHeight() - r12.getPaddingBottom();
                            for (int i3 = z6; i3 < r12.getChildCount(); i3++) {
                                View childAt = r12.getChildAt(i3);
                                if ((childAt instanceof yb4) && childAt.getHeight() > 0) {
                                    yb4 yb4Var = (yb4) childAt;
                                    boolean z9 = z7;
                                    if (!yb4Var.P) {
                                        is7VarArr = is7VarArr2;
                                        if (((Math.min(height, childAt.getBottom()) - Math.max(paddingTop, childAt.getTop())) << 1) >= childAt.getHeight() && (ad = yb4Var.getAd()) != null && !ad.k) {
                                            ad.k = z9;
                                            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
                                            tL_messages_viewSponsoredMessage.random_id = ad.b.random_id;
                                            ConnectionsManager.getInstance(h0.a).sendRequest(tL_messages_viewSponsoredMessage, null);
                                        }
                                        is7VarArr2 = is7VarArr;
                                        z7 = true;
                                    }
                                }
                                is7VarArr = is7VarArr2;
                                is7VarArr2 = is7VarArr;
                                z7 = true;
                            }
                        }
                    }
                    ms7Var.f2(i2);
                    md4VarArr[i2].a.b(z5);
                    md4VarArr[i2].a.c();
                    i2++;
                    is7VarArr2 = is7VarArr2;
                    z6 = false;
                    z7 = true;
                }
                mr7 mr7Var = ms7Var.a0;
                if (!z8 && !z3) {
                    j = 400;
                } else {
                    j = 100;
                }
                am.g3(mr7Var, j);
                return;
            case 10:
                is7[] is7VarArr3 = ms7Var.b;
                if (ms7Var.w0) {
                    ms7Var.w0 = false;
                    ms7Var.a2(is7VarArr3[0]);
                    ms7Var.a2(is7VarArr3[1]);
                    return;
                }
                return;
            case 11:
                ms7Var.p1();
                return;
            case 12:
                ms7Var.n0(false);
                return;
            case 13:
                if (ms7Var.q0) {
                    ms7Var.q0 = false;
                    ms7Var.p0 = false;
                    ms7Var.a2(ms7Var.b[0]);
                    return;
                }
                return;
            case 14:
                ms7Var.getClass();
                ms7Var.presentFragment(new lt7(new fj4(ms7Var, (byte) 21)));
                return;
            case 15:
                ms7Var.m0(true);
                return;
            case 16:
                ms7Var.m0(false);
                return;
            case 17:
                is7[] is7VarArr4 = ms7Var.b;
                if (ms7Var.i0 != 0) {
                    ms7Var.i0 = (byte) 0;
                    ms7Var.a2(is7VarArr4[1]);
                    HashSet hashSet = ms7Var.n0;
                    if (hashSet != null) {
                        if (hashSet.equals(ms7Var.W1())) {
                            ms7Var.n0 = null;
                            return;
                        }
                        hs7 hs7Var = is7VarArr4[1].g;
                        if (hs7Var == null) {
                            ms7Var.n0 = null;
                            return;
                        }
                        hs7Var.animate().cancel();
                        hs7Var.animate().alpha(0.0f).setDuration(160L).setInterpolator(r63.g).withEndAction(new fk7(ms7Var, hs7Var, (byte) 11)).start();
                        return;
                    }
                    return;
                }
                return;
            default:
                ms7Var.I.setVisibility(8);
                return;
        }
    }
}
