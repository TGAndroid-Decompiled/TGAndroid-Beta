package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.tl.TL_chatlists;
public final class lo4 extends t99 {
    public final so4 c;

    public lo4(so4 so4Var) {
        this.c = so4Var;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        if (xa9Var.f == 2) {
            int b = xa9Var.b();
            so4 so4Var = this.c;
            if (b >= so4Var.m2 && xa9Var.b() <= so4Var.n2) {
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
    public final void t(defpackage.xa9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lo4.t(xa9, int):void");
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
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
                ?? jobVar = new job(so4Var.getContext());
                asb.h(brb.a7, null, jobVar);
                ro4Var2 = jobVar;
            } else if (i == 2) {
                ?? ue5Var = new ue5(so4Var.getContext(), 1, 0, false);
                asb.h(brb.d6, null, ue5Var);
                ro4Var2 = ue5Var;
            } else if (i == 3) {
                ?? po4Var = new po4(so4Var.getContext());
                asb.h(brb.d6, null, po4Var);
                ro4Var2 = po4Var;
            }
            ro4Var = ro4Var2;
        }
        return new xa9(ro4Var);
    }
}
