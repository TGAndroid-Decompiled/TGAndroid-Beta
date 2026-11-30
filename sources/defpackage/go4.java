package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.tl.TL_chatlists;
public final class go4 extends k99 {
    public final no4 c;

    public go4(no4 no4Var) {
        this.c = no4Var;
    }

    @Override
    public final boolean D(na9 na9Var) {
        if (na9Var.f == 2) {
            int b = na9Var.b();
            no4 no4Var = this.c;
            if (b >= no4Var.m2 && na9Var.b() <= no4Var.n2) {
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
        no4 no4Var = this.c;
        if (i != no4Var.k2 && i != no4Var.o2 && i != no4Var.s2) {
            if (i != no4Var.l2 && i != no4Var.p2) {
                return 2;
            }
            return 3;
        }
        return 1;
    }

    @Override
    public final void t(defpackage.na9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.go4.t(na9, int):void");
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        mo4 mo4Var;
        mo4 mo4Var2;
        boolean z;
        no4 no4Var = this.c;
        if (i == 0) {
            Context context = no4Var.getContext();
            if (!(no4Var.U1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) && no4Var.V1 == null) {
                z = false;
            } else {
                z = true;
            }
            mo4Var = new mo4(no4Var, context, z, no4Var.a2, no4Var.Y1, no4Var.Z1);
            no4Var.i2 = mo4Var;
        } else {
            mo4Var = null;
            if (i == 1) {
                ?? xnbVar = new xnb(no4Var.getContext());
                nrb.h(pqb.a7, null, xnbVar);
                mo4Var2 = xnbVar;
            } else if (i == 2) {
                ?? zd5Var = new zd5(no4Var.getContext(), 1, 0, false);
                nrb.h(pqb.d6, null, zd5Var);
                mo4Var2 = zd5Var;
            } else if (i == 3) {
                ?? ko4Var = new ko4(no4Var.getContext());
                nrb.h(pqb.d6, null, ko4Var);
                mo4Var2 = ko4Var;
            }
            mo4Var = mo4Var2;
        }
        return new na9(mo4Var);
    }
}
