package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.tl.TL_chatlists;
public final class gw4 extends to9 {
    public final nw4 c;

    public gw4(nw4 nw4Var) {
        this.c = nw4Var;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        if (vp9Var.f == 2) {
            int b = vp9Var.b();
            nw4 nw4Var = this.c;
            if (b >= nw4Var.l2 && vp9Var.b() <= nw4Var.m2) {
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
        nw4 nw4Var = this.c;
        if (i != nw4Var.j2 && i != nw4Var.n2 && i != nw4Var.r2) {
            if (i != nw4Var.k2 && i != nw4Var.o2) {
                return 2;
            }
            return 3;
        }
        return 1;
    }

    @Override
    public final void t(defpackage.vp9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw4.t(vp9, int):void");
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        mw4 mw4Var;
        mw4 mw4Var2;
        boolean z;
        nw4 nw4Var = this.c;
        if (i == 0) {
            Context context = nw4Var.getContext();
            if (!(nw4Var.T1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) && nw4Var.U1 == null) {
                z = false;
            } else {
                z = true;
            }
            mw4Var = new mw4(nw4Var, context, z, nw4Var.Z1, nw4Var.X1, nw4Var.Y1);
            nw4Var.h2 = mw4Var;
        } else {
            mw4Var = null;
            if (i == 1) {
                ?? s5cVar = new s5c(nw4Var.getContext());
                n9c.h(l8c.U6, null, s5cVar);
                mw4Var2 = s5cVar;
            } else if (i == 2) {
                ?? mp5Var = new mp5(nw4Var.getContext(), 1, 0, false);
                n9c.h(l8c.X5, null, mp5Var);
                mw4Var2 = mp5Var;
            } else if (i == 3) {
                ?? kw4Var = new kw4(nw4Var.getContext());
                n9c.h(l8c.X5, null, kw4Var);
                mw4Var2 = kw4Var;
            }
            mw4Var = mw4Var2;
        }
        return new vp9(mw4Var);
    }
}
