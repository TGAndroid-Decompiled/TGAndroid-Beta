package defpackage;

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class t76 implements Runnable {
    public final byte a;
    public final j86 b;

    public t76(j86 j86Var, byte b) {
        this.a = b;
        this.b = j86Var;
    }

    @Override
    public final void run() {
        String G;
        byte b = this.a;
        j86 j86Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.Q() != null) {
                    ?? obj = new Object();
                    obj.a = true;
                    j86Var.B2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), obj);
                    return;
                }
                return;
            case 1:
                j86Var.o2.h(j86Var.S1, false);
                j86Var.f1();
                return;
            case 2:
                HashSet hashSet = j86Var.p2;
                b41 Y = b41.Y();
                if (Y != null) {
                    if (hashSet.size() == 1) {
                        G = pf6.a0(null, null, 2131748889, ix2.p((TLRPC.User) hashSet.iterator().next()));
                    } else {
                        G = pf6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size()));
                    }
                    z00.v(G, Y, 2131624343, 36);
                    return;
                }
                return;
            case 3:
                a61 a61Var = j86Var.J2;
                TLRPC.ChatFull N0 = zg7.s1(j86Var.a).N0(-j86Var.R1);
                a61Var.c(Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0), false);
                return;
            default:
                if (ne2.N(j86Var.Z0())) {
                    if (j86Var.v2.getParent() != null) {
                        ((ViewGroup) j86Var.v2.getParent()).removeView(j86Var.v2);
                    }
                    tb tbVar = j86Var.C2;
                    if (tbVar != null && tbVar.getParent() != null) {
                        ((ViewGroup) j86Var.C2.getParent()).removeView(j86Var.C2);
                    }
                    j86Var.j1.setPadding(0, 0, 0, 0);
                    return;
                }
                return;
        }
    }
}
