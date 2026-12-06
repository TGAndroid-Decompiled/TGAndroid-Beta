package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.tl.TL_chatlists;
public final class mq4 extends be9 {
    public final tq4 c;

    public mq4(tq4 tq4Var) {
        this.c = tq4Var;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        if (ef9Var.f == 2) {
            int b = ef9Var.b();
            tq4 tq4Var = this.c;
            if (b >= tq4Var.i2 && ef9Var.b() <= tq4Var.j2) {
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
        tq4 tq4Var = this.c;
        if (i != tq4Var.g2 && i != tq4Var.k2 && i != tq4Var.o2) {
            if (i != tq4Var.h2 && i != tq4Var.l2) {
                return 2;
            }
            return 3;
        }
        return 1;
    }

    @Override
    public final void t(defpackage.ef9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq4.t(ef9, int):void");
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        sq4 sq4Var;
        sq4 sq4Var2;
        boolean z;
        tq4 tq4Var = this.c;
        if (i == 0) {
            Context context = tq4Var.getContext();
            if (!(tq4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) && tq4Var.R1 == null) {
                z = false;
            } else {
                z = true;
            }
            sq4Var = new sq4(tq4Var, context, z, tq4Var.W1, tq4Var.U1, tq4Var.V1);
            tq4Var.e2 = sq4Var;
        } else {
            sq4Var = null;
            if (i == 1) {
                ?? atbVar = new atb(tq4Var.getContext());
                qwb.h(svb.a7, null, atbVar);
                sq4Var2 = atbVar;
            } else if (i == 2) {
                ?? jh5Var = new jh5(tq4Var.getContext(), 1, 0, false);
                qwb.h(svb.d6, null, jh5Var);
                sq4Var2 = jh5Var;
            } else if (i == 3) {
                ?? qq4Var = new qq4(tq4Var.getContext());
                qwb.h(svb.d6, null, qq4Var);
                sq4Var2 = qq4Var;
            }
            sq4Var = sq4Var2;
        }
        return new ef9(sq4Var);
    }
}
