package defpackage;

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class ja6 implements Runnable {
    public final byte a;
    public final za6 b;

    public ja6(za6 za6Var, byte b) {
        this.a = b;
        this.b = za6Var;
    }

    @Override
    public final void run() {
        String G;
        byte b = this.a;
        za6 za6Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.Q() != null) {
                    ?? obj = new Object();
                    obj.a = true;
                    za6Var.B2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), obj);
                    return;
                }
                return;
            case 1:
                za6Var.o2.h(za6Var.S1, false);
                za6Var.f1();
                return;
            case 2:
                HashSet hashSet = za6Var.p2;
                m41 Y = m41.Y();
                if (Y != null) {
                    if (hashSet.size() == 1) {
                        G = fi6.a0(null, null, 2131748864, by2.p((TLRPC.User) hashSet.iterator().next()));
                    } else {
                        G = fi6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size()));
                    }
                    o40.w(G, Y, 2131624344, 36);
                    return;
                }
                return;
            case 3:
                o61 o61Var = za6Var.J2;
                TLRPC.ChatFull N0 = ij7.s1(za6Var.a).N0(-za6Var.R1);
                o61Var.c(Math.max(N0.boosts_unrestrict - N0.boosts_applied, 0), false);
                return;
            default:
                if (bf2.N(za6Var.Z0())) {
                    if (za6Var.v2.getParent() != null) {
                        ((ViewGroup) za6Var.v2.getParent()).removeView(za6Var.v2);
                    }
                    wb wbVar = za6Var.C2;
                    if (wbVar != null && wbVar.getParent() != null) {
                        ((ViewGroup) za6Var.C2.getParent()).removeView(za6Var.C2);
                    }
                    za6Var.j1.setPadding(0, 0, 0, 0);
                    return;
                }
                return;
        }
    }
}
