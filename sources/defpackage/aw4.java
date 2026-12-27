package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.tl.TL_chatlists;
public final class aw4 extends no9 {
    public final hw4 c;

    public aw4(hw4 hw4Var) {
        this.c = hw4Var;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        if (pp9Var.f == 2) {
            int b = pp9Var.b();
            hw4 hw4Var = this.c;
            if (b >= hw4Var.l2 && pp9Var.b() <= hw4Var.m2) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.i2;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        hw4 hw4Var = this.c;
        if (i != hw4Var.j2 && i != hw4Var.n2 && i != hw4Var.r2) {
            if (i != hw4Var.k2 && i != hw4Var.o2) {
                return 2;
            }
            return 3;
        }
        return 1;
    }

    @Override
    public final void t(defpackage.pp9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aw4.t(pp9, int):void");
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        gw4 gw4Var;
        gw4 gw4Var2;
        boolean z;
        hw4 hw4Var = this.c;
        if (i == 0) {
            Context context = hw4Var.getContext();
            if (!(hw4Var.T1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) && hw4Var.U1 == null) {
                z = false;
            } else {
                z = true;
            }
            gw4Var = new gw4(hw4Var, context, z, hw4Var.Z1, hw4Var.X1, hw4Var.Y1);
            hw4Var.h2 = gw4Var;
        } else {
            gw4Var = null;
            if (i == 1) {
                ?? xodVar = new xod(hw4Var.getContext());
                qsd.h(ord.U6, null, xodVar);
                gw4Var2 = xodVar;
            } else if (i == 2) {
                ?? dp5Var = new dp5(hw4Var.getContext(), 1, 0, false);
                qsd.h(ord.X5, null, dp5Var);
                gw4Var2 = dp5Var;
            } else if (i == 3) {
                ?? ew4Var = new ew4(hw4Var.getContext());
                qsd.h(ord.X5, null, ew4Var);
                gw4Var2 = ew4Var;
            }
            gw4Var = gw4Var2;
        }
        return new pp9(gw4Var);
    }
}
