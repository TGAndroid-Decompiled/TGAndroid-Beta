package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class oh2 implements vn6, i2a {
    public final qh2 a;

    public oh2(qh2 qh2Var) {
        this.a = qh2Var;
    }

    @Override
    public final boolean D1(int i) {
        return true;
    }

    @Override
    public final lm6 E0() {
        return null;
    }

    @Override
    public final lm6 c1() {
        return null;
    }

    @Override
    public final boolean d(wn6 wn6Var, boolean z) {
        int intValue = ((Integer) wn6Var.getTag()).intValue();
        qh2 qh2Var = this.a;
        TLObject E = qh2Var.E(intValue);
        if (E instanceof TLRPC.ChannelParticipant) {
            return qh2Var.E.i0((TLRPC.ChannelParticipant) E, !z, wn6Var);
        }
        return false;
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
    public final void Y1(ArrayList arrayList) {
    }
}
