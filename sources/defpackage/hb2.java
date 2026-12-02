package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class hb2 extends lc9 {
    public final ib2 c;

    public hb2(ib2 ib2Var) {
        this.c = ib2Var;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        if (pd9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.i3.O.size() + 2;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i <= this.c.i3.O.size()) {
            return 1;
        }
        return 2;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        ib2 ib2Var = this.c;
        jb2 jb2Var = ib2Var.i3;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 != 0) {
            boolean z = true;
            if (i2 != 1) {
                if (i2 == 2) {
                    ((grb) view).setText(pf6.M0(2131743284, null));
                    return;
                }
                return;
            }
            TLRPC.TL_username tL_username = (TLRPC.TL_username) jb2Var.O.get(i - 1);
            sf1 sf1Var = (sf1) view;
            if (sf1Var.I) {
                jb2Var.P = null;
            }
            if (i >= jb2Var.O.size()) {
                z = false;
            }
            sf1Var.a(tL_username, z, false, 0L);
            if (tL_username != null && tL_username.editable) {
                jb2Var.P = sf1Var;
                return;
            }
            return;
        }
        gj5 gj5Var = (gj5) view;
        vub.h(xtb.d6, ib2Var.o2, gj5Var);
        gj5Var.setText(pf6.M0(2131743285, null));
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        ib2 ib2Var = this.c;
        stb stbVar = ib2Var.o2;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                return new pd9(new grb(12, stbVar, ib2Var.getContext()));
            }
            return new pd9(new of1(this, ib2Var.getContext(), stbVar));
        }
        return new pd9(new gj5(ib2Var.getContext(), stbVar));
    }
}
