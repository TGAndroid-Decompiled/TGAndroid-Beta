package defpackage;

import org.telegram.tgnet.TLRPC;
public final class nt1 implements vs7 {
    public final boolean a;
    public final ot1 b;

    public nt1(ot1 ot1Var, boolean z) {
        this.b = ot1Var;
        this.a = z;
    }

    @Override
    public final void p(boolean z) {
        yx1 yx1Var = this.b.b;
        if (z) {
            TLRPC.User user = yx1Var.f;
            boolean z2 = this.a;
            if (user != null || z2) {
                et7 messagesStorage = yx1Var.getMessagesStorage();
                messagesStorage.a.b(new gs7(messagesStorage, yx1Var.p6, new mt1((byte) 1, this, z2), (byte) 0));
                return;
            }
        }
        yx1Var.Oa(yx1Var.w4, z);
    }
}
