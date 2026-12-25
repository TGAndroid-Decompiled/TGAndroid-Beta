package defpackage;

import org.telegram.tgnet.TLRPC;
public final class of2 implements et4 {
    public final dg2 a;

    public of2(dg2 dg2Var) {
        this.a = dg2Var;
    }

    @Override
    public final boolean mo5run() {
        TLRPC.Message message;
        op5 op5Var;
        dg2 dg2Var = this.a;
        qh7 qh7Var = dg2Var.W5;
        if (qh7Var != null && (message = qh7Var.k) != null) {
            if (qh7Var.D != 29 || ((op5Var = dg2Var.d6) != null && op5Var.i)) {
                if ((message.noforwards && !qh7.o3(message)) || dg2Var.W5.e5() || dg2Var.W5.H2()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }
}
