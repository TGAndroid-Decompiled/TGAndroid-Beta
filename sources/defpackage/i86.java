package defpackage;

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class i86 implements Runnable {
    public final byte a;
    public final z86 b;

    public i86(z86 z86Var, byte b) {
        this.a = b;
        this.b = z86Var;
    }

    @Override
    public final void run() {
        String G;
        byte b = this.a;
        z86 z86Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.Q() != null) {
                    ?? obj = new Object();
                    obj.a = true;
                    z86Var.B2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), obj);
                    return;
                }
                return;
            case 1:
                z86Var.o2.h(z86Var.S1, false);
                z86Var.f1();
                return;
            case 2:
                HashSet hashSet = z86Var.p2;
                h41 Y = h41.Y();
                if (Y != null) {
                    if (hashSet.size() == 1) {
                        G = fg6.a0(null, null, 2131748890, nx2.p((TLRPC.User) hashSet.iterator().next()));
                    } else {
                        G = fg6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size()));
                    }
                    f10.v(G, Y, 2131624344, 36);
                    return;
                }
                return;
            case 3:
                g61 g61Var = z86Var.J2;
                TLRPC.ChatFull N0 = qh7.s1(z86Var.a).N0(-z86Var.R1);
                g61Var.c(Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0), false);
                return;
            default:
                if (se2.N(z86Var.Z0())) {
                    if (z86Var.v2.getParent() != null) {
                        ((ViewGroup) z86Var.v2.getParent()).removeView(z86Var.v2);
                    }
                    vb vbVar = z86Var.C2;
                    if (vbVar != null && vbVar.getParent() != null) {
                        ((ViewGroup) z86Var.C2.getParent()).removeView(z86Var.C2);
                    }
                    z86Var.j1.setPadding(0, 0, 0, 0);
                    return;
                }
                return;
        }
    }
}
