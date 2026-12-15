package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.tl.TL_chatlists;
public final class dr4 extends zf9 {
    public final kr4 c;

    public dr4(kr4 kr4Var) {
        this.c = kr4Var;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        if (bh9Var.f == 2) {
            int b = bh9Var.b();
            kr4 kr4Var = this.c;
            if (b >= kr4Var.i2 && bh9Var.b() <= kr4Var.j2) {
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
        kr4 kr4Var = this.c;
        if (i != kr4Var.g2 && i != kr4Var.k2 && i != kr4Var.o2) {
            if (i != kr4Var.h2 && i != kr4Var.l2) {
                return 2;
            }
            return 3;
        }
        return 1;
    }

    @Override
    public final void t(defpackage.bh9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dr4.t(bh9, int):void");
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        jr4 jr4Var;
        jr4 jr4Var2;
        boolean z;
        kr4 kr4Var = this.c;
        if (i == 0) {
            Context context = kr4Var.getContext();
            if (!(kr4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) && kr4Var.R1 == null) {
                z = false;
            } else {
                z = true;
            }
            jr4Var = new jr4(kr4Var, context, z, kr4Var.W1, kr4Var.U1, kr4Var.V1);
            kr4Var.e2 = jr4Var;
        } else {
            jr4Var = null;
            if (i == 1) {
                ?? fvbVar = new fvb(kr4Var.getContext());
                xyb.h(vxb.U6, null, fvbVar);
                jr4Var2 = fvbVar;
            } else if (i == 2) {
                ?? hj5Var = new hj5(kr4Var.getContext(), 1, 0, false);
                xyb.h(vxb.X5, null, hj5Var);
                jr4Var2 = hj5Var;
            } else if (i == 3) {
                ?? hr4Var = new hr4(kr4Var.getContext());
                xyb.h(vxb.X5, null, hr4Var);
                jr4Var2 = hr4Var;
            }
            jr4Var = jr4Var2;
        }
        return new bh9(jr4Var);
    }
}
