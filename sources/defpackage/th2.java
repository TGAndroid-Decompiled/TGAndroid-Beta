package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class th2 implements bo6, t2a {
    public final vh2 a;

    public th2(vh2 vh2Var) {
        this.a = vh2Var;
    }

    @Override
    public final qm6 C0() {
        return null;
    }

    @Override
    public final qm6 V0() {
        return null;
    }

    @Override
    public final boolean c(co6 co6Var, boolean z) {
        int intValue = ((Integer) co6Var.getTag()).intValue();
        vh2 vh2Var = this.a;
        TLObject E = vh2Var.E(intValue);
        if (E instanceof TLRPC.ChannelParticipant) {
            return vh2Var.E.i0((TLRPC.ChannelParticipant) E, !z, co6Var);
        }
        return false;
    }

    @Override
    public final void p(int i) {
        vh2 vh2Var = this.a;
        wh2 wh2Var = vh2Var.E;
        if (!vh2Var.h.e()) {
            int i2 = vh2Var.r;
            vh2Var.f();
            if (vh2Var.r > i2) {
                wh2Var.C0(i2);
            }
            if (!vh2Var.s && vh2Var.r == 0 && i != 0) {
                wh2Var.b.e(false, true);
            }
        }
    }

    @Override
    public final boolean s1(int i) {
        return true;
    }

    @Override
    public final void W1(ArrayList arrayList) {
    }
}
