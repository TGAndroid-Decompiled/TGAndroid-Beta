package defpackage;

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class t56 implements Runnable {
    public final byte a;
    public final j66 b;

    public t56(j66 j66Var, byte b) {
        this.a = b;
        this.b = j66Var;
    }

    @Override
    public final void run() {
        String G;
        byte b = this.a;
        j66 j66Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.Q() != null) {
                    ?? obj = new Object();
                    obj.a = true;
                    j66Var.F2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), obj);
                    return;
                }
                return;
            case 1:
                j66Var.s2.h(j66Var.W1, false);
                j66Var.l1();
                return;
            case 2:
                HashSet hashSet = j66Var.t2;
                d41 Y = d41.Y();
                if (Y != null) {
                    if (hashSet.size() == 1) {
                        G = nd6.a0(null, null, 2131748865, rw2.p((TLRPC.User) hashSet.iterator().next()));
                    } else {
                        G = nd6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size()));
                    }
                    b10.v(G, Y, 2131624341, 36);
                    return;
                }
                return;
            case 3:
                c61 c61Var = j66Var.N2;
                TLRPC.ChatFull O0 = ye7.t1(j66Var.a).O0(-j66Var.V1);
                c61Var.c(Math.max(O0.boosts_unrestrict - O0.boosts_applied, 0), false);
                return;
            default:
                if (de2.N(j66Var.f1())) {
                    if (j66Var.z2.getParent() != null) {
                        ((ViewGroup) j66Var.z2.getParent()).removeView(j66Var.z2);
                    }
                    tb tbVar = j66Var.G2;
                    if (tbVar != null && tbVar.getParent() != null) {
                        ((ViewGroup) j66Var.G2.getParent()).removeView(j66Var.G2);
                    }
                    j66Var.n1.setPadding(0, 0, 0, 0);
                    return;
                }
                return;
        }
    }
}
