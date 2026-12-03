package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ph2 implements ln6, b1a {
    public final rh2 a;

    public ph2(rh2 rh2Var) {
        this.a = rh2Var;
    }

    @Override
    public final boolean C1(int i) {
        return true;
    }

    @Override
    public final bm6 D0() {
        return null;
    }

    @Override
    public final boolean a(mn6 mn6Var, boolean z) {
        int intValue = ((Integer) mn6Var.getTag()).intValue();
        rh2 rh2Var = this.a;
        TLObject E = rh2Var.E(intValue);
        if (E instanceof TLRPC.ChannelParticipant) {
            return rh2Var.E.i0((TLRPC.ChannelParticipant) E, !z, mn6Var);
        }
        return false;
    }

    @Override
    public final bm6 a1() {
        return null;
    }

    @Override
    public final void o(int i) {
        rh2 rh2Var = this.a;
        sh2 sh2Var = rh2Var.E;
        if (!rh2Var.h.e()) {
            int i2 = rh2Var.r;
            rh2Var.f();
            if (rh2Var.r > i2) {
                sh2Var.C0(i2);
            }
            if (!rh2Var.s && rh2Var.r == 0 && i != 0) {
                sh2Var.b.e(false, true);
            }
        }
    }

    @Override
    public final void X1(ArrayList arrayList) {
    }
}
