package defpackage;

import org.telegram.tgnet.TLRPC;
public final class br1 implements mi7 {
    public final boolean a;
    public final cr1 b;

    public br1(cr1 cr1Var, boolean z) {
        this.b = cr1Var;
        this.a = z;
    }

    @Override
    public final void i(boolean z) {
        ov1 ov1Var = this.b.b;
        if (z) {
            TLRPC.User user = ov1Var.f;
            boolean z2 = this.a;
            if (user != null || z2) {
                vi7 messagesStorage = ov1Var.getMessagesStorage();
                messagesStorage.a.c(new vh7(messagesStorage, ov1Var.l6, new ar1((byte) 1, this, z2), (byte) 0));
                return;
            }
        }
        ov1Var.Ha(ov1Var.s4, z);
    }
}
