package defpackage;

import org.telegram.tgnet.TLRPC;
public final class mt1 implements xs7 {
    public final byte a;
    public final boolean b;
    public final Object c;

    public mt1(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void a(int i) {
        c61 c61Var;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                yx1 yx1Var = ((ot1) obj).b;
                if (i > 0 && yx1Var.getParentActivity() != null) {
                    d61 b0 = d61.b0(yx1Var);
                    if (this.b) {
                        c61Var = c61.K;
                    } else {
                        c61Var = c61.M;
                    }
                    b0.m(c61Var, i, 0, 0, yx1Var.Ma).j();
                    return;
                }
                return;
            default:
                nt1 nt1Var = (nt1) obj;
                yx1 yx1Var2 = nt1Var.b.b;
                if (i >= 50) {
                    TLRPC.Chat chat = yx1Var2.e;
                    TLRPC.User user = yx1Var2.f;
                    boolean z = this.b;
                    el.r(yx1Var2, true, chat, user, false, false, false, z, new af1(nt1Var, z));
                    return;
                }
                yx1Var2.Oa(yx1Var2.w4, true);
                return;
        }
    }
}
