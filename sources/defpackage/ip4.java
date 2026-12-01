package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.tl.TL_chatlists;
public final class ip4 extends sb9 {
    public final pp4 c;

    public ip4(pp4 pp4Var) {
        this.c = pp4Var;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        if (yc9Var.f == 2) {
            int b = yc9Var.b();
            pp4 pp4Var = this.c;
            if (b >= pp4Var.i2 && yc9Var.b() <= pp4Var.j2) {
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
        pp4 pp4Var = this.c;
        if (i != pp4Var.g2 && i != pp4Var.k2 && i != pp4Var.o2) {
            if (i != pp4Var.h2 && i != pp4Var.l2) {
                return 2;
            }
            return 3;
        }
        return 1;
    }

    @Override
    public final void t(defpackage.yc9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ip4.t(yc9, int):void");
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        op4 op4Var;
        op4 op4Var2;
        boolean z;
        pp4 pp4Var = this.c;
        if (i == 0) {
            Context context = pp4Var.getContext();
            if (!(pp4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) && pp4Var.R1 == null) {
                z = false;
            } else {
                z = true;
            }
            op4Var = new op4(pp4Var, context, z, pp4Var.W1, pp4Var.U1, pp4Var.V1);
            pp4Var.e2 = op4Var;
        } else {
            op4Var = null;
            if (i == 1) {
                ?? lqbVar = new lqb(pp4Var.getContext());
                aub.h(ctb.a7, null, lqbVar);
                op4Var2 = lqbVar;
            } else if (i == 2) {
                ?? bg5Var = new bg5(pp4Var.getContext(), 1, 0, false);
                aub.h(ctb.d6, null, bg5Var);
                op4Var2 = bg5Var;
            } else if (i == 3) {
                ?? mp4Var = new mp4(pp4Var.getContext());
                aub.h(ctb.d6, null, mp4Var);
                op4Var2 = mp4Var;
            }
            op4Var = op4Var2;
        }
        return new yc9(op4Var);
    }
}
