package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ht1 implements rs7 {
    public final boolean a;
    public final it1 b;

    public ht1(it1 it1Var, boolean z) {
        this.b = it1Var;
        this.a = z;
    }

    @Override
    public final void p(boolean z) {
        rx1 rx1Var = this.b.b;
        if (z) {
            TLRPC.User user = rx1Var.f;
            boolean z2 = this.a;
            if (user != null || z2) {
                at7 messagesStorage = rx1Var.getMessagesStorage();
                messagesStorage.a.b(new as7(messagesStorage, rx1Var.q6, new gt1((byte) 1, this, z2), (byte) 0));
                return;
            }
        }
        rx1Var.Sa(rx1Var.w4, z);
    }
}
