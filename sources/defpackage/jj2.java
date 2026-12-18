package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jj2 implements nv6, hca {
    public final lj2 a;

    public jj2(lj2 lj2Var) {
        this.a = lj2Var;
    }

    @Override
    public final cu6 A0() {
        return null;
    }

    @Override
    public final boolean B1(int i) {
        return true;
    }

    @Override
    public final boolean c(ov6 ov6Var, boolean z) {
        int intValue = ((Integer) ov6Var.getTag()).intValue();
        lj2 lj2Var = this.a;
        TLObject E = lj2Var.E(intValue);
        if (E instanceof TLRPC.ChannelParticipant) {
            return lj2Var.H.p0((TLRPC.ChannelParticipant) E, !z, ov6Var);
        }
        return false;
    }

    @Override
    public final cu6 c1() {
        return null;
    }

    @Override
    public final void o(int i) {
        lj2 lj2Var = this.a;
        mj2 mj2Var = lj2Var.H;
        if (!lj2Var.h.e()) {
            int i2 = lj2Var.r;
            lj2Var.f();
            if (lj2Var.r > i2) {
                mj2Var.K0(i2);
            }
            if (!lj2Var.s && lj2Var.r == 0 && i != 0) {
                mj2Var.b.e(false, true);
            }
        }
    }

    @Override
    public final void V1(ArrayList arrayList) {
    }
}
