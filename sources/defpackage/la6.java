package defpackage;

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class la6 implements Runnable {
    public final byte a;
    public final bb6 b;

    public la6(bb6 bb6Var, byte b) {
        this.a = b;
        this.b = bb6Var;
    }

    @Override
    public final void run() {
        String G;
        byte b = this.a;
        bb6 bb6Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.Q() != null) {
                    ?? obj = new Object();
                    obj.a = true;
                    bb6Var.B2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), obj);
                    return;
                }
                return;
            case 1:
                bb6Var.o2.h(bb6Var.S1, false);
                bb6Var.f1();
                return;
            case 2:
                HashSet hashSet = bb6Var.p2;
                m41 Y = m41.Y();
                if (Y != null) {
                    if (hashSet.size() == 1) {
                        G = hi6.a0(null, null, 2131748864, by2.p((TLRPC.User) hashSet.iterator().next()));
                    } else {
                        G = hi6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size()));
                    }
                    o40.w(G, Y, 2131624344, 36);
                    return;
                }
                return;
            case 3:
                o61 o61Var = bb6Var.J2;
                TLRPC.ChatFull N0 = lj7.s1(bb6Var.a).N0(-bb6Var.R1);
                o61Var.c(Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0), false);
                return;
            default:
                if (bf2.N(bb6Var.Z0())) {
                    if (bb6Var.v2.getParent() != null) {
                        ((ViewGroup) bb6Var.v2.getParent()).removeView(bb6Var.v2);
                    }
                    wb wbVar = bb6Var.C2;
                    if (wbVar != null && wbVar.getParent() != null) {
                        ((ViewGroup) bb6Var.C2.getParent()).removeView(bb6Var.C2);
                    }
                    bb6Var.j1.setPadding(0, 0, 0, 0);
                    return;
                }
                return;
        }
    }
}
