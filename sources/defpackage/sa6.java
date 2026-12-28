package defpackage;

import android.view.ViewGroup;
import java.util.HashSet;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class sa6 implements Runnable {
    public final byte a;
    public final gb6 b;

    public sa6(gb6 gb6Var, byte b) {
        this.a = b;
        this.b = gb6Var;
    }

    @Override
    public final void run() {
        String G;
        byte b = this.a;
        gb6 gb6Var = this.b;
        switch (b) {
            case 0:
                if (LaunchActivity.R() != null) {
                    ?? obj = new Object();
                    obj.a = true;
                    gb6Var.E2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), obj);
                    return;
                }
                return;
            case 1:
                gb6Var.r2.h(gb6Var.V1, false);
                gb6Var.g1();
                return;
            case 2:
                HashSet hashSet = gb6Var.s2;
                u41 Y = u41.Y();
                if (Y != null) {
                    if (hashSet.size() == 1) {
                        G = ki6.a0(null, null, 2131748785, hx2.n((qzc) hashSet.iterator().next()));
                    } else {
                        G = ki6.G(hashSet.size(), "InviteLinkSent", Integer.valueOf(hashSet.size()));
                    }
                    h50.w(G, Y, 2131624361, 36);
                    return;
                }
                return;
            case 3:
                v61 v61Var = gb6Var.M2;
                vub P0 = gj7.w1(gb6Var.a).P0(-gb6Var.U1);
                v61Var.c(Math.max(P0.boosts_unrestrict - P0.boosts_applied, 0), false);
                return;
            default:
                if (pe2.N(gb6Var.a1())) {
                    if (gb6Var.y2.getParent() != null) {
                        ((ViewGroup) gb6Var.y2.getParent()).removeView(gb6Var.y2);
                    }
                    ub ubVar = gb6Var.F2;
                    if (ubVar != null && ubVar.getParent() != null) {
                        ((ViewGroup) gb6Var.F2.getParent()).removeView(gb6Var.F2);
                    }
                    gb6Var.m1.setPadding(0, 0, 0, 0);
                    return;
                }
                return;
        }
    }
}
