package defpackage;

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class sf6 implements Runnable {
    public final byte a;
    public final ig6 b;

    public sf6(ig6 ig6Var, byte b) {
        this.a = b;
        this.b = ig6Var;
    }

    @Override
    public final void run() {
        String G;
        byte b = this.a;
        ig6 ig6Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.Q() != null) {
                    ?? obj = new Object();
                    obj.a = true;
                    ig6Var.E2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), obj);
                    return;
                }
                return;
            case 1:
                ig6Var.r2.h(ig6Var.V1, false);
                ig6Var.f1();
                return;
            case 2:
                HashSet hashSet = ig6Var.s2;
                d51 Y = d51.Y();
                if (Y != null) {
                    if (hashSet.size() == 1) {
                        G = on6.a0(null, null, 2131748828, gz2.p((TLRPC.User) hashSet.iterator().next()));
                    } else {
                        G = on6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size()));
                    }
                    y40.w(G, Y, 2131624360, 36);
                    return;
                }
                return;
            case 3:
                f71 f71Var = ig6Var.M2;
                TLRPC.ChatFull N0 = ep7.s1(ig6Var.a).N0(-ig6Var.U1);
                f71Var.c(Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0), false);
                return;
            default:
                if (dg2.N(ig6Var.Z0())) {
                    if (ig6Var.y2.getParent() != null) {
                        ((ViewGroup) ig6Var.y2.getParent()).removeView(ig6Var.y2);
                    }
                    wb wbVar = ig6Var.F2;
                    if (wbVar != null && wbVar.getParent() != null) {
                        ((ViewGroup) ig6Var.F2.getParent()).removeView(ig6Var.F2);
                    }
                    ig6Var.m1.setPadding(0, 0, 0, 0);
                    return;
                }
                return;
        }
    }
}
