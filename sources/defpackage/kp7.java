package defpackage;

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class kp7 implements Runnable {
    public final byte a;
    public final gq7 b;

    public kp7(gq7 gq7Var, byte b) {
        this.a = b;
        this.b = gq7Var;
    }

    @Override
    public final void run() {
        c7d c7dVar;
        int i;
        mm6 mm6Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        long j;
        boolean z5;
        dq7[] dq7VarArr;
        hq7 ad;
        iq7[] iq7VarArr;
        byte b = this.a;
        boolean z6 = false;
        boolean z7 = true;
        gq7 gq7Var = this.b;
        switch (b) {
            case 0:
                gq7Var.R = null;
                gq7Var.K0(2, true);
                return;
            case 1:
                LaunchActivity launchActivity = LaunchActivity.H1;
                if (launchActivity != null) {
                    c7dVar = launchActivity.g1;
                } else {
                    c7dVar = null;
                }
                if ((c7dVar == null || c7dVar.c <= 0) && gq7Var.O != (i = gq7Var.P)) {
                    gq7Var.O = i;
                    gq7Var.d1(false);
                    return;
                }
                return;
            case 2:
                dq7[] dq7VarArr2 = gq7Var.b;
                lc4 lc4Var = gq7Var.a0;
                bc4[] bc4VarArr = gq7Var.Y;
                if (gq7Var.getParentLayout() != null) {
                    mm6Var = null;
                    for (e eVar : gq7Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof mm6) {
                            mm6Var = (mm6) eVar;
                        }
                    }
                } else {
                    mm6Var = null;
                }
                if (mm6Var != null && mm6Var.b0() == gq7Var) {
                    z = true;
                } else {
                    z = false;
                }
                if (cc4.e(mm6Var) && !cc4.b(gq7Var)) {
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
                lc4Var.c(z2, z3, z4, cc4.l(gq7Var));
                if (!z && gq7Var.c0) {
                    lc4Var.b();
                }
                if (z && !gq7Var.c0) {
                    for (iq7 iq7Var : gq7Var.d0) {
                        if (iq7Var != null) {
                            iq7Var.h = false;
                        }
                    }
                }
                gq7Var.c0 = z;
                int i2 = 0;
                boolean z8 = false;
                while (i2 < bc4VarArr.length) {
                    if (z2 && cc4.d(dq7VarArr2[i2].f)) {
                        z5 = z7;
                    } else {
                        z5 = z6;
                    }
                    z8 |= z5;
                    if (z5) {
                        iq7 e0 = gq7Var.e0(i2);
                        ?? r12 = dq7VarArr2[i2].f;
                        if (e0 != null && r12 != 0) {
                            int paddingTop = r12.getPaddingTop();
                            int height = r12.getHeight() - r12.getPaddingBottom();
                            for (int i3 = z6; i3 < r12.getChildCount(); i3++) {
                                View childAt = r12.getChildAt(i3);
                                if ((childAt instanceof ya4) && childAt.getHeight() > 0) {
                                    ya4 ya4Var = (ya4) childAt;
                                    boolean z9 = z7;
                                    if (!ya4Var.P) {
                                        dq7VarArr = dq7VarArr2;
                                        if (((Math.min(height, childAt.getBottom()) - Math.max(paddingTop, childAt.getTop())) << 1) >= childAt.getHeight() && (ad = ya4Var.getAd()) != null && !ad.k) {
                                            ad.k = z9;
                                            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
                                            tL_messages_viewSponsoredMessage.random_id = ad.b.random_id;
                                            ConnectionsManager.getInstance(e0.a).sendRequest(tL_messages_viewSponsoredMessage, null);
                                        }
                                        dq7VarArr2 = dq7VarArr;
                                        z7 = true;
                                    }
                                }
                                dq7VarArr = dq7VarArr2;
                                dq7VarArr2 = dq7VarArr;
                                z7 = true;
                            }
                        }
                    }
                    gq7Var.f1(i2);
                    bc4VarArr[i2].a.b(z5);
                    bc4VarArr[i2].a.c();
                    i2++;
                    dq7VarArr2 = dq7VarArr2;
                    z6 = false;
                    z7 = true;
                }
                kp7 kp7Var = gq7Var.Z;
                if (!z8 && !z3) {
                    j = 400;
                } else {
                    j = 100;
                }
                gl.e3(kp7Var, j);
                return;
            case 3:
                gq7Var.G0();
                return;
            case 4:
                gq7Var.H.setVisibility(8);
                return;
            case 5:
                gq7Var.getClass();
                gq7Var.showDialog(new np8((e) gq7Var, 3, true));
                return;
            default:
                gq7Var.k0();
                return;
        }
    }
}
