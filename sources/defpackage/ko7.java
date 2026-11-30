package defpackage;

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class ko7 implements Runnable {
    public final byte a;
    public final ep7 b;

    public ko7(ep7 ep7Var, byte b) {
        this.a = b;
        this.b = ep7Var;
    }

    @Override
    public final void run() {
        y5d y5dVar;
        int i;
        ol6 ol6Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        long j;
        boolean z5;
        bp7[] bp7VarArr;
        fp7 ad;
        gp7[] gp7VarArr;
        byte b = this.a;
        boolean z6 = false;
        boolean z7 = true;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                ep7Var.R = null;
                ep7Var.I0(2, true);
                return;
            case 1:
                LaunchActivity launchActivity = LaunchActivity.H1;
                if (launchActivity != null) {
                    y5dVar = launchActivity.g1;
                } else {
                    y5dVar = null;
                }
                if ((y5dVar == null || y5dVar.c <= 0) && ep7Var.O != (i = ep7Var.P)) {
                    ep7Var.O = i;
                    ep7Var.b1(false);
                    return;
                }
                return;
            case 2:
                bp7[] bp7VarArr2 = ep7Var.b;
                pb4 pb4Var = ep7Var.a0;
                fb4[] fb4VarArr = ep7Var.Y;
                if (ep7Var.getParentLayout() != null) {
                    ol6Var = null;
                    for (e eVar : ep7Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof ol6) {
                            ol6Var = (ol6) eVar;
                        }
                    }
                } else {
                    ol6Var = null;
                }
                if (ol6Var != null && ol6Var.b0() == ep7Var) {
                    z = true;
                } else {
                    z = false;
                }
                if (gb4.e(ol6Var) && !gb4.b(ep7Var)) {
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
                pb4Var.c(z2, z3, z4, gb4.l(ep7Var));
                if (!z && ep7Var.c0) {
                    pb4Var.b();
                }
                if (z && !ep7Var.c0) {
                    for (gp7 gp7Var : ep7Var.d0) {
                        if (gp7Var != null) {
                            gp7Var.h = false;
                        }
                    }
                }
                ep7Var.c0 = z;
                int i2 = 0;
                boolean z8 = false;
                while (i2 < fb4VarArr.length) {
                    if (z2 && gb4.d(bp7VarArr2[i2].f)) {
                        z5 = z7;
                    } else {
                        z5 = z6;
                    }
                    z8 |= z5;
                    if (z5) {
                        gp7 e0 = ep7Var.e0(i2);
                        ?? r12 = bp7VarArr2[i2].f;
                        if (e0 != null && r12 != 0) {
                            int paddingTop = r12.getPaddingTop();
                            int height = r12.getHeight() - r12.getPaddingBottom();
                            for (int i3 = z6; i3 < r12.getChildCount(); i3++) {
                                View childAt = r12.getChildAt(i3);
                                if ((childAt instanceof ca4) && childAt.getHeight() > 0) {
                                    ca4 ca4Var = (ca4) childAt;
                                    boolean z9 = z7;
                                    if (!ca4Var.P) {
                                        bp7VarArr = bp7VarArr2;
                                        if (((Math.min(height, childAt.getBottom()) - Math.max(paddingTop, childAt.getTop())) << 1) >= childAt.getHeight() && (ad = ca4Var.getAd()) != null && !ad.k) {
                                            ad.k = z9;
                                            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
                                            tL_messages_viewSponsoredMessage.random_id = ad.b.random_id;
                                            ConnectionsManager.getInstance(e0.a).sendRequest(tL_messages_viewSponsoredMessage, null);
                                        }
                                        bp7VarArr2 = bp7VarArr;
                                        z7 = true;
                                    }
                                }
                                bp7VarArr = bp7VarArr2;
                                bp7VarArr2 = bp7VarArr;
                                z7 = true;
                            }
                        }
                    }
                    ep7Var.d1(i2);
                    fb4VarArr[i2].a.b(z5);
                    fb4VarArr[i2].a.c();
                    i2++;
                    bp7VarArr2 = bp7VarArr2;
                    z6 = false;
                    z7 = true;
                }
                ko7 ko7Var = ep7Var.Z;
                if (!z8 && !z3) {
                    j = 400;
                } else {
                    j = 100;
                }
                hl.e3(ko7Var, j);
                return;
            case 3:
                ep7Var.E0();
                return;
            case 4:
                ep7Var.H.setVisibility(8);
                return;
            case 5:
                ep7Var.getClass();
                ep7Var.showDialog(new io8((e) ep7Var, 3, true));
                return;
            default:
                ep7Var.k0();
                return;
        }
    }
}
