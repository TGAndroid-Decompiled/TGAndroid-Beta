package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class mb2 extends be9 {
    public final nb2 c;

    public mb2(nb2 nb2Var) {
        this.c = nb2Var;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        if (ef9Var.f == 1) {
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
    public final void t(ef9 ef9Var, int i) {
        nb2 nb2Var = this.c;
        ob2 ob2Var = nb2Var.j3;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        if (i2 != 0) {
            boolean z = true;
            if (i2 != 1) {
                if (i2 == 2) {
                    ((atb) view).setText(fg6.M0(2131743240, null));
                    return;
                }
                return;
            }
            TLRPC.TL_username tL_username = (TLRPC.TL_username) ob2Var.O.get(i - 1);
            yf1 yf1Var = (yf1) view;
            if (yf1Var.I) {
                ob2Var.P = null;
            }
            if (i >= ob2Var.O.size()) {
                z = false;
            }
            yf1Var.a(tL_username, z, false, 0L);
            if (tL_username != null && tL_username.editable) {
                ob2Var.P = yf1Var;
                return;
            }
            return;
        }
        vj5 vj5Var = (vj5) view;
        qwb.h(svb.d6, nb2Var.o2, vj5Var);
        vj5Var.setText(fg6.M0(2131743241, null));
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        nb2 nb2Var = this.c;
        nvb nvbVar = nb2Var.o2;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                return new ef9(new atb(12, nvbVar, nb2Var.getContext()));
            }
            return new ef9(new uf1(this, nb2Var.getContext(), nvbVar));
        }
        return new ef9(new vj5(nb2Var.getContext(), nvbVar));
    }
}
