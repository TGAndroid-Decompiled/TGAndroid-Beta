package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.tl.TL_chatlists;
public final class sq4 extends gf9 {
    public final zq4 c;

    public sq4(zq4 zq4Var) {
        this.c = zq4Var;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        if (ig9Var.f == 2) {
            int b = ig9Var.b();
            zq4 zq4Var = this.c;
            if (b >= zq4Var.i2 && ig9Var.b() <= zq4Var.j2) {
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
        zq4 zq4Var = this.c;
        if (i != zq4Var.g2 && i != zq4Var.k2 && i != zq4Var.o2) {
            if (i != zq4Var.h2 && i != zq4Var.l2) {
                return 2;
            }
            return 3;
        }
        return 1;
    }

    @Override
    public final void t(defpackage.ig9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sq4.t(ig9, int):void");
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        yq4 yq4Var;
        yq4 yq4Var2;
        boolean z;
        zq4 zq4Var = this.c;
        if (i == 0) {
            Context context = zq4Var.getContext();
            if (!(zq4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) && zq4Var.R1 == null) {
                z = false;
            } else {
                z = true;
            }
            yq4Var = new yq4(zq4Var, context, z, zq4Var.W1, zq4Var.U1, zq4Var.V1);
            zq4Var.e2 = yq4Var;
        } else {
            yq4Var = null;
            if (i == 1) {
                ?? wtbVar = new wtb(zq4Var.getContext());
                lxb.h(nwb.a7, null, wtbVar);
                yq4Var2 = wtbVar;
            } else if (i == 2) {
                ?? ni5Var = new ni5(zq4Var.getContext(), 1, 0, false);
                lxb.h(nwb.d6, null, ni5Var);
                yq4Var2 = ni5Var;
            } else if (i == 3) {
                ?? wq4Var = new wq4(zq4Var.getContext());
                lxb.h(nwb.d6, null, wq4Var);
                yq4Var2 = wq4Var;
            }
            yq4Var = yq4Var2;
        }
        return new ig9(yq4Var);
    }
}
