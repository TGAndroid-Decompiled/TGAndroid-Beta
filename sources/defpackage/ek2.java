package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ek2 implements rw6, nda {
    public final gk2 a;

    public ek2(gk2 gk2Var) {
        this.a = gk2Var;
    }

    @Override
    public final fv6 F() {
        return null;
    }

    @Override
    public final fv6 H() {
        return null;
    }

    @Override
    public final boolean J(int i) {
        return true;
    }

    @Override
    public final boolean c(sw6 sw6Var, boolean z) {
        int intValue = ((Integer) sw6Var.getTag()).intValue();
        gk2 gk2Var = this.a;
        TLObject E = gk2Var.E(intValue);
        if (E instanceof TLRPC.ChannelParticipant) {
            return gk2Var.H.q0((TLRPC.ChannelParticipant) E, !z, sw6Var);
        }
        return false;
    }

    @Override
    public final void k(int i) {
        gk2 gk2Var = this.a;
        hk2 hk2Var = gk2Var.H;
        if (!gk2Var.h.e()) {
            int i2 = gk2Var.r;
            gk2Var.f();
            if (gk2Var.r > i2) {
                hk2Var.K0(i2);
            }
            if (!gk2Var.s && gk2Var.r == 0 && i != 0) {
                hk2Var.b.e(false, true);
            }
        }
    }

    @Override
    public final void L(ArrayList arrayList) {
    }
}
