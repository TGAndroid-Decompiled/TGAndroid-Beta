package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class rb2 extends gf9 {
    public final sb2 c;

    public rb2(sb2 sb2Var) {
        this.c = sb2Var;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        if (ig9Var.f == 1) {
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
    public final void t(ig9 ig9Var, int i) {
        sb2 sb2Var = this.c;
        tb2 tb2Var = sb2Var.j3;
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        if (i2 != 0) {
            boolean z = true;
            if (i2 != 1) {
                if (i2 == 2) {
                    ((wtb) view).setText(kh6.M0(2131743231, null));
                    return;
                }
                return;
            }
            TLRPC.TL_username tL_username = (TLRPC.TL_username) tb2Var.O.get(i - 1);
            cg1 cg1Var = (cg1) view;
            if (cg1Var.I) {
                tb2Var.P = null;
            }
            if (i >= tb2Var.O.size()) {
                z = false;
            }
            cg1Var.a(tL_username, z, false, 0L);
            if (tL_username != null && tL_username.editable) {
                tb2Var.P = cg1Var;
                return;
            }
            return;
        }
        zk5 zk5Var = (zk5) view;
        lxb.h(nwb.d6, sb2Var.o2, zk5Var);
        zk5Var.setText(kh6.M0(2131743232, null));
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        sb2 sb2Var = this.c;
        iwb iwbVar = sb2Var.o2;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                return new ig9(new wtb(12, iwbVar, sb2Var.getContext()));
            }
            return new ig9(new yf1(this, sb2Var.getContext(), iwbVar));
        }
        return new ig9(new zk5(sb2Var.getContext(), iwbVar));
    }
}
