package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ig2 implements tl6, iz9 {
    public final kg2 a;

    public ig2(kg2 kg2Var) {
        this.a = kg2Var;
    }

    @Override
    public final boolean C1(int i) {
        return true;
    }

    @Override
    public final ik6 D0() {
        return null;
    }

    @Override
    public final ik6 Z0() {
        return null;
    }

    @Override
    public final boolean a(ul6 ul6Var, boolean z) {
        int intValue = ((Integer) ul6Var.getTag()).intValue();
        kg2 kg2Var = this.a;
        TLObject E = kg2Var.E(intValue);
        if (E instanceof TLRPC.ChannelParticipant) {
            return kg2Var.E.h0((TLRPC.ChannelParticipant) E, !z, ul6Var);
        }
        return false;
    }

    @Override
    public final void p(int i) {
        kg2 kg2Var = this.a;
        lg2 lg2Var = kg2Var.E;
        if (!kg2Var.h.e()) {
            int i2 = kg2Var.r;
            kg2Var.f();
            if (kg2Var.r > i2) {
                lg2Var.B0(i2);
            }
            if (!kg2Var.s && kg2Var.r == 0 && i != 0) {
                lg2Var.b.e(false, true);
            }
        }
    }

    @Override
    public final void X1(ArrayList arrayList) {
    }
}
