package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.tl.TL_chatlists;
public final class fr4 extends ai9 {
    public final mr4 c;

    public fr4(mr4 mr4Var) {
        this.c = mr4Var;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        if (cj9Var.f == 2) {
            int b = cj9Var.b();
            mr4 mr4Var = this.c;
            if (b >= mr4Var.i2 && cj9Var.b() <= mr4Var.j2) {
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
    public final void t(defpackage.cj9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fr4.t(cj9, int):void");
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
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
                ?? wxbVar = new wxb(mr4Var.getContext());
                r1c.h(p0c.U6, null, wxbVar);
                lr4Var2 = wxbVar;
            } else if (i == 2) {
                ?? xj5Var = new xj5(mr4Var.getContext(), 1, 0, false);
                r1c.h(p0c.X5, null, xj5Var);
                lr4Var2 = xj5Var;
            } else if (i == 3) {
                ?? jr4Var = new jr4(mr4Var.getContext());
                r1c.h(p0c.X5, null, jr4Var);
                lr4Var2 = jr4Var;
            }
            lr4Var = lr4Var2;
        }
        return new cj9(lr4Var);
    }
}
