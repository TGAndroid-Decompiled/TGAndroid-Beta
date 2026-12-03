package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class oh2 implements jn6, a1a {
    public final qh2 a;

    public oh2(qh2 qh2Var) {
        this.a = qh2Var;
    }

    @Override
    public final boolean C1(int i) {
        return true;
    }

    @Override
    public final zl6 D0() {
        return null;
    }

    @Override
    public final boolean a(kn6 kn6Var, boolean z) {
        int intValue = ((Integer) kn6Var.getTag()).intValue();
        qh2 qh2Var = this.a;
        TLObject E = qh2Var.E(intValue);
        if (E instanceof TLRPC.ChannelParticipant) {
            return qh2Var.E.i0((TLRPC.ChannelParticipant) E, !z, kn6Var);
        }
        return false;
    }

    @Override
    public final zl6 a1() {
        return null;
    }

    @Override
    public final void o(int i) {
        qh2 qh2Var = this.a;
        rh2 rh2Var = qh2Var.E;
        if (!qh2Var.h.e()) {
            int i2 = qh2Var.r;
            qh2Var.f();
            if (qh2Var.r > i2) {
                rh2Var.C0(i2);
            }
            if (!qh2Var.s && qh2Var.r == 0 && i != 0) {
                rh2Var.b.e(false, true);
            }
        }
    }

    @Override
    public final void X1(ArrayList arrayList) {
    }
}
