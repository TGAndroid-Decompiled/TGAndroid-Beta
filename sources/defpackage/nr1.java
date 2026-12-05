package defpackage;

import org.telegram.tgnet.TLRPC;
public final class nr1 implements tj7 {
    public final byte a;
    public final boolean b;
    public final Object c;

    public nr1(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void a(int i) {
        b41 b41Var;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                bw1 bw1Var = ((pr1) obj).b;
                if (i > 0 && bw1Var.getParentActivity() != null) {
                    c41 b0 = c41.b0(bw1Var);
                    if (this.b) {
                        b41Var = b41.H;
                    } else {
                        b41Var = b41.J;
                    }
                    b0.m(b41Var, i, 0, 0, bw1Var.Da).j();
                    return;
                }
                return;
            default:
                or1 or1Var = (or1) obj;
                bw1 bw1Var2 = or1Var.b.b;
                if (i >= 50) {
                    TLRPC.Chat chat = bw1Var2.e;
                    TLRPC.User user = bw1Var2.f;
                    boolean z = this.b;
                    rj.r(bw1Var2, true, chat, user, false, false, false, z, new se1(or1Var, z));
                    return;
                }
                bw1Var2.Ha(bw1Var2.s4, true);
                return;
        }
    }
}
