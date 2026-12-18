package defpackage;

import org.telegram.tgnet.TLRPC;
public final class os1 implements lr7 {
    public final byte a;
    public final boolean b;
    public final Object c;

    public os1(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void a(int i) {
        c51 c51Var;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                zw1 zw1Var = ((qs1) obj).b;
                if (i > 0 && zw1Var.getParentActivity() != null) {
                    d51 b0 = d51.b0(zw1Var);
                    if (this.b) {
                        c51Var = c51.K;
                    } else {
                        c51Var = c51.M;
                    }
                    b0.m(c51Var, i, 0, 0, zw1Var.Ka).j();
                    return;
                }
                return;
            default:
                ps1 ps1Var = (ps1) obj;
                zw1 zw1Var2 = ps1Var.b.b;
                if (i >= 50) {
                    TLRPC.Chat chat = zw1Var2.e;
                    TLRPC.User user = zw1Var2.f;
                    boolean z = this.b;
                    ek.r(zw1Var2, true, chat, user, false, false, false, z, new wf1(ps1Var, z));
                    return;
                }
                zw1Var2.La(zw1Var2.v4, true);
                return;
        }
    }
}
