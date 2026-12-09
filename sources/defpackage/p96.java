package defpackage;

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class p96 implements Runnable {
    public final byte a;
    public final fa6 b;

    public p96(fa6 fa6Var, byte b) {
        this.a = b;
        this.b = fa6Var;
    }

    @Override
    public final void run() {
        String G;
        byte b = this.a;
        fa6 fa6Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.Q() != null) {
                    ?? obj = new Object();
                    obj.a = true;
                    fa6Var.B2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), obj);
                    return;
                }
                return;
            case 1:
                fa6Var.o2.h(fa6Var.S1, false);
                fa6Var.f1();
                return;
            case 2:
                HashSet hashSet = fa6Var.p2;
                m41 Y = m41.Y();
                if (Y != null) {
                    if (hashSet.size() == 1) {
                        G = kh6.a0(null, null, 2131748881, sx2.p((TLRPC.User) hashSet.iterator().next()));
                    } else {
                        G = kh6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size()));
                    }
                    k10.v(G, Y, 2131624344, 36);
                    return;
                }
                return;
            case 3:
                l61 l61Var = fa6Var.J2;
                TLRPC.ChatFull N0 = xi7.s1(fa6Var.a).N0(-fa6Var.R1);
                l61Var.c(Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0), false);
                return;
            default:
                if (we2.N(fa6Var.Z0())) {
                    if (fa6Var.v2.getParent() != null) {
                        ((ViewGroup) fa6Var.v2.getParent()).removeView(fa6Var.v2);
                    }
                    wb wbVar = fa6Var.C2;
                    if (wbVar != null && wbVar.getParent() != null) {
                        ((ViewGroup) fa6Var.C2.getParent()).removeView(fa6Var.C2);
                    }
                    fa6Var.j1.setPadding(0, 0, 0, 0);
                    return;
                }
                return;
        }
    }
}
