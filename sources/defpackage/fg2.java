package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fg2 implements mn6, rz9 {
    public final hg2 a;

    public fg2(hg2 hg2Var) {
        this.a = hg2Var;
    }

    @Override
    public final bm6 V() {
        return null;
    }

    @Override
    public final boolean b(nn6 nn6Var, boolean z) {
        int intValue = ((Integer) nn6Var.getTag()).intValue();
        hg2 hg2Var = this.a;
        TLObject E = hg2Var.E(intValue);
        if (E instanceof TLRPC.ChannelParticipant) {
            return hg2Var.H.p0((TLRPC.ChannelParticipant) E, !z, nn6Var);
        }
        return false;
    }

    @Override
    public final boolean k1(int i) {
        return true;
    }

    @Override
    public final bm6 o0() {
        return null;
    }

    @Override
    public final void r(int i) {
        hg2 hg2Var = this.a;
        ig2 ig2Var = hg2Var.H;
        if (!hg2Var.h.e()) {
            int i2 = hg2Var.r;
            hg2Var.f();
            if (hg2Var.r > i2) {
                ig2Var.K0(i2);
            }
            if (!hg2Var.s && hg2Var.r == 0 && i != 0) {
                ig2Var.b.e(false, true);
            }
        }
    }

    @Override
    public final void p1(ArrayList arrayList) {
    }
}
