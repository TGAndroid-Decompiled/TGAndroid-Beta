package defpackage;

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class bh6 implements Runnable {
    public final byte a;
    public final rh6 b;

    public bh6(rh6 rh6Var, byte b) {
        this.a = b;
        this.b = rh6Var;
    }

    @Override
    public final void run() {
        String G;
        byte b = this.a;
        rh6 rh6Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.R() != null) {
                    ?? obj = new Object();
                    obj.a = true;
                    rh6Var.E2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), obj);
                    return;
                }
                return;
            case 1:
                rh6Var.r2.h(rh6Var.V1, false);
                rh6Var.g1();
                return;
            case 2:
                HashSet hashSet = rh6Var.s2;
                d61 Y = d61.Y();
                if (Y != null) {
                    if (hashSet.size() == 1) {
                        G = xo6.a0(null, null, 2131748782, j03.p((TLRPC.User) hashSet.iterator().next()));
                    } else {
                        G = xo6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size()));
                    }
                    y50.w(G, Y, 2131624361, 36);
                    return;
                }
                return;
            case 3:
                f81 f81Var = rh6Var.M2;
                TLRPC.ChatFull O0 = pq7.v1(rh6Var.a).O0(-rh6Var.U1);
                f81Var.c(Math.max(O0.boosts_unrestrict - O0.boosts_applied, 0), false);
                return;
            default:
                if (hh2.N(rh6Var.a1())) {
                    if (rh6Var.y2.getParent() != null) {
                        ((ViewGroup) rh6Var.y2.getParent()).removeView(rh6Var.y2);
                    }
                    wb wbVar = rh6Var.F2;
                    if (wbVar != null && wbVar.getParent() != null) {
                        ((ViewGroup) rh6Var.F2.getParent()).removeView(rh6Var.F2);
                    }
                    rh6Var.m1.setPadding(0, 0, 0, 0);
                    return;
                }
                return;
        }
    }
}
