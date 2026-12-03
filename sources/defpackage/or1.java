package defpackage;

import org.telegram.tgnet.TLRPC;
public final class or1 implements ij7 {
    public final byte a;
    public final boolean b;
    public final Object c;

    public or1(byte b, Object obj, boolean z) {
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
                cw1 cw1Var = ((qr1) obj).b;
                if (i > 0 && cw1Var.getParentActivity() != null) {
                    c41 b0 = c41.b0(cw1Var);
                    if (this.b) {
                        b41Var = b41.H;
                    } else {
                        b41Var = b41.J;
                    }
                    b0.m(b41Var, i, 0, 0, cw1Var.Da).j();
                    return;
                }
                return;
            default:
                pr1 pr1Var = (pr1) obj;
                cw1 cw1Var2 = pr1Var.b.b;
                if (i >= 50) {
                    TLRPC.Chat chat = cw1Var2.e;
                    TLRPC.User user = cw1Var2.f;
                    boolean z = this.b;
                    rj.r(cw1Var2, true, chat, user, false, false, false, z, new se1(pr1Var, z));
                    return;
                }
                cw1Var2.Ha(cw1Var2.s4, true);
                return;
        }
    }
}
