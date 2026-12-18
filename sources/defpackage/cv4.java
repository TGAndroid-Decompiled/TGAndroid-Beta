package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.tl.TL_chatlists;
public final class cv4 extends an9 {
    public final jv4 c;

    public cv4(jv4 jv4Var) {
        this.c = jv4Var;
    }

    @Override
    public final boolean D(co9 co9Var) {
        if (co9Var.f == 2) {
            int b = co9Var.b();
            jv4 jv4Var = this.c;
            if (b >= jv4Var.l2 && co9Var.b() <= jv4Var.m2) {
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
        jv4 jv4Var = this.c;
        if (i != jv4Var.j2 && i != jv4Var.n2 && i != jv4Var.r2) {
            if (i != jv4Var.k2 && i != jv4Var.o2) {
                return 2;
            }
            return 3;
        }
        return 1;
    }

    @Override
    public final void t(defpackage.co9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv4.t(co9, int):void");
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        iv4 iv4Var;
        iv4 iv4Var2;
        boolean z;
        jv4 jv4Var = this.c;
        if (i == 0) {
            Context context = jv4Var.getContext();
            if (!(jv4Var.T1 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) && jv4Var.U1 == null) {
                z = false;
            } else {
                z = true;
            }
            iv4Var = new iv4(jv4Var, context, z, jv4Var.Z1, jv4Var.X1, jv4Var.Y1);
            jv4Var.h2 = iv4Var;
        } else {
            iv4Var = null;
            if (i == 1) {
                ?? r3cVar = new r3c(jv4Var.getContext());
                m7c.h(j6c.U6, null, r3cVar);
                iv4Var2 = r3cVar;
            } else if (i == 2) {
                ?? fo5Var = new fo5(jv4Var.getContext(), 1, 0, false);
                m7c.h(j6c.X5, null, fo5Var);
                iv4Var2 = fo5Var;
            } else if (i == 3) {
                ?? gv4Var = new gv4(jv4Var.getContext());
                m7c.h(j6c.X5, null, gv4Var);
                iv4Var2 = gv4Var;
            }
            iv4Var = iv4Var2;
        }
        return new co9(iv4Var);
    }
}
