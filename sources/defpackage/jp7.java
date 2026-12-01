package defpackage;

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class jp7 implements Runnable {
    public final byte a;
    public final dq7 b;

    public jp7(dq7 dq7Var, byte b) {
        this.a = b;
        this.b = dq7Var;
    }

    @Override
    public final void run() {
        z6d z6dVar;
        int i;
        lm6 lm6Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        long j;
        boolean z5;
        aq7[] aq7VarArr;
        eq7 ad;
        fq7[] fq7VarArr;
        byte b = this.a;
        boolean z6 = false;
        boolean z7 = true;
        dq7 dq7Var = this.b;
        switch (b) {
            case 0:
                dq7Var.R = null;
                dq7Var.I0(2, true);
                return;
            case 1:
                LaunchActivity launchActivity = LaunchActivity.H1;
                if (launchActivity != null) {
                    z6dVar = launchActivity.g1;
                } else {
                    z6dVar = null;
                }
                if ((z6dVar == null || z6dVar.c <= 0) && dq7Var.O != (i = dq7Var.P)) {
                    dq7Var.O = i;
                    dq7Var.b1(false);
                    return;
                }
                return;
            case 2:
                aq7[] aq7VarArr2 = dq7Var.b;
                kc4 kc4Var = dq7Var.a0;
                ac4[] ac4VarArr = dq7Var.Y;
                if (dq7Var.getParentLayout() != null) {
                    lm6Var = null;
                    for (e eVar : dq7Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof lm6) {
                            lm6Var = (lm6) eVar;
                        }
                    }
                } else {
                    lm6Var = null;
                }
                if (lm6Var != null && lm6Var.b0() == dq7Var) {
                    z = true;
                } else {
                    z = false;
                }
                if (bc4.e(lm6Var) && !bc4.b(dq7Var)) {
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
                kc4Var.c(z2, z3, z4, bc4.l(dq7Var));
                if (!z && dq7Var.c0) {
                    kc4Var.b();
                }
                if (z && !dq7Var.c0) {
                    for (fq7 fq7Var : dq7Var.d0) {
                        if (fq7Var != null) {
                            fq7Var.h = false;
                        }
                    }
                }
                dq7Var.c0 = z;
                int i2 = 0;
                boolean z8 = false;
                while (i2 < ac4VarArr.length) {
                    if (z2 && bc4.d(aq7VarArr2[i2].f)) {
                        z5 = z7;
                    } else {
                        z5 = z6;
                    }
                    z8 |= z5;
                    if (z5) {
                        fq7 e0 = dq7Var.e0(i2);
                        ?? r12 = aq7VarArr2[i2].f;
                        if (e0 != null && r12 != 0) {
                            int paddingTop = r12.getPaddingTop();
                            int height = r12.getHeight() - r12.getPaddingBottom();
                            for (int i3 = z6; i3 < r12.getChildCount(); i3++) {
                                View childAt = r12.getChildAt(i3);
                                if ((childAt instanceof xa4) && childAt.getHeight() > 0) {
                                    xa4 xa4Var = (xa4) childAt;
                                    boolean z9 = z7;
                                    if (!xa4Var.P) {
                                        aq7VarArr = aq7VarArr2;
                                        if (((Math.min(height, childAt.getBottom()) - Math.max(paddingTop, childAt.getTop())) << 1) >= childAt.getHeight() && (ad = xa4Var.getAd()) != null && !ad.k) {
                                            ad.k = z9;
                                            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
                                            tL_messages_viewSponsoredMessage.random_id = ad.b.random_id;
                                            ConnectionsManager.getInstance(e0.a).sendRequest(tL_messages_viewSponsoredMessage, null);
                                        }
                                        aq7VarArr2 = aq7VarArr;
                                        z7 = true;
                                    }
                                }
                                aq7VarArr = aq7VarArr2;
                                aq7VarArr2 = aq7VarArr;
                                z7 = true;
                            }
                        }
                    }
                    dq7Var.d1(i2);
                    ac4VarArr[i2].a.b(z5);
                    ac4VarArr[i2].a.c();
                    i2++;
                    aq7VarArr2 = aq7VarArr2;
                    z6 = false;
                    z7 = true;
                }
                jp7 jp7Var = dq7Var.Z;
                if (!z8 && !z3) {
                    j = 400;
                } else {
                    j = 100;
                }
                gl.e3(jp7Var, j);
                return;
            case 3:
                dq7Var.E0();
                return;
            case 4:
                dq7Var.H.setVisibility(8);
                return;
            case 5:
                dq7Var.getClass();
                dq7Var.showDialog(new kp8((e) dq7Var, 3, true));
                return;
            default:
                dq7Var.k0();
                return;
        }
    }
}
