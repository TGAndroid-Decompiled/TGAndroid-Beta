package defpackage;

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class aq7 implements Runnable {
    public final byte a;
    public final xq7 b;

    public aq7(xq7 xq7Var, byte b) {
        this.a = b;
        this.b = xq7Var;
    }

    @Override
    public final void run() {
        b8d b8dVar;
        int i;
        gn6 gn6Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        long j;
        boolean z5;
        uq7[] uq7VarArr;
        yq7 ad;
        zq7[] zq7VarArr;
        byte b = this.a;
        boolean z6 = false;
        xq7 xq7Var = this.b;
        switch (b) {
            case 0:
                xq7Var.n0();
                return;
            case 1:
                xq7Var.S = null;
                xq7Var.S0(2, true);
                return;
            case 2:
                LaunchActivity launchActivity = LaunchActivity.H1;
                if (launchActivity != null) {
                    b8dVar = launchActivity.g1;
                } else {
                    b8dVar = null;
                }
                if ((b8dVar == null || b8dVar.c <= 0) && xq7Var.P != (i = xq7Var.Q)) {
                    xq7Var.P = i;
                    xq7Var.s1(false);
                    return;
                }
                return;
            case 3:
                xq7Var.O0();
                return;
            case 4:
                xq7Var.x1();
                xq7Var.p1(0);
                xq7Var.u1(0, true);
                xq7Var.b1(0);
                xq7Var.Z0(0);
                return;
            case 5:
                xq7Var.x1();
                xq7Var.p1(1);
                xq7Var.u1(1, true);
                xq7Var.b1(1);
                xq7Var.Z0(1);
                return;
            case 6:
                xq7Var.getClass();
                xq7Var.showDialog(new dq8((e) xq7Var, 3, true));
                return;
            case 7:
                uq7[] uq7VarArr2 = xq7Var.b;
                gd4 gd4Var = xq7Var.b0;
                vc4[] vc4VarArr = xq7Var.Z;
                if (xq7Var.getParentLayout() != null) {
                    gn6Var = null;
                    for (e eVar : xq7Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof gn6) {
                            gn6Var = (gn6) eVar;
                        }
                    }
                } else {
                    gn6Var = null;
                }
                if (gn6Var != null && gn6Var.c0() == xq7Var) {
                    z = true;
                } else {
                    z = false;
                }
                if (wc4.e(gn6Var) && !wc4.b(xq7Var)) {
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
                gd4Var.c(z2, z3, z4, wc4.l(xq7Var));
                if (!z && xq7Var.d0) {
                    gd4Var.b();
                }
                if (z && !xq7Var.d0) {
                    for (zq7 zq7Var : xq7Var.f0) {
                        if (zq7Var != null) {
                            zq7Var.h = false;
                        }
                    }
                }
                xq7Var.d0 = z;
                int i2 = 0;
                boolean z7 = false;
                while (i2 < vc4VarArr.length) {
                    if (z2 && wc4.d(uq7VarArr2[i2].g)) {
                        z5 = true;
                    } else {
                        z5 = z6;
                    }
                    z7 |= z5;
                    if (z5) {
                        zq7 f0 = xq7Var.f0(i2);
                        ?? r12 = uq7VarArr2[i2].g;
                        if (f0 != null && r12 != 0) {
                            int paddingTop = r12.getPaddingTop();
                            int height = r12.getHeight() - r12.getPaddingBottom();
                            for (int i3 = z6; i3 < r12.getChildCount(); i3++) {
                                View childAt = r12.getChildAt(i3);
                                if ((childAt instanceof sb4) && childAt.getHeight() > 0) {
                                    sb4 sb4Var = (sb4) childAt;
                                    if (!sb4Var.P) {
                                        uq7VarArr = uq7VarArr2;
                                        if (((Math.min(height, childAt.getBottom()) - Math.max(paddingTop, childAt.getTop())) << 1) >= childAt.getHeight() && (ad = sb4Var.getAd()) != null && !ad.k) {
                                            ad.k = true;
                                            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
                                            tL_messages_viewSponsoredMessage.random_id = ad.b.random_id;
                                            ConnectionsManager.getInstance(f0.a).sendRequest(tL_messages_viewSponsoredMessage, null);
                                        }
                                        uq7VarArr2 = uq7VarArr;
                                    }
                                }
                                uq7VarArr = uq7VarArr2;
                                uq7VarArr2 = uq7VarArr;
                            }
                        }
                    }
                    xq7Var.w1(i2);
                    vc4VarArr[i2].a.b(z5);
                    vc4VarArr[i2].a.c();
                    i2++;
                    uq7VarArr2 = uq7VarArr2;
                    z6 = false;
                }
                aq7 aq7Var = xq7Var.a0;
                if (!z7 && !z3) {
                    j = 400;
                } else {
                    j = 100;
                }
                pl.f3(aq7Var, j);
                return;
            default:
                xq7Var.I.setVisibility(8);
                return;
        }
    }
}
