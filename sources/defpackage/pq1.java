package defpackage;

import org.telegram.tgnet.TLRPC;
public final class pq1 implements jg7 {
    public final boolean a;
    public final qq1 b;

    public pq1(qq1 qq1Var, boolean z) {
        this.b = qq1Var;
        this.a = z;
    }

    @Override
    public final void A(boolean z) {
        cv1 cv1Var = this.b.b;
        if (z) {
            TLRPC.User user = cv1Var.f;
            boolean z2 = this.a;
            if (user != null || z2) {
                rg7 messagesStorage = cv1Var.getMessagesStorage();
                messagesStorage.a.c(new sf7(messagesStorage, cv1Var.l6, new oq1((byte) 1, this, z2), (byte) 0));
                return;
            }
        }
        cv1Var.Ha(cv1Var.s4, z);
    }
}
