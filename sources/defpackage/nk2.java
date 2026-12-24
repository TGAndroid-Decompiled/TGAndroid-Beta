package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class nk2 implements xw6, vda {
    public final pk2 a;

    public nk2(pk2 pk2Var) {
        this.a = pk2Var;
    }

    @Override
    public final mv6 H0() {
        return null;
    }

    @Override
    public final boolean c(yw6 yw6Var, boolean z) {
        int intValue = ((Integer) yw6Var.getTag()).intValue();
        pk2 pk2Var = this.a;
        TLObject E = pk2Var.E(intValue);
        if (E instanceof TLRPC.ChannelParticipant) {
            return pk2Var.H.p0((TLRPC.ChannelParticipant) E, !z, yw6Var);
        }
        return false;
    }

    @Override
    public final boolean i1(int i) {
        return true;
    }

    @Override
    public final void l(int i) {
        pk2 pk2Var = this.a;
        qk2 qk2Var = pk2Var.H;
        if (!pk2Var.h.e()) {
            int i2 = pk2Var.r;
            pk2Var.f();
            if (pk2Var.r > i2) {
                qk2Var.K0(i2);
            }
            if (!pk2Var.s && pk2Var.r == 0 && i != 0) {
                qk2Var.b.e(false, true);
            }
        }
    }

    @Override
    public final mv6 u0() {
        return null;
    }

    @Override
    public final void l1(ArrayList arrayList) {
    }
}
