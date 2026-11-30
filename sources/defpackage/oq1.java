package defpackage;

import org.telegram.tgnet.TLRPC;
public final class oq1 implements oh7 {
    public final byte a;
    public final boolean b;
    public final Object c;

    public oq1(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void a(int i) {
        d31 d31Var;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                cv1 cv1Var = ((qq1) obj).b;
                if (i > 0 && cv1Var.getParentActivity() != null) {
                    e31 b0 = e31.b0(cv1Var);
                    if (this.b) {
                        d31Var = d31.H;
                    } else {
                        d31Var = d31.J;
                    }
                    b0.m(d31Var, i, 0, 0, cv1Var.Da).j();
                    return;
                }
                return;
            default:
                pq1 pq1Var = (pq1) obj;
                cv1 cv1Var2 = pq1Var.b.b;
                if (i >= 50) {
                    TLRPC.Chat chat = cv1Var2.e;
                    TLRPC.User user = cv1Var2.f;
                    boolean z = this.b;
                    jj.r(cv1Var2, true, chat, user, false, false, false, z, new ce1(pq1Var, z));
                    return;
                }
                cv1Var2.Ga(cv1Var2.s4, true);
                return;
        }
    }
}
