package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class ua2 extends tb9 {
    public final va2 c;

    public ua2(va2 va2Var) {
        this.c = va2Var;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        if (zc9Var.f == 1) {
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
    public final void t(zc9 zc9Var, int i) {
        va2 va2Var = this.c;
        wa2 wa2Var = va2Var.i3;
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        if (i2 != 0) {
            boolean z = true;
            if (i2 != 1) {
                if (i2 == 2) {
                    ((nqb) view).setText(ue6.M0(2131743285, null));
                    return;
                }
                return;
            }
            TLRPC.TL_username tL_username = (TLRPC.TL_username) wa2Var.O.get(i - 1);
            ff1 ff1Var = (ff1) view;
            if (ff1Var.I) {
                wa2Var.P = null;
            }
            if (i >= wa2Var.O.size()) {
                z = false;
            }
            ff1Var.a(tL_username, z, false, 0L);
            if (tL_username != null && tL_username.editable) {
                wa2Var.P = ff1Var;
                return;
            }
            return;
        }
        li5 li5Var = (li5) view;
        cub.h(etb.d6, va2Var.o2, li5Var);
        li5Var.setText(ue6.M0(2131743286, null));
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        va2 va2Var = this.c;
        atb atbVar = va2Var.o2;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                return new zc9(new nqb(12, atbVar, va2Var.getContext()));
            }
            return new zc9(new bf1(this, va2Var.getContext(), atbVar));
        }
        return new zc9(new li5(va2Var.getContext(), atbVar));
    }
}
