package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class sb2 extends dg9 {
    public final tb2 c;

    public sb2(tb2 tb2Var) {
        this.c = tb2Var;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        if (fh9Var.f == 1) {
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
    public final void t(fh9 fh9Var, int i) {
        tb2 tb2Var = this.c;
        ub2 ub2Var = tb2Var.j3;
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        if (i2 != 0) {
            boolean z = true;
            if (i2 != 1) {
                if (i2 == 2) {
                    ((ovb) view).setText(ii6.M0(2131743201, null));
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
        wl5 wl5Var = (wl5) view;
        gzb.h(eyb.X5, tb2Var.o2, wl5Var);
        wl5Var.setText(ii6.M0(2131743202, null));
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        tb2 tb2Var = this.c;
        ayb aybVar = tb2Var.o2;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                return new fh9(new ovb(12, aybVar, tb2Var.getContext()));
            }
            return new fh9(new ag1(this, tb2Var.getContext(), aybVar));
        }
        return new fh9(new wl5(tb2Var.getContext(), aybVar));
    }
}
