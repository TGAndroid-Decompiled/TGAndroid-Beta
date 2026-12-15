package defpackage;

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class ma6 implements Runnable {
    public final byte a;
    public final cb6 b;

    public ma6(cb6 cb6Var, byte b) {
        this.a = b;
        this.b = cb6Var;
    }

    @Override
    public final void run() {
        String G;
        byte b = this.a;
        cb6 cb6Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.Q() != null) {
                    ?? obj = new Object();
                    obj.a = true;
                    cb6Var.B2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), obj);
                    return;
                }
                return;
            case 1:
                cb6Var.o2.h(cb6Var.S1, false);
                cb6Var.f1();
                return;
            case 2:
                HashSet hashSet = cb6Var.p2;
                m41 Y = m41.Y();
                if (Y != null) {
                    if (hashSet.size() == 1) {
                        G = ii6.a0(null, null, 2131748864, by2.p((TLRPC.User) hashSet.iterator().next()));
                    } else {
                        G = ii6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size()));
                    }
                    o40.w(G, Y, 2131624344, 36);
                    return;
                }
                return;
            case 3:
                o61 o61Var = cb6Var.J2;
                TLRPC.ChatFull N0 = mj7.s1(cb6Var.a).N0(-cb6Var.R1);
                o61Var.c(Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0), false);
                return;
            default:
                if (bf2.N(cb6Var.Z0())) {
                    if (cb6Var.v2.getParent() != null) {
                        ((ViewGroup) cb6Var.v2.getParent()).removeView(cb6Var.v2);
                    }
                    wb wbVar = cb6Var.C2;
                    if (wbVar != null && wbVar.getParent() != null) {
                        ((ViewGroup) cb6Var.C2.getParent()).removeView(cb6Var.C2);
                    }
                    cb6Var.j1.setPadding(0, 0, 0, 0);
                    return;
                }
                return;
        }
    }
}
