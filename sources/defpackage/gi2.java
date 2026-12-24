package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gi2 implements wq6, l6a {
    public final ii2 a;

    public gi2(ii2 ii2Var) {
        this.a = ii2Var;
    }

    @Override
    public final boolean M1(int i) {
        return true;
    }

    @Override
    public final kp6 N0() {
        return null;
    }

    @Override
    public final boolean c(xq6 xq6Var, boolean z) {
        int intValue = ((Integer) xq6Var.getTag()).intValue();
        ii2 ii2Var = this.a;
        TLObject E = ii2Var.E(intValue);
        if (E instanceof TLRPC.ChannelParticipant) {
            return ii2Var.E.i0((TLRPC.ChannelParticipant) E, !z, xq6Var);
        }
        return false;
    }

    @Override
    public final kp6 m1() {
        return null;
    }

    @Override
    public final void q(int i) {
        ii2 ii2Var = this.a;
        ji2 ji2Var = ii2Var.E;
        if (!ii2Var.h.e()) {
            int i2 = ii2Var.r;
            ii2Var.f();
            if (ii2Var.r > i2) {
                ji2Var.D0(i2);
            }
            if (!ii2Var.s && ii2Var.r == 0 && i != 0) {
                ji2Var.b.e(false, true);
            }
        }
    }

    @Override
    public final void k2(ArrayList arrayList) {
    }
}
