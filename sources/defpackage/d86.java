package defpackage;

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class d86 implements Runnable {
    public final byte a;
    public final u86 b;

    public d86(u86 u86Var, byte b) {
        this.a = b;
        this.b = u86Var;
    }

    @Override
    public final void run() {
        String G;
        byte b = this.a;
        u86 u86Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.Q() != null) {
                    ?? obj = new Object();
                    obj.a = true;
                    u86Var.B2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), obj);
                    return;
                }
                return;
            case 1:
                u86Var.o2.h(u86Var.S1, false);
                u86Var.f1();
                return;
            case 2:
                HashSet hashSet = u86Var.p2;
                c41 Y = c41.Y();
                if (Y != null) {
                    if (hashSet.size() == 1) {
                        G = ag6.a0(null, null, 2131748889, ix2.p((TLRPC.User) hashSet.iterator().next()));
                    } else {
                        G = ag6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size()));
                    }
                    a10.v(G, Y, 2131624343, 36);
                    return;
                }
                return;
            case 3:
                b61 b61Var = u86Var.J2;
                TLRPC.ChatFull N0 = kh7.s1(u86Var.a).N0(-u86Var.R1);
                b61Var.c(Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0), false);
                return;
            default:
                if (ne2.N(u86Var.Z0())) {
                    if (u86Var.v2.getParent() != null) {
                        ((ViewGroup) u86Var.v2.getParent()).removeView(u86Var.v2);
                    }
                    tb tbVar = u86Var.C2;
                    if (tbVar != null && tbVar.getParent() != null) {
                        ((ViewGroup) u86Var.C2.getParent()).removeView(u86Var.C2);
                    }
                    u86Var.j1.setPadding(0, 0, 0, 0);
                    return;
                }
                return;
        }
    }
}
