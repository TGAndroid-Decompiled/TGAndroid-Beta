package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.tl.TL_chatlists;
public final class gr4 extends dg9 {
    public final nr4 c;

    public gr4(nr4 nr4Var) {
        this.c = nr4Var;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        if (fh9Var.f == 2) {
            int b = fh9Var.b();
            nr4 nr4Var = this.c;
            if (b >= nr4Var.i2 && fh9Var.b() <= nr4Var.j2) {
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
        nr4 nr4Var = this.c;
        if (i != nr4Var.g2 && i != nr4Var.k2 && i != nr4Var.o2) {
            if (i != nr4Var.h2 && i != nr4Var.l2) {
                return 2;
            }
            return 3;
        }
        return 1;
    }

    @Override
    public final void t(defpackage.fh9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gr4.t(fh9, int):void");
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        mr4 mr4Var;
        mr4 mr4Var2;
        boolean z;
        nr4 nr4Var = this.c;
        if (i == 0) {
            Context context = nr4Var.getContext();
            if (!(nr4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) && nr4Var.R1 == null) {
                z = false;
            } else {
                z = true;
            }
            mr4Var = new mr4(nr4Var, context, z, nr4Var.W1, nr4Var.U1, nr4Var.V1);
            nr4Var.e2 = mr4Var;
        } else {
            mr4Var = null;
            if (i == 1) {
                ?? ovbVar = new ovb(nr4Var.getContext());
                gzb.h(eyb.U6, null, ovbVar);
                mr4Var2 = ovbVar;
            } else if (i == 2) {
                ?? kj5Var = new kj5(nr4Var.getContext(), 1, 0, false);
                gzb.h(eyb.X5, null, kj5Var);
                mr4Var2 = kj5Var;
            } else if (i == 3) {
                ?? kr4Var = new kr4(nr4Var.getContext());
                gzb.h(eyb.X5, null, kr4Var);
                mr4Var2 = kr4Var;
            }
            mr4Var = mr4Var2;
        }
        return new fh9(mr4Var);
    }
}
