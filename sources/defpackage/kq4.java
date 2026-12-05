package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.tl.TL_chatlists;
public final class kq4 extends sd9 {
    public final rq4 c;

    public kq4(rq4 rq4Var) {
        this.c = rq4Var;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        if (ue9Var.f == 2) {
            int b = ue9Var.b();
            rq4 rq4Var = this.c;
            if (b >= rq4Var.i2 && ue9Var.b() <= rq4Var.j2) {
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
        rq4 rq4Var = this.c;
        if (i != rq4Var.g2 && i != rq4Var.k2 && i != rq4Var.o2) {
            if (i != rq4Var.h2 && i != rq4Var.l2) {
                return 2;
            }
            return 3;
        }
        return 1;
    }

    @Override
    public final void t(defpackage.ue9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kq4.t(ue9, int):void");
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        qq4 qq4Var;
        qq4 qq4Var2;
        boolean z;
        rq4 rq4Var = this.c;
        if (i == 0) {
            Context context = rq4Var.getContext();
            if (!(rq4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) && rq4Var.R1 == null) {
                z = false;
            } else {
                z = true;
            }
            qq4Var = new qq4(rq4Var, context, z, rq4Var.W1, rq4Var.U1, rq4Var.V1);
            rq4Var.e2 = qq4Var;
        } else {
            qq4Var = null;
            if (i == 1) {
                ?? tsbVar = new tsb(rq4Var.getContext());
                jwb.h(lvb.a7, null, tsbVar);
                qq4Var2 = tsbVar;
            } else if (i == 2) {
                ?? dh5Var = new dh5(rq4Var.getContext(), 1, 0, false);
                jwb.h(lvb.d6, null, dh5Var);
                qq4Var2 = dh5Var;
            } else if (i == 3) {
                ?? oq4Var = new oq4(rq4Var.getContext());
                jwb.h(lvb.d6, null, oq4Var);
                qq4Var2 = oq4Var;
            }
            qq4Var = qq4Var2;
        }
        return new ue9(qq4Var);
    }
}
