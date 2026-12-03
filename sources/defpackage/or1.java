package defpackage;

import org.telegram.tgnet.TLRPC;
public final class or1 implements fj7 {
    public final boolean a;
    public final pr1 b;

    public or1(pr1 pr1Var, boolean z) {
        this.b = pr1Var;
        this.a = z;
    }

    @Override
    public final void i(boolean z) {
        bw1 bw1Var = this.b.b;
        if (z) {
            TLRPC.User user = bw1Var.f;
            boolean z2 = this.a;
            if (user != null || z2) {
                oj7 messagesStorage = bw1Var.getMessagesStorage();
                messagesStorage.a.c(new pi7(messagesStorage, bw1Var.l6, new nr1((byte) 1, this, z2), (byte) 0));
                return;
            }
        }
        bw1Var.Ha(bw1Var.s4, z);
    }
}
