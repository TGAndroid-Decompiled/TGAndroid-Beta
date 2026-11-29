package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class eh2 implements kl6, jy9 {
    public final gh2 a;

    public eh2(gh2 gh2Var) {
        this.a = gh2Var;
    }

    @Override
    public final boolean C1(int i) {
        return true;
    }

    @Override
    public final zj6 D0() {
        return null;
    }

    @Override
    public final boolean a(ll6 ll6Var, boolean z) {
        int intValue = ((Integer) ll6Var.getTag()).intValue();
        gh2 gh2Var = this.a;
        TLObject E = gh2Var.E(intValue);
        if (E instanceof TLRPC.ChannelParticipant) {
            return gh2Var.E.i0((TLRPC.ChannelParticipant) E, !z, ll6Var);
        }
        return false;
    }

    @Override
    public final zj6 a1() {
        return null;
    }

    @Override
    public final void p(int i) {
        gh2 gh2Var = this.a;
        hh2 hh2Var = gh2Var.E;
        if (!gh2Var.h.e()) {
            int i2 = gh2Var.r;
            gh2Var.f();
            if (gh2Var.r > i2) {
                hh2Var.C0(i2);
            }
            if (!gh2Var.s && gh2Var.r == 0 && i != 0) {
                hh2Var.b.e(false, true);
            }
        }
    }

    @Override
    public final void X1(ArrayList arrayList) {
    }
}
