package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gi2 implements gq6, r4a {
    public final ii2 a;

    public gi2(ii2 ii2Var) {
        this.a = ii2Var;
    }

    @Override
    public final wo6 S0() {
        return null;
    }

    @Override
    public final boolean T1(int i) {
        return true;
    }

    @Override
    public final boolean d(hq6 hq6Var, boolean z) {
        int intValue = ((Integer) hq6Var.getTag()).intValue();
        ii2 ii2Var = this.a;
        TLObject E = ii2Var.E(intValue);
        if (E instanceof TLRPC.ChannelParticipant) {
            return ii2Var.E.j0((TLRPC.ChannelParticipant) E, !z, hq6Var);
        }
        return false;
    }

    @Override
    public final void s(int i) {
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
    public final wo6 u1() {
        return null;
    }

    @Override
    public final void l2(ArrayList arrayList) {
    }
}
