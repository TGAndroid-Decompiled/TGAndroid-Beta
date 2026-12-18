package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ps1 implements jr7 {
    public final boolean a;
    public final qs1 b;

    public ps1(qs1 qs1Var, boolean z) {
        this.b = qs1Var;
        this.a = z;
    }

    @Override
    public final void m(boolean z) {
        zw1 zw1Var = this.b.b;
        if (z) {
            TLRPC.User user = zw1Var.f;
            boolean z2 = this.a;
            if (user != null || z2) {
                sr7 messagesStorage = zw1Var.getMessagesStorage();
                messagesStorage.a.b(new uq7(messagesStorage, zw1Var.o6, new os1((byte) 1, this, z2), (byte) 0));
                return;
            }
        }
        zw1Var.La(zw1Var.v4, z);
    }
}
