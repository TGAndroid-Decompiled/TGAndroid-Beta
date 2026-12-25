package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class lk2 implements vw6, vca {
    public final nk2 a;

    public lk2(nk2 nk2Var) {
        this.a = nk2Var;
    }

    @Override
    public final jv6 G0() {
        return null;
    }

    @Override
    public final boolean c(ww6 ww6Var, boolean z) {
        int intValue = ((Integer) ww6Var.getTag()).intValue();
        nk2 nk2Var = this.a;
        TLObject E = nk2Var.E(intValue);
        if (E instanceof TLRPC.ChannelParticipant) {
            return nk2Var.H.p0((TLRPC.ChannelParticipant) E, !z, ww6Var);
        }
        return false;
    }

    @Override
    public final boolean h1(int i) {
        return true;
    }

    @Override
    public final void l(int i) {
        nk2 nk2Var = this.a;
        ok2 ok2Var = nk2Var.H;
        if (!nk2Var.h.e()) {
            int i2 = nk2Var.r;
            nk2Var.f();
            if (nk2Var.r > i2) {
                ok2Var.K0(i2);
            }
            if (!nk2Var.s && nk2Var.r == 0 && i != 0) {
                ok2Var.b.e(false, true);
            }
        }
    }

    @Override
    public final jv6 t0() {
        return null;
    }

    @Override
    public final void k1(ArrayList arrayList) {
    }
}
