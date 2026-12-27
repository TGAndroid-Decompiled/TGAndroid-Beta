package defpackage;

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class ug6 implements Runnable {
    public final byte a;
    public final kh6 b;

    public ug6(kh6 kh6Var, byte b) {
        this.a = b;
        this.b = kh6Var;
    }

    @Override
    public final void run() {
        String G;
        byte b = this.a;
        kh6 kh6Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.R() != null) {
                    ?? obj = new Object();
                    obj.a = true;
                    kh6Var.E2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), obj);
                    return;
                }
                return;
            case 1:
                kh6Var.r2.h(kh6Var.V1, false);
                kh6Var.g1();
                return;
            case 2:
                HashSet hashSet = kh6Var.s2;
                x51 Y = x51.Y();
                if (Y != null) {
                    if (hashSet.size() == 1) {
                        G = qo6.a0(null, null, 2131748785, b03.p((TLRPC.User) hashSet.iterator().next()));
                    } else {
                        G = qo6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size()));
                    }
                    w50.w(G, Y, 2131624361, 36);
                    return;
                }
                return;
            case 3:
                z71 z71Var = kh6Var.M2;
                TLRPC.ChatFull P0 = kq7.w1(kh6Var.a).P0(-kh6Var.U1);
                z71Var.c(Math.max(P0.boosts_unrestrict - P0.boosts_applied, 0), false);
                return;
            default:
                if (yg2.N(kh6Var.a1())) {
                    if (kh6Var.y2.getParent() != null) {
                        ((ViewGroup) kh6Var.y2.getParent()).removeView(kh6Var.y2);
                    }
                    wb wbVar = kh6Var.F2;
                    if (wbVar != null && wbVar.getParent() != null) {
                        ((ViewGroup) kh6Var.F2.getParent()).removeView(kh6Var.F2);
                    }
                    kh6Var.m1.setPadding(0, 0, 0, 0);
                    return;
                }
                return;
        }
    }
}
