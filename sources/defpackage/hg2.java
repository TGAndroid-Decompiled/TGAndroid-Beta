package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hg2 implements pk6, by9 {
    public final jg2 a;

    public hg2(jg2 jg2Var) {
        this.a = jg2Var;
    }

    @Override
    public final boolean C1(int i) {
        return true;
    }

    @Override
    public final ej6 D0() {
        return null;
    }

    @Override
    public final ej6 Z0() {
        return null;
    }

    @Override
    public final boolean a(qk6 qk6Var, boolean z) {
        int intValue = ((Integer) qk6Var.getTag()).intValue();
        jg2 jg2Var = this.a;
        TLObject E = jg2Var.E(intValue);
        if (E instanceof TLRPC.ChannelParticipant) {
            return jg2Var.E.g0((TLRPC.ChannelParticipant) E, !z, qk6Var);
        }
        return false;
    }

    @Override
    public final void p(int i) {
        jg2 jg2Var = this.a;
        kg2 kg2Var = jg2Var.E;
        if (!jg2Var.h.e()) {
            int i2 = jg2Var.r;
            jg2Var.f();
            if (jg2Var.r > i2) {
                kg2Var.B0(i2);
            }
            if (!jg2Var.s && jg2Var.r == 0 && i != 0) {
                kg2Var.b.e(false, true);
            }
        }
    }

    @Override
    public final void X1(ArrayList arrayList) {
    }
}
