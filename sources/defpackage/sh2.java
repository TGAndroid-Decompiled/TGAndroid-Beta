package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sh2 implements er6, p5a {
    public final uh2 a;

    public sh2(uh2 uh2Var) {
        this.a = uh2Var;
    }

    @Override
    public final sp6 X0() {
        return null;
    }

    @Override
    public final boolean b(fr6 fr6Var, boolean z) {
        int intValue = ((Integer) fr6Var.getTag()).intValue();
        uh2 uh2Var = this.a;
        TLObject E = uh2Var.E(intValue);
        if (E instanceof TLRPC.ChannelParticipant) {
            return uh2Var.H.q0((TLRPC.ChannelParticipant) E, !z, fr6Var);
        }
        return false;
    }

    @Override
    public final void q(int i) {
        uh2 uh2Var = this.a;
        vh2 vh2Var = uh2Var.H;
        if (!uh2Var.h.e()) {
            int i2 = uh2Var.r;
            uh2Var.f();
            if (uh2Var.r > i2) {
                vh2Var.K0(i2);
            }
            if (!uh2Var.s && uh2Var.r == 0 && i != 0) {
                vh2Var.b.e(false, true);
            }
        }
    }

    @Override
    public final boolean q1(int i) {
        return true;
    }

    @Override
    public final sp6 t0() {
        return null;
    }

    @Override
    public final void H1(ArrayList arrayList) {
    }
}
