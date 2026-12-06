package defpackage;

import org.telegram.tgnet.TLRPC;
public final class tr1 implements zj7 {
    public final byte a;
    public final boolean b;
    public final Object c;

    public tr1(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void a(int i) {
        g41 g41Var;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                gw1 gw1Var = ((vr1) obj).b;
                if (i > 0 && gw1Var.getParentActivity() != null) {
                    h41 b0 = h41.b0(gw1Var);
                    if (this.b) {
                        g41Var = g41.H;
                    } else {
                        g41Var = g41.J;
                    }
                    b0.m(g41Var, i, 0, 0, gw1Var.Da).j();
                    return;
                }
                return;
            default:
                ur1 ur1Var = (ur1) obj;
                gw1 gw1Var2 = ur1Var.b.b;
                if (i >= 50) {
                    TLRPC.Chat chat = gw1Var2.e;
                    TLRPC.User user = gw1Var2.f;
                    boolean z = this.b;
                    xj.r(gw1Var2, true, chat, user, false, false, false, z, new gf1(ur1Var, z));
                    return;
                }
                gw1Var2.Ha(gw1Var2.s4, true);
                return;
        }
    }
}
