package defpackage;

import org.telegram.tgnet.TLRPC;
public final class nr1 implements fh7 {
    public final boolean a;
    public final or1 b;

    public nr1(or1 or1Var, boolean z) {
        this.b = or1Var;
        this.a = z;
    }

    @Override
    public final void A(boolean z) {
        zv1 zv1Var = this.b.b;
        if (z) {
            TLRPC.User user = zv1Var.f;
            boolean z2 = this.a;
            if (user != null || z2) {
                nh7 messagesStorage = zv1Var.getMessagesStorage();
                messagesStorage.a.c(new og7(messagesStorage, zv1Var.l6, new mr1((byte) 1, this, z2), (byte) 0));
                return;
            }
        }
        zv1Var.Ia(zv1Var.s4, z);
    }
}
