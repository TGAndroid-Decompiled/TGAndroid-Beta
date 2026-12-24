package defpackage;

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class ab6 implements Runnable {
    public final byte a;
    public final qb6 b;

    public ab6(qb6 qb6Var, byte b) {
        this.a = b;
        this.b = qb6Var;
    }

    @Override
    public final void run() {
        String G;
        byte b = this.a;
        qb6 qb6Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.R() != null) {
                    ?? obj = new Object();
                    obj.a = true;
                    qb6Var.B2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), obj);
                    return;
                }
                return;
            case 1:
                qb6Var.o2.h(qb6Var.S1, false);
                qb6Var.g1();
                return;
            case 2:
                HashSet hashSet = qb6Var.p2;
                j41 Y = j41.Y();
                if (Y != null) {
                    if (hashSet.size() == 1) {
                        G = wi6.a0(null, null, 2131748815, yx2.p((TLRPC.User) hashSet.iterator().next()));
                    } else {
                        G = wi6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size()));
                    }
                    o40.w(G, Y, 2131624345, 36);
                    return;
                }
                return;
            case 3:
                l61 l61Var = qb6Var.J2;
                TLRPC.ChatFull N0 = pk7.u1(qb6Var.a).N0(-qb6Var.R1);
                l61Var.c(Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0), false);
                return;
            default:
                if (bf2.N(qb6Var.a1())) {
                    if (qb6Var.v2.getParent() != null) {
                        ((ViewGroup) qb6Var.v2.getParent()).removeView(qb6Var.v2);
                    }
                    wb wbVar = qb6Var.C2;
                    if (wbVar != null && wbVar.getParent() != null) {
                        ((ViewGroup) qb6Var.C2.getParent()).removeView(qb6Var.C2);
                    }
                    qb6Var.j1.setPadding(0, 0, 0, 0);
                    return;
                }
                return;
        }
    }
}
