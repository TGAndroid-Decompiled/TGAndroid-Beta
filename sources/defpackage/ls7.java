package defpackage;

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class ls7 implements Runnable {
    public final byte a;
    public final mt7 b;

    public ls7(mt7 mt7Var, byte b) {
        this.a = b;
        this.b = mt7Var;
    }

    @Override
    public final void run() {
        lcd lcdVar;
        int i;
        yp6 yp6Var;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        long j;
        boolean z5;
        it7[] it7VarArr;
        nt7 ad;
        ot7[] ot7VarArr;
        byte b = this.a;
        boolean z6 = false;
        boolean z7 = true;
        mt7 mt7Var = this.b;
        switch (b) {
            case 0:
                mt7Var.y0();
                return;
            case 1:
                mt7Var.S = null;
                mt7Var.t1(2, true);
                return;
            case 2:
                LaunchActivity launchActivity = LaunchActivity.I1;
                if (launchActivity != null) {
                    lcdVar = launchActivity.g1;
                } else {
                    lcdVar = null;
                }
                if ((lcdVar == null || lcdVar.c <= 0) && mt7Var.P != (i = mt7Var.Q)) {
                    mt7Var.P = i;
                    mt7Var.a2(false);
                    return;
                }
                return;
            case 3:
                mt7Var.T1();
                return;
            case 4:
                mt7Var.m1();
                return;
            case 5:
                mt7Var.f2();
                mt7Var.W1(0);
                mt7Var.c2(0, true);
                mt7Var.E1(0);
                mt7Var.C1(0);
                return;
            case 6:
                mt7Var.f2();
                mt7Var.W1(1);
                mt7Var.c2(1, true);
                mt7Var.E1(1);
                mt7Var.C1(1);
                return;
            case 7:
                mt7Var.getClass();
                mt7Var.showDialog(new rt8((e) mt7Var, 3, true));
                return;
            case 8:
                mt7Var.K0();
                return;
            case 9:
                it7[] it7VarArr2 = mt7Var.b;
                me4 me4Var = mt7Var.b0;
                ce4[] ce4VarArr = mt7Var.Z;
                if (mt7Var.getParentLayout() != null) {
                    yp6Var = null;
                    for (e eVar : mt7Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof yp6) {
                            yp6Var = (yp6) eVar;
                        }
                    }
                } else {
                    yp6Var = null;
                }
                if (yp6Var != null && yp6Var.d0() == mt7Var) {
                    z = true;
                } else {
                    z = false;
                }
                if (de4.e(yp6Var) && !de4.b(mt7Var)) {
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
                me4Var.c(z2, z3, z4, de4.l(mt7Var));
                if (!z && mt7Var.d0) {
                    me4Var.b();
                }
                if (z && !mt7Var.d0) {
                    for (ot7 ot7Var : mt7Var.s0) {
                        if (ot7Var != null) {
                            ot7Var.h = false;
                        }
                    }
                }
                mt7Var.d0 = z;
                int i2 = 0;
                boolean z8 = false;
                while (i2 < ce4VarArr.length) {
                    if (z2 && de4.d(it7VarArr2[i2].g)) {
                        z5 = z7;
                    } else {
                        z5 = z6;
                    }
                    z8 |= z5;
                    if (z5) {
                        ot7 h0 = mt7Var.h0(i2);
                        ?? r12 = it7VarArr2[i2].g;
                        if (h0 != null && r12 != 0) {
                            int paddingTop = r12.getPaddingTop();
                            int height = r12.getHeight() - r12.getPaddingBottom();
                            for (int i3 = z6; i3 < r12.getChildCount(); i3++) {
                                View childAt = r12.getChildAt(i3);
                                if ((childAt instanceof oc4) && childAt.getHeight() > 0) {
                                    oc4 oc4Var = (oc4) childAt;
                                    boolean z9 = z7;
                                    if (!oc4Var.P) {
                                        it7VarArr = it7VarArr2;
                                        if (((Math.min(height, childAt.getBottom()) - Math.max(paddingTop, childAt.getTop())) << 1) >= childAt.getHeight() && (ad = oc4Var.getAd()) != null && !ad.k) {
                                            ad.k = z9;
                                            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
                                            tL_messages_viewSponsoredMessage.random_id = ad.b.random_id;
                                            ConnectionsManager.getInstance(h0.a).sendRequest(tL_messages_viewSponsoredMessage, null);
                                        }
                                        it7VarArr2 = it7VarArr;
                                        z7 = true;
                                    }
                                }
                                it7VarArr = it7VarArr2;
                                it7VarArr2 = it7VarArr;
                                z7 = true;
                            }
                        }
                    }
                    mt7Var.e2(i2);
                    ce4VarArr[i2].a.b(z5);
                    ce4VarArr[i2].a.c();
                    i2++;
                    it7VarArr2 = it7VarArr2;
                    z6 = false;
                    z7 = true;
                }
                ls7 ls7Var = mt7Var.a0;
                if (!z8 && !z3) {
                    j = 400;
                } else {
                    j = 100;
                }
                bm.g3(ls7Var, j);
                return;
            case 10:
                it7[] it7VarArr3 = mt7Var.b;
                if (mt7Var.w0) {
                    mt7Var.w0 = false;
                    mt7Var.Z1(it7VarArr3[0]);
                    mt7Var.Z1(it7VarArr3[1]);
                    return;
                }
                return;
            case 11:
                mt7Var.o1();
                return;
            case 12:
                mt7Var.n0(false);
                return;
            case 13:
                if (mt7Var.q0) {
                    mt7Var.q0 = false;
                    mt7Var.p0 = false;
                    mt7Var.Z1(mt7Var.b[0]);
                    return;
                }
                return;
            case 14:
                mt7Var.getClass();
                mt7Var.presentFragment(new lu7(new xl4(mt7Var, (byte) 20)));
                return;
            case 15:
                mt7Var.m0(true);
                return;
            case 16:
                mt7Var.m0(false);
                return;
            case 17:
                it7[] it7VarArr4 = mt7Var.b;
                if (mt7Var.i0 != 0) {
                    mt7Var.i0 = (byte) 0;
                    mt7Var.Z1(it7VarArr4[1]);
                    HashSet hashSet = mt7Var.n0;
                    if (hashSet != null) {
                        if (hashSet.equals(mt7Var.V1())) {
                            mt7Var.n0 = null;
                            return;
                        }
                        ht7 ht7Var = it7VarArr4[1].g;
                        if (ht7Var == null) {
                            mt7Var.n0 = null;
                            return;
                        }
                        ht7Var.animate().cancel();
                        ht7Var.animate().alpha(0.0f).setDuration(160L).setInterpolator(f73.g).withEndAction(new fl7(mt7Var, ht7Var, (byte) 11)).start();
                        return;
                    }
                    return;
                }
                return;
            default:
                mt7Var.I.setVisibility(8);
                return;
        }
    }
}
