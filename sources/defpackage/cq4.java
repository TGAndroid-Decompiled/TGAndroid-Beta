package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.tl.TL_chatlists;
public final class cq4 extends lc9 {
    public final jq4 c;

    public cq4(jq4 jq4Var) {
        this.c = jq4Var;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        if (pd9Var.f == 2) {
            int b = pd9Var.b();
            jq4 jq4Var = this.c;
            if (b >= jq4Var.i2 && pd9Var.b() <= jq4Var.j2) {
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
        jq4 jq4Var = this.c;
        if (i != jq4Var.g2 && i != jq4Var.k2 && i != jq4Var.o2) {
            if (i != jq4Var.h2 && i != jq4Var.l2) {
                return 2;
            }
            return 3;
        }
        return 1;
    }

    @Override
    public final void t(defpackage.pd9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq4.t(pd9, int):void");
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        iq4 iq4Var;
        iq4 iq4Var2;
        boolean z;
        jq4 jq4Var = this.c;
        if (i == 0) {
            Context context = jq4Var.getContext();
            if (!(jq4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) && jq4Var.R1 == null) {
                z = false;
            } else {
                z = true;
            }
            iq4Var = new iq4(jq4Var, context, z, jq4Var.W1, jq4Var.U1, jq4Var.V1);
            jq4Var.e2 = iq4Var;
        } else {
            iq4Var = null;
            if (i == 1) {
                ?? grbVar = new grb(jq4Var.getContext());
                uub.h(wtb.a7, null, grbVar);
                iq4Var2 = grbVar;
            } else if (i == 2) {
                ?? wg5Var = new wg5(jq4Var.getContext(), 1, 0, false);
                uub.h(wtb.d6, null, wg5Var);
                iq4Var2 = wg5Var;
            } else if (i == 3) {
                ?? gq4Var = new gq4(jq4Var.getContext());
                uub.h(wtb.d6, null, gq4Var);
                iq4Var2 = gq4Var;
            }
            iq4Var = iq4Var2;
        }
        return new pd9(iq4Var);
    }
}
