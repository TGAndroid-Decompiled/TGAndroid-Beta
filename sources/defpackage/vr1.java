package defpackage;

import org.telegram.tgnet.TLRPC;
public final class vr1 implements rl7 {
    public final boolean a;
    public final wr1 b;

    public vr1(wr1 wr1Var, boolean z) {
        this.b = wr1Var;
        this.a = z;
    }

    @Override
    public final void n(boolean z) {
        gw1 gw1Var = this.b.b;
        if (z) {
            TLRPC.User user = gw1Var.f;
            boolean z2 = this.a;
            if (user != null || z2) {
                am7 messagesStorage = gw1Var.getMessagesStorage();
                messagesStorage.a.b(new bl7(messagesStorage, gw1Var.l6, new ur1((byte) 1, this, z2), (byte) 0));
                return;
            }
        }
        gw1Var.Ea(gw1Var.s4, z);
    }
}
