package defpackage;

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class n96 implements Runnable {
    public final byte a;
    public final da6 b;

    public n96(da6 da6Var, byte b) {
        this.a = b;
        this.b = da6Var;
    }

    @Override
    public final void run() {
        String G;
        byte b = this.a;
        da6 da6Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.Q() != null) {
                    ?? obj = new Object();
                    obj.a = true;
                    da6Var.B2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), obj);
                    return;
                }
                return;
            case 1:
                da6Var.o2.h(da6Var.S1, false);
                da6Var.f1();
                return;
            case 2:
                HashSet hashSet = da6Var.p2;
                m41 Y = m41.Y();
                if (Y != null) {
                    if (hashSet.size() == 1) {
                        G = jh6.a0(null, null, 2131748873, px2.p((TLRPC.User) hashSet.iterator().next()));
                    } else {
                        G = jh6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size()));
                    }
                    j10.v(G, Y, 2131624344, 36);
                    return;
                }
                return;
            case 3:
                l61 l61Var = da6Var.J2;
                TLRPC.ChatFull N0 = li7.s1(da6Var.a).N0(-da6Var.R1);
                l61Var.c(Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0), false);
                return;
            default:
                if (ve2.N(da6Var.Z0())) {
                    if (da6Var.v2.getParent() != null) {
                        ((ViewGroup) da6Var.v2.getParent()).removeView(da6Var.v2);
                    }
                    vb vbVar = da6Var.C2;
                    if (vbVar != null && vbVar.getParent() != null) {
                        ((ViewGroup) da6Var.C2.getParent()).removeView(da6Var.C2);
                    }
                    da6Var.j1.setPadding(0, 0, 0, 0);
                    return;
                }
                return;
        }
    }
}
