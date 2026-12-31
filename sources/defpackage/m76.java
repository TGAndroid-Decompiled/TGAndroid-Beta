package defpackage;

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class m76 implements Runnable {
    public final byte a;
    public final z76 b;

    public m76(z76 z76Var, byte b) {
        this.a = b;
        this.b = z76Var;
    }

    @Override
    public final void run() {
        String G;
        byte b = this.a;
        z76 z76Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.R() != null) {
                    ?? obj = new Object();
                    obj.a = true;
                    z76Var.E2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), obj);
                    return;
                }
                return;
            case 1:
                z76Var.r2.h(z76Var.V1, false);
                z76Var.g1();
                return;
            case 2:
                HashSet hashSet = z76Var.s2;
                j41 Y = j41.Y();
                if (Y != null) {
                    if (hashSet.size() == 1) {
                        G = rf6.a0(null, null, 2131748785, uv2.n((s8d) hashSet.iterator().next()));
                    } else {
                        G = rf6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size()));
                    }
                    c50.w(G, Y, 2131624361, 36);
                    return;
                }
                return;
            case 3:
                k61 k61Var = z76Var.M2;
                lqb P0 = gg7.w1(z76Var.a).P0(-z76Var.U1);
                k61Var.c(Math.max(P0.boosts_unrestrict - P0.boosts_applied, 0), false);
                return;
            default:
                if (gd2.N(z76Var.a1())) {
                    if (z76Var.y2.getParent() != null) {
                        ((ViewGroup) z76Var.y2.getParent()).removeView(z76Var.y2);
                    }
                    wb wbVar = z76Var.F2;
                    if (wbVar != null && wbVar.getParent() != null) {
                        ((ViewGroup) z76Var.F2.getParent()).removeView(z76Var.F2);
                    }
                    z76Var.m1.setPadding(0, 0, 0, 0);
                    return;
                }
                return;
        }
    }
}
