package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.tl.TL_chatlists;
public final class hp4 extends pb9 {
    public final op4 c;

    public hp4(op4 op4Var) {
        this.c = op4Var;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        if (vc9Var.f == 2) {
            int b = vc9Var.b();
            op4 op4Var = this.c;
            if (b >= op4Var.i2 && vc9Var.b() <= op4Var.j2) {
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
        op4 op4Var = this.c;
        if (i != op4Var.g2 && i != op4Var.k2 && i != op4Var.o2) {
            if (i != op4Var.h2 && i != op4Var.l2) {
                return 2;
            }
            return 3;
        }
        return 1;
    }

    @Override
    public final void t(defpackage.vc9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hp4.t(vc9, int):void");
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        np4 np4Var;
        np4 np4Var2;
        boolean z;
        op4 op4Var = this.c;
        if (i == 0) {
            Context context = op4Var.getContext();
            if (!(op4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) && op4Var.R1 == null) {
                z = false;
            } else {
                z = true;
            }
            np4Var = new np4(op4Var, context, z, op4Var.W1, op4Var.U1, op4Var.V1);
            op4Var.e2 = np4Var;
        } else {
            np4Var = null;
            if (i == 1) {
                ?? iqbVar = new iqb(op4Var.getContext());
                xtb.h(zsb.a7, null, iqbVar);
                np4Var2 = iqbVar;
            } else if (i == 2) {
                ?? ag5Var = new ag5(op4Var.getContext(), 1, 0, false);
                xtb.h(zsb.d6, null, ag5Var);
                np4Var2 = ag5Var;
            } else if (i == 3) {
                ?? lp4Var = new lp4(op4Var.getContext());
                xtb.h(zsb.d6, null, lp4Var);
                np4Var2 = lp4Var;
            }
            np4Var = np4Var2;
        }
        return new vc9(np4Var);
    }
}
