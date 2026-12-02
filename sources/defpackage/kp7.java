package defpackage;

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class kp7 implements Runnable {
    public final byte a;
    public final hq7 b;

    public kp7(hq7 hq7Var, byte b) {
        this.a = b;
        this.b = hq7Var;
    }

    @Override
    public final void run() {
        d7d d7dVar;
        int i;
        lm6 lm6Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        long j;
        boolean z5;
        eq7[] eq7VarArr;
        iq7 ad;
        jq7[] jq7VarArr;
        byte b = this.a;
        boolean z6 = false;
        hq7 hq7Var = this.b;
        switch (b) {
            case 0:
                hq7Var.n0();
                return;
            case 1:
                hq7Var.S = null;
                hq7Var.R0(2, true);
                return;
            case 2:
                LaunchActivity launchActivity = LaunchActivity.H1;
                if (launchActivity != null) {
                    d7dVar = launchActivity.g1;
                } else {
                    d7dVar = null;
                }
                if ((d7dVar == null || d7dVar.c <= 0) && hq7Var.P != (i = hq7Var.Q)) {
                    hq7Var.P = i;
                    hq7Var.r1(false);
                    return;
                }
                return;
            case 3:
                hq7Var.N0();
                return;
            case 4:
                hq7Var.w1();
                hq7Var.o1(0);
                hq7Var.t1(0, true);
                hq7Var.a1(0);
                hq7Var.Y0(0);
                return;
            case 5:
                hq7Var.w1();
                hq7Var.o1(1);
                hq7Var.t1(1, true);
                hq7Var.a1(1);
                hq7Var.Y0(1);
                return;
            case 6:
                hq7Var.getClass();
                hq7Var.showDialog(new op8((e) hq7Var, 3, true));
                return;
            case 7:
                eq7[] eq7VarArr2 = hq7Var.b;
                kc4 kc4Var = hq7Var.b0;
                ac4[] ac4VarArr = hq7Var.Z;
                if (hq7Var.getParentLayout() != null) {
                    lm6Var = null;
                    for (e eVar : hq7Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof lm6) {
                            lm6Var = (lm6) eVar;
                        }
                    }
                } else {
                    lm6Var = null;
                }
                if (lm6Var != null && lm6Var.c0() == hq7Var) {
                    z = true;
                } else {
                    z = false;
                }
                if (bc4.e(lm6Var) && !bc4.b(hq7Var)) {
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
                kc4Var.c(z2, z3, z4, bc4.l(hq7Var));
                if (!z && hq7Var.d0) {
                    kc4Var.b();
                }
                if (z && !hq7Var.d0) {
                    for (jq7 jq7Var : hq7Var.f0) {
                        if (jq7Var != null) {
                            jq7Var.h = false;
                        }
                    }
                }
                hq7Var.d0 = z;
                int i2 = 0;
                boolean z7 = false;
                while (i2 < ac4VarArr.length) {
                    if (z2 && bc4.d(eq7VarArr2[i2].g)) {
                        z5 = true;
                    } else {
                        z5 = z6;
                    }
                    z7 |= z5;
                    if (z5) {
                        jq7 f0 = hq7Var.f0(i2);
                        ?? r12 = eq7VarArr2[i2].g;
                        if (f0 != null && r12 != 0) {
                            int paddingTop = r12.getPaddingTop();
                            int height = r12.getHeight() - r12.getPaddingBottom();
                            for (int i3 = z6; i3 < r12.getChildCount(); i3++) {
                                View childAt = r12.getChildAt(i3);
                                if ((childAt instanceof xa4) && childAt.getHeight() > 0) {
                                    xa4 xa4Var = (xa4) childAt;
                                    if (!xa4Var.P) {
                                        eq7VarArr = eq7VarArr2;
                                        if (((Math.min(height, childAt.getBottom()) - Math.max(paddingTop, childAt.getTop())) << 1) >= childAt.getHeight() && (ad = xa4Var.getAd()) != null && !ad.k) {
                                            ad.k = true;
                                            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
                                            tL_messages_viewSponsoredMessage.random_id = ad.b.random_id;
                                            ConnectionsManager.getInstance(f0.a).sendRequest(tL_messages_viewSponsoredMessage, null);
                                        }
                                        eq7VarArr2 = eq7VarArr;
                                    }
                                }
                                eq7VarArr = eq7VarArr2;
                                eq7VarArr2 = eq7VarArr;
                            }
                        }
                    }
                    hq7Var.v1(i2);
                    ac4VarArr[i2].a.b(z5);
                    ac4VarArr[i2].a.c();
                    i2++;
                    eq7VarArr2 = eq7VarArr2;
                    z6 = false;
                }
                kp7 kp7Var = hq7Var.a0;
                if (!z7 && !z3) {
                    j = 400;
                } else {
                    j = 100;
                }
                gl.e3(kp7Var, j);
                return;
            default:
                hq7Var.I.setVisibility(8);
                return;
        }
    }
}
