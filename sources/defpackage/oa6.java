package defpackage;

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class oa6 implements Runnable {
    public final byte a;
    public final eb6 b;

    public oa6(eb6 eb6Var, byte b) {
        this.a = b;
        this.b = eb6Var;
    }

    @Override
    public final void run() {
        String G;
        byte b = this.a;
        eb6 eb6Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.Q() != null) {
                    ?? obj = new Object();
                    obj.a = true;
                    eb6Var.B2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), obj);
                    return;
                }
                return;
            case 1:
                eb6Var.o2.h(eb6Var.S1, false);
                eb6Var.f1();
                return;
            case 2:
                HashSet hashSet = eb6Var.p2;
                m41 Y = m41.Y();
                if (Y != null) {
                    if (hashSet.size() == 1) {
                        G = ki6.a0(null, null, 2131748864, by2.p((TLRPC.User) hashSet.iterator().next()));
                    } else {
                        G = ki6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size()));
                    }
                    o40.w(G, Y, 2131624344, 36);
                    return;
                }
                return;
            case 3:
                o61 o61Var = eb6Var.J2;
                TLRPC.ChatFull N0 = oj7.s1(eb6Var.a).N0(-eb6Var.R1);
                o61Var.c(Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0), false);
                return;
            default:
                if (bf2.N(eb6Var.Z0())) {
                    if (eb6Var.v2.getParent() != null) {
                        ((ViewGroup) eb6Var.v2.getParent()).removeView(eb6Var.v2);
                    }
                    wb wbVar = eb6Var.C2;
                    if (wbVar != null && wbVar.getParent() != null) {
                        ((ViewGroup) eb6Var.C2.getParent()).removeView(eb6Var.C2);
                    }
                    eb6Var.j1.setPadding(0, 0, 0, 0);
                    return;
                }
                return;
        }
    }
}
