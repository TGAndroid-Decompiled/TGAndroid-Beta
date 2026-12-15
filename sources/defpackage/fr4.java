package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.tl.TL_chatlists;
public final class fr4 extends cg9 {
    public final mr4 c;

    public fr4(mr4 mr4Var) {
        this.c = mr4Var;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        if (eh9Var.f == 2) {
            int b = eh9Var.b();
            mr4 mr4Var = this.c;
            if (b >= mr4Var.i2 && eh9Var.b() <= mr4Var.j2) {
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
        mr4 mr4Var = this.c;
        if (i != mr4Var.g2 && i != mr4Var.k2 && i != mr4Var.o2) {
            if (i != mr4Var.h2 && i != mr4Var.l2) {
                return 2;
            }
            return 3;
        }
        return 1;
    }

    @Override
    public final void t(defpackage.eh9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fr4.t(eh9, int):void");
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        lr4 lr4Var;
        lr4 lr4Var2;
        boolean z;
        mr4 mr4Var = this.c;
        if (i == 0) {
            Context context = mr4Var.getContext();
            if (!(mr4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) && mr4Var.R1 == null) {
                z = false;
            } else {
                z = true;
            }
            lr4Var = new lr4(mr4Var, context, z, mr4Var.W1, mr4Var.U1, mr4Var.V1);
            mr4Var.e2 = lr4Var;
        } else {
            lr4Var = null;
            if (i == 1) {
                ?? mvbVar = new mvb(mr4Var.getContext());
                ezb.h(cyb.U6, null, mvbVar);
                lr4Var2 = mvbVar;
            } else if (i == 2) {
                ?? jj5Var = new jj5(mr4Var.getContext(), 1, 0, false);
                ezb.h(cyb.X5, null, jj5Var);
                lr4Var2 = jj5Var;
            } else if (i == 3) {
                ?? jr4Var = new jr4(mr4Var.getContext());
                ezb.h(cyb.X5, null, jr4Var);
                lr4Var2 = jr4Var;
            }
            lr4Var = lr4Var2;
        }
        return new eh9(lr4Var);
    }
}
