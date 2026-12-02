package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.tl.TL_chatlists;
public final class bq4 extends lc9 {
    public final iq4 c;

    public bq4(iq4 iq4Var) {
        this.c = iq4Var;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        if (pd9Var.f == 2) {
            int b = pd9Var.b();
            iq4 iq4Var = this.c;
            if (b >= iq4Var.i2 && pd9Var.b() <= iq4Var.j2) {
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
        iq4 iq4Var = this.c;
        if (i != iq4Var.g2 && i != iq4Var.k2 && i != iq4Var.o2) {
            if (i != iq4Var.h2 && i != iq4Var.l2) {
                return 2;
            }
            return 3;
        }
        return 1;
    }

    @Override
    public final void t(defpackage.pd9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bq4.t(pd9, int):void");
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        hq4 hq4Var;
        hq4 hq4Var2;
        boolean z;
        iq4 iq4Var = this.c;
        if (i == 0) {
            Context context = iq4Var.getContext();
            if (!(iq4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) && iq4Var.R1 == null) {
                z = false;
            } else {
                z = true;
            }
            hq4Var = new hq4(iq4Var, context, z, iq4Var.W1, iq4Var.U1, iq4Var.V1);
            iq4Var.e2 = hq4Var;
        } else {
            hq4Var = null;
            if (i == 1) {
                ?? grbVar = new grb(iq4Var.getContext());
                vub.h(xtb.a7, null, grbVar);
                hq4Var2 = grbVar;
            } else if (i == 2) {
                ?? vg5Var = new vg5(iq4Var.getContext(), 1, 0, false);
                vub.h(xtb.d6, null, vg5Var);
                hq4Var2 = vg5Var;
            } else if (i == 3) {
                ?? fq4Var = new fq4(iq4Var.getContext());
                vub.h(xtb.d6, null, fq4Var);
                hq4Var2 = fq4Var;
            }
            hq4Var = hq4Var2;
        }
        return new pd9(hq4Var);
    }
}
