package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class hb2 extends kc9 {
    public final ib2 c;

    public hb2(ib2 ib2Var) {
        this.c = ib2Var;
    }

    @Override
    public final boolean D(od9 od9Var) {
        if (od9Var.f == 1) {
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
    public final void t(od9 od9Var, int i) {
        ib2 ib2Var = this.c;
        jb2 jb2Var = ib2Var.i3;
        int i2 = od9Var.f;
        View view = od9Var.a;
        if (i2 != 0) {
            boolean z = true;
            if (i2 != 1) {
                if (i2 == 2) {
                    ((frb) view).setText(of6.M0(2131743284, null));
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
        fj5 fj5Var = (fj5) view;
        uub.h(wtb.d6, ib2Var.o2, fj5Var);
        fj5Var.setText(of6.M0(2131743285, null));
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        ib2 ib2Var = this.c;
        rtb rtbVar = ib2Var.o2;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                return new od9(new frb(12, rtbVar, ib2Var.getContext()));
            }
            return new od9(new of1(this, ib2Var.getContext(), rtbVar));
        }
        return new od9(new fj5(ib2Var.getContext(), rtbVar));
    }
}
