package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class sb2 extends cg9 {
    public final tb2 c;

    public sb2(tb2 tb2Var) {
        this.c = tb2Var;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        if (eh9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.j3.O.size() + 2;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i <= this.c.j3.O.size()) {
            return 1;
        }
        return 2;
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        tb2 tb2Var = this.c;
        ub2 ub2Var = tb2Var.j3;
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        if (i2 != 0) {
            boolean z = true;
            if (i2 != 1) {
                if (i2 == 2) {
                    ((mvb) view).setText(hi6.M0(2131743201, null));
                    return;
                }
                return;
            }
            TLRPC.TL_username tL_username = (TLRPC.TL_username) ub2Var.O.get(i - 1);
            eg1 eg1Var = (eg1) view;
            if (eg1Var.I) {
                ub2Var.P = null;
            }
            if (i >= ub2Var.O.size()) {
                z = false;
            }
            eg1Var.a(tL_username, z, false, 0L);
            if (tL_username != null && tL_username.editable) {
                ub2Var.P = eg1Var;
                return;
            }
            return;
        }
        vl5 vl5Var = (vl5) view;
        ezb.h(cyb.X5, tb2Var.o2, vl5Var);
        vl5Var.setText(hi6.M0(2131743202, null));
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        tb2 tb2Var = this.c;
        yxb yxbVar = tb2Var.o2;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                return new eh9(new mvb(12, yxbVar, tb2Var.getContext()));
            }
            return new eh9(new ag1(this, tb2Var.getContext(), yxbVar));
        }
        return new eh9(new vl5(tb2Var.getContext(), yxbVar));
    }
}
