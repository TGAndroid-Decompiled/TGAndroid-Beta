package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.tl.TL_chatlists;
public final class aq4 extends kc9 {
    public final hq4 c;

    public aq4(hq4 hq4Var) {
        this.c = hq4Var;
    }

    @Override
    public final boolean D(od9 od9Var) {
        if (od9Var.f == 2) {
            int b = od9Var.b();
            hq4 hq4Var = this.c;
            if (b >= hq4Var.i2 && od9Var.b() <= hq4Var.j2) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.f2;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        hq4 hq4Var = this.c;
        if (i != hq4Var.g2 && i != hq4Var.k2 && i != hq4Var.o2) {
            if (i != hq4Var.h2 && i != hq4Var.l2) {
                return 2;
            }
            return 3;
        }
        return 1;
    }

    @Override
    public final void t(defpackage.od9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aq4.t(od9, int):void");
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        gq4 gq4Var;
        gq4 gq4Var2;
        boolean z;
        hq4 hq4Var = this.c;
        if (i == 0) {
            Context context = hq4Var.getContext();
            if (!(hq4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) && hq4Var.R1 == null) {
                z = false;
            } else {
                z = true;
            }
            gq4Var = new gq4(hq4Var, context, z, hq4Var.W1, hq4Var.U1, hq4Var.V1);
            hq4Var.e2 = gq4Var;
        } else {
            gq4Var = null;
            if (i == 1) {
                ?? frbVar = new frb(hq4Var.getContext());
                uub.h(wtb.a7, null, frbVar);
                gq4Var2 = frbVar;
            } else if (i == 2) {
                ?? ug5Var = new ug5(hq4Var.getContext(), 1, 0, false);
                uub.h(wtb.d6, null, ug5Var);
                gq4Var2 = ug5Var;
            } else if (i == 3) {
                ?? eq4Var = new eq4(hq4Var.getContext());
                uub.h(wtb.d6, null, eq4Var);
                gq4Var2 = eq4Var;
            }
            gq4Var = gq4Var2;
        }
        return new od9(gq4Var);
    }
}
