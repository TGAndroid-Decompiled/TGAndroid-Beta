package defpackage;

import org.telegram.tgnet.TLRPC;
public final class pf2 implements gt4 {
    public final eg2 a;

    public pf2(eg2 eg2Var) {
        this.a = eg2Var;
    }

    @Override
    public final boolean mo9run() {
        TLRPC.Message message;
        sp5 sp5Var;
        eg2 eg2Var = this.a;
        fi7 fi7Var = eg2Var.W5;
        if (fi7Var != null && (message = fi7Var.k) != null) {
            if (fi7Var.D != 29 || ((sp5Var = eg2Var.d6) != null && sp5Var.i)) {
                if ((message.noforwards && !fi7.o3(message)) || eg2Var.W5.e5() || eg2Var.W5.H2()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }
}
