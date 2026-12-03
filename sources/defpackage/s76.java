package defpackage;

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class s76 implements Runnable {
    public final byte a;
    public final i86 b;

    public s76(i86 i86Var, byte b) {
        this.a = b;
        this.b = i86Var;
    }

    @Override
    public final void run() {
        String G;
        byte b = this.a;
        i86 i86Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.Q() != null) {
                    ?? obj = new Object();
                    obj.a = true;
                    i86Var.B2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), obj);
                    return;
                }
                return;
            case 1:
                i86Var.o2.h(i86Var.S1, false);
                i86Var.f1();
                return;
            case 2:
                HashSet hashSet = i86Var.p2;
                b41 Y = b41.Y();
                if (Y != null) {
                    if (hashSet.size() == 1) {
                        G = of6.a0(null, null, 2131748889, ix2.p((TLRPC.User) hashSet.iterator().next()));
                    } else {
                        G = of6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size()));
                    }
                    z00.v(G, Y, 2131624343, 36);
                    return;
                }
                return;
            case 3:
                a61 a61Var = i86Var.J2;
                TLRPC.ChatFull N0 = yg7.s1(i86Var.a).N0(-i86Var.R1);
                a61Var.c(Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0), false);
                return;
            default:
                if (ne2.N(i86Var.Z0())) {
                    if (i86Var.v2.getParent() != null) {
                        ((ViewGroup) i86Var.v2.getParent()).removeView(i86Var.v2);
                    }
                    tb tbVar = i86Var.C2;
                    if (tbVar != null && tbVar.getParent() != null) {
                        ((ViewGroup) i86Var.C2.getParent()).removeView(i86Var.C2);
                    }
                    i86Var.j1.setPadding(0, 0, 0, 0);
                    return;
                }
                return;
        }
    }
}
