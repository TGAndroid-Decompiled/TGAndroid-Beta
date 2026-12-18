package defpackage;

import org.telegram.tgnet.TLRPC;
public final class oe2 implements as4 {
    public final bf2 a;

    public oe2(bf2 bf2Var) {
        this.a = bf2Var;
    }

    @Override
    public final boolean mo23run() {
        TLRPC.Message message;
        lo5 lo5Var;
        bf2 bf2Var = this.a;
        ug7 ug7Var = bf2Var.W5;
        if (ug7Var != null && (message = ug7Var.k) != null) {
            if (ug7Var.D != 29 || ((lo5Var = bf2Var.d6) != null && lo5Var.i)) {
                if ((message.noforwards && !ug7.h3(message)) || bf2Var.W5.X4() || bf2Var.W5.C2()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }
}
