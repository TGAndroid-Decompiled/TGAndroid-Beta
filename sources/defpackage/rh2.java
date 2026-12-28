package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class rh2 implements jq6, u3a {
    public final th2 a;

    public rh2(th2 th2Var) {
        this.a = th2Var;
    }

    @Override
    public final xo6 L0() {
        return null;
    }

    @Override
    public final boolean b(kq6 kq6Var, boolean z) {
        int intValue = ((Integer) kq6Var.getTag()).intValue();
        th2 th2Var = this.a;
        TLObject E = th2Var.E(intValue);
        if (E instanceof TLRPC.ChannelParticipant) {
            return th2Var.H.q0((TLRPC.ChannelParticipant) E, !z, kq6Var);
        }
        return false;
    }

    @Override
    public final boolean l1(int i) {
        return true;
    }

    @Override
    public final void q(int i) {
        th2 th2Var = this.a;
        uh2 uh2Var = th2Var.H;
        if (!th2Var.h.e()) {
            int i2 = th2Var.r;
            th2Var.f();
            if (th2Var.r > i2) {
                uh2Var.K0(i2);
            }
            if (!th2Var.s && th2Var.r == 0 && i != 0) {
                uh2Var.b.e(false, true);
            }
        }
    }

    @Override
    public final xo6 r0() {
        return null;
    }

    @Override
    public final void F1(ArrayList arrayList) {
    }
}
