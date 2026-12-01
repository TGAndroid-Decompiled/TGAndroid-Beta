package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class bh2 implements qm6, h0a {
    public final dh2 a;

    public bh2(dh2 dh2Var) {
        this.a = dh2Var;
    }

    @Override
    public final boolean F1(int i) {
        return true;
    }

    @Override
    public final fl6 G0() {
        return null;
    }

    @Override
    public final boolean a(rm6 rm6Var, boolean z) {
        int intValue = ((Integer) rm6Var.getTag()).intValue();
        dh2 dh2Var = this.a;
        TLObject E = dh2Var.E(intValue);
        if (E instanceof TLRPC.ChannelParticipant) {
            return dh2Var.E.h0((TLRPC.ChannelParticipant) E, !z, rm6Var);
        }
        return false;
    }

    @Override
    public final fl6 e1() {
        return null;
    }

    @Override
    public final void o(int i) {
        dh2 dh2Var = this.a;
        eh2 eh2Var = dh2Var.E;
        if (!dh2Var.h.e()) {
            int i2 = dh2Var.r;
            dh2Var.f();
            if (dh2Var.r > i2) {
                eh2Var.B0(i2);
            }
            if (!dh2Var.s && dh2Var.r == 0 && i != 0) {
                eh2Var.b.e(false, true);
            }
        }
    }

    @Override
    public final void a2(ArrayList arrayList) {
    }
}
