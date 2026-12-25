package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.tl.TL_chatlists;
public final class ew4 extends tn9 {
    public final lw4 c;

    public ew4(lw4 lw4Var) {
        this.c = lw4Var;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        if (vo9Var.f == 2) {
            int b = vo9Var.b();
            lw4 lw4Var = this.c;
            if (b >= lw4Var.l2 && vo9Var.b() <= lw4Var.m2) {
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
        lw4 lw4Var = this.c;
        if (i != lw4Var.j2 && i != lw4Var.n2 && i != lw4Var.r2) {
            if (i != lw4Var.k2 && i != lw4Var.o2) {
                return 2;
            }
            return 3;
        }
        return 1;
    }

    @Override
    public final void t(defpackage.vo9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ew4.t(vo9, int):void");
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        kw4 kw4Var;
        kw4 kw4Var2;
        boolean z;
        lw4 lw4Var = this.c;
        if (i == 0) {
            Context context = lw4Var.getContext();
            if (!(lw4Var.T1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) && lw4Var.U1 == null) {
                z = false;
            } else {
                z = true;
            }
            kw4Var = new kw4(lw4Var, context, z, lw4Var.Z1, lw4Var.X1, lw4Var.Y1);
            lw4Var.h2 = kw4Var;
        } else {
            kw4Var = null;
            if (i == 1) {
                ?? m4cVar = new m4c(lw4Var.getContext());
                f8c.h(d7c.U6, null, m4cVar);
                kw4Var2 = m4cVar;
            } else if (i == 2) {
                ?? ip5Var = new ip5(lw4Var.getContext(), 1, 0, false);
                f8c.h(d7c.X5, null, ip5Var);
                kw4Var2 = ip5Var;
            } else if (i == 3) {
                ?? iw4Var = new iw4(lw4Var.getContext());
                f8c.h(d7c.X5, null, iw4Var);
                kw4Var2 = iw4Var;
            }
            kw4Var = kw4Var2;
        }
        return new vo9(kw4Var);
    }
}
