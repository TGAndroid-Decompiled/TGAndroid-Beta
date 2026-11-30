package defpackage;

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class b66 implements Runnable {
    public final byte a;
    public final s66 b;

    public b66(s66 s66Var, byte b) {
        this.a = b;
        this.b = s66Var;
    }

    @Override
    public final void run() {
        String G;
        byte b = this.a;
        s66 s66Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.Q() != null) {
                    ?? obj = new Object();
                    obj.a = true;
                    s66Var.F2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), obj);
                    return;
                }
                return;
            case 1:
                s66Var.s2.h(s66Var.W1, false);
                s66Var.l1();
                return;
            case 2:
                HashSet hashSet = s66Var.t2;
                e31 Y = e31.Y();
                if (Y != null) {
                    if (hashSet.size() == 1) {
                        G = xd6.a0(null, null, 2131748889, wv2.p((TLRPC.User) hashSet.iterator().next()));
                    } else {
                        G = xd6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size()));
                    }
                    b00.v(G, Y, 2131624343, 36);
                    return;
                }
                return;
            case 3:
                d51 d51Var = s66Var.N2;
                TLRPC.ChatFull N0 = ef7.s1(s66Var.a).N0(-s66Var.V1);
                d51Var.c(Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0), false);
                return;
            default:
                if (gd2.N(s66Var.f1())) {
                    if (s66Var.z2.getParent() != null) {
                        ((ViewGroup) s66Var.z2.getParent()).removeView(s66Var.z2);
                    }
                    tb tbVar = s66Var.G2;
                    if (tbVar != null && tbVar.getParent() != null) {
                        ((ViewGroup) s66Var.G2.getParent()).removeView(s66Var.G2);
                    }
                    s66Var.n1.setPadding(0, 0, 0, 0);
                    return;
                }
                return;
        }
    }
}
