package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.tl.TL_chatlists;
public final class lo4 extends qa9 {
    public final so4 c;

    public lo4(so4 so4Var) {
        this.c = so4Var;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        if (ub9Var.f == 2) {
            int b = ub9Var.b();
            so4 so4Var = this.c;
            if (b >= so4Var.m2 && ub9Var.b() <= so4Var.n2) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.j2;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        so4 so4Var = this.c;
        if (i != so4Var.k2 && i != so4Var.o2 && i != so4Var.s2) {
            if (i != so4Var.l2 && i != so4Var.p2) {
                return 2;
            }
            return 3;
        }
        return 1;
    }

    @Override
    public final void t(defpackage.ub9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lo4.t(ub9, int):void");
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        ro4 ro4Var;
        ro4 ro4Var2;
        boolean z;
        so4 so4Var = this.c;
        if (i == 0) {
            Context context = so4Var.getContext();
            if (!(so4Var.U1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) && so4Var.V1 == null) {
                z = false;
            } else {
                z = true;
            }
            ro4Var = new ro4(so4Var, context, z, so4Var.a2, so4Var.Y1, so4Var.Z1);
            so4Var.i2 = ro4Var;
        } else {
            ro4Var = null;
            if (i == 1) {
                ?? fpbVar = new fpb(so4Var.getContext());
                vsb.h(xrb.a7, null, fpbVar);
                ro4Var2 = fpbVar;
            } else if (i == 2) {
                ?? df5Var = new df5(so4Var.getContext(), 1, 0, false);
                vsb.h(xrb.d6, null, df5Var);
                ro4Var2 = df5Var;
            } else if (i == 3) {
                ?? po4Var = new po4(so4Var.getContext());
                vsb.h(xrb.d6, null, po4Var);
                ro4Var2 = po4Var;
            }
            ro4Var = ro4Var2;
        }
        return new ub9(ro4Var);
    }
}
