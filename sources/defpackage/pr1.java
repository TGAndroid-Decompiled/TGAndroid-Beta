package defpackage;

import org.telegram.tgnet.TLRPC;
public final class pr1 implements gj7 {
    public final boolean a;
    public final qr1 b;

    public pr1(qr1 qr1Var, boolean z) {
        this.b = qr1Var;
        this.a = z;
    }

    @Override
    public final void i(boolean z) {
        cw1 cw1Var = this.b.b;
        if (z) {
            TLRPC.User user = cw1Var.f;
            boolean z2 = this.a;
            if (user != null || z2) {
                pj7 messagesStorage = cw1Var.getMessagesStorage();
                messagesStorage.a.b(new qi7(messagesStorage, cw1Var.l6, new or1((byte) 1, this, z2), (byte) 0));
                return;
            }
        }
        cw1Var.Ha(cw1Var.s4, z);
    }
}
