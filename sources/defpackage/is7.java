package defpackage;

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class is7 implements Runnable {
    public final byte a;
    public final jt7 b;

    public is7(jt7 jt7Var, byte b) {
        this.a = b;
        this.b = jt7Var;
    }

    @Override
    public final void run() {
        ccd ccdVar;
        int i;
        wp6 wp6Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        long j;
        boolean z5;
        ft7[] ft7VarArr;
        kt7 ad;
        lt7[] lt7VarArr;
        byte b = this.a;
        boolean z6 = false;
        boolean z7 = true;
        jt7 jt7Var = this.b;
        switch (b) {
            case 0:
                jt7Var.y0();
                return;
            case 1:
                jt7Var.S = null;
                jt7Var.t1(2, true);
                return;
            case 2:
                LaunchActivity launchActivity = LaunchActivity.I1;
                if (launchActivity != null) {
                    ccdVar = launchActivity.g1;
                } else {
                    ccdVar = null;
                }
                if ((ccdVar == null || ccdVar.c <= 0) && jt7Var.P != (i = jt7Var.Q)) {
                    jt7Var.P = i;
                    jt7Var.a2(false);
                    return;
                }
                return;
            case 3:
                jt7Var.T1();
                return;
            case 4:
                jt7Var.m1();
                return;
            case 5:
                jt7Var.f2();
                jt7Var.W1(0);
                jt7Var.c2(0, true);
                jt7Var.E1(0);
                jt7Var.C1(0);
                return;
            case 6:
                jt7Var.f2();
                jt7Var.W1(1);
                jt7Var.c2(1, true);
                jt7Var.E1(1);
                jt7Var.C1(1);
                return;
            case 7:
                jt7Var.getClass();
                jt7Var.showDialog(new ot8((e) jt7Var, 3, true));
                return;
            case 8:
                jt7Var.K0();
                return;
            case 9:
                ft7[] ft7VarArr2 = jt7Var.b;
                ke4 ke4Var = jt7Var.b0;
                ae4[] ae4VarArr = jt7Var.Z;
                if (jt7Var.getParentLayout() != null) {
                    wp6Var = null;
                    for (e eVar : jt7Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof wp6) {
                            wp6Var = (wp6) eVar;
                        }
                    }
                } else {
                    wp6Var = null;
                }
                if (wp6Var != null && wp6Var.d0() == jt7Var) {
                    z = true;
                } else {
                    z = false;
                }
                if (be4.e(wp6Var) && !be4.b(jt7Var)) {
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
                ke4Var.c(z2, z3, z4, be4.l(jt7Var));
                if (!z && jt7Var.d0) {
                    ke4Var.b();
                }
                if (z && !jt7Var.d0) {
                    for (lt7 lt7Var : jt7Var.s0) {
                        if (lt7Var != null) {
                            lt7Var.h = false;
                        }
                    }
                }
                jt7Var.d0 = z;
                int i2 = 0;
                boolean z8 = false;
                while (i2 < ae4VarArr.length) {
                    if (z2 && be4.d(ft7VarArr2[i2].g)) {
                        z5 = z7;
                    } else {
                        z5 = z6;
                    }
                    z8 |= z5;
                    if (z5) {
                        lt7 h0 = jt7Var.h0(i2);
                        ?? r12 = ft7VarArr2[i2].g;
                        if (h0 != null && r12 != 0) {
                            int paddingTop = r12.getPaddingTop();
                            int height = r12.getHeight() - r12.getPaddingBottom();
                            for (int i3 = z6; i3 < r12.getChildCount(); i3++) {
                                View childAt = r12.getChildAt(i3);
                                if ((childAt instanceof mc4) && childAt.getHeight() > 0) {
                                    mc4 mc4Var = (mc4) childAt;
                                    boolean z9 = z7;
                                    if (!mc4Var.P) {
                                        ft7VarArr = ft7VarArr2;
                                        if (((Math.min(height, childAt.getBottom()) - Math.max(paddingTop, childAt.getTop())) << 1) >= childAt.getHeight() && (ad = mc4Var.getAd()) != null && !ad.k) {
                                            ad.k = z9;
                                            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
                                            tL_messages_viewSponsoredMessage.random_id = ad.b.random_id;
                                            ConnectionsManager.getInstance(h0.a).sendRequest(tL_messages_viewSponsoredMessage, null);
                                        }
                                        ft7VarArr2 = ft7VarArr;
                                        z7 = true;
                                    }
                                }
                                ft7VarArr = ft7VarArr2;
                                ft7VarArr2 = ft7VarArr;
                                z7 = true;
                            }
                        }
                    }
                    jt7Var.e2(i2);
                    ae4VarArr[i2].a.b(z5);
                    ae4VarArr[i2].a.c();
                    i2++;
                    ft7VarArr2 = ft7VarArr2;
                    z6 = false;
                    z7 = true;
                }
                is7 is7Var = jt7Var.a0;
                if (!z8 && !z3) {
                    j = 400;
                } else {
                    j = 100;
                }
                bm.g3(is7Var, j);
                return;
            case 10:
                ft7[] ft7VarArr3 = jt7Var.b;
                if (jt7Var.w0) {
                    jt7Var.w0 = false;
                    jt7Var.Z1(ft7VarArr3[0]);
                    jt7Var.Z1(ft7VarArr3[1]);
                    return;
                }
                return;
            case 11:
                jt7Var.o1();
                return;
            case 12:
                jt7Var.n0(false);
                return;
            case 13:
                if (jt7Var.q0) {
                    jt7Var.q0 = false;
                    jt7Var.p0 = false;
                    jt7Var.Z1(jt7Var.b[0]);
                    return;
                }
                return;
            case 14:
                jt7Var.getClass();
                jt7Var.presentFragment(new iu7(new vl4(jt7Var, (byte) 20)));
                return;
            case 15:
                jt7Var.m0(true);
                return;
            case 16:
                jt7Var.m0(false);
                return;
            case 17:
                ft7[] ft7VarArr4 = jt7Var.b;
                if (jt7Var.i0 != 0) {
                    jt7Var.i0 = (byte) 0;
                    jt7Var.Z1(ft7VarArr4[1]);
                    HashSet hashSet = jt7Var.n0;
                    if (hashSet != null) {
                        if (hashSet.equals(jt7Var.V1())) {
                            jt7Var.n0 = null;
                            return;
                        }
                        et7 et7Var = ft7VarArr4[1].g;
                        if (et7Var == null) {
                            jt7Var.n0 = null;
                            return;
                        }
                        et7Var.animate().cancel();
                        et7Var.animate().alpha(0.0f).setDuration(160L).setInterpolator(f73.g).withEndAction(new cl7(jt7Var, et7Var, (byte) 10)).start();
                        return;
                    }
                    return;
                }
                return;
            default:
                jt7Var.I.setVisibility(8);
                return;
        }
    }
}
