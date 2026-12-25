package defpackage;

import org.telegram.tgnet.TLRPC;
public final class lt1 implements hs7 {
    public final boolean a;
    public final mt1 b;

    public lt1(mt1 mt1Var, boolean z) {
        this.b = mt1Var;
        this.a = z;
    }

    @Override
    public final void p(boolean z) {
        wx1 wx1Var = this.b.b;
        if (z) {
            TLRPC.User user = wx1Var.f;
            boolean z2 = this.a;
            if (user != null || z2) {
                qs7 messagesStorage = wx1Var.getMessagesStorage();
                messagesStorage.a.b(new sr7(messagesStorage, wx1Var.p6, new kt1((byte) 1, this, z2), (byte) 0));
                return;
            }
        }
        wx1Var.Pa(wx1Var.w4, z);
    }
}
