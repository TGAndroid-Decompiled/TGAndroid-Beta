package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.tl.TL_chatlists;
public final class qq4 extends xe9 {
    public final xq4 c;

    public qq4(xq4 xq4Var) {
        this.c = xq4Var;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        if (zf9Var.f == 2) {
            int b = zf9Var.b();
            xq4 xq4Var = this.c;
            if (b >= xq4Var.i2 && zf9Var.b() <= xq4Var.j2) {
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
        xq4 xq4Var = this.c;
        if (i != xq4Var.g2 && i != xq4Var.k2 && i != xq4Var.o2) {
            if (i != xq4Var.h2 && i != xq4Var.l2) {
                return 2;
            }
            return 3;
        }
        return 1;
    }

    @Override
    public final void t(defpackage.zf9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qq4.t(zf9, int):void");
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        wq4 wq4Var;
        wq4 wq4Var2;
        boolean z;
        xq4 xq4Var = this.c;
        if (i == 0) {
            Context context = xq4Var.getContext();
            if (!(xq4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) && xq4Var.R1 == null) {
                z = false;
            } else {
                z = true;
            }
            wq4Var = new wq4(xq4Var, context, z, xq4Var.W1, xq4Var.U1, xq4Var.V1);
            xq4Var.e2 = wq4Var;
        } else {
            wq4Var = null;
            if (i == 1) {
                ?? rtbVar = new rtb(xq4Var.getContext());
                hxb.h(jwb.a7, null, rtbVar);
                wq4Var2 = rtbVar;
            } else if (i == 2) {
                ?? mi5Var = new mi5(xq4Var.getContext(), 1, 0, false);
                hxb.h(jwb.d6, null, mi5Var);
                wq4Var2 = mi5Var;
            } else if (i == 3) {
                ?? uq4Var = new uq4(xq4Var.getContext());
                hxb.h(jwb.d6, null, uq4Var);
                wq4Var2 = uq4Var;
            }
            wq4Var = wq4Var2;
        }
        return new zf9(wq4Var);
    }
}
