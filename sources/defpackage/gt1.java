package defpackage;

import org.telegram.tgnet.TLRPC;
public final class gt1 implements ts7 {
    public final byte a;
    public final boolean b;
    public final Object c;

    public gt1(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void a(int i) {
        w51 w51Var;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                rx1 rx1Var = ((it1) obj).b;
                if (i > 0 && rx1Var.getParentActivity() != null) {
                    x51 b0 = x51.b0(rx1Var);
                    if (this.b) {
                        w51Var = w51.K;
                    } else {
                        w51Var = w51.M;
                    }
                    b0.m(w51Var, i, 0, 0, rx1Var.Na).j();
                    return;
                }
                return;
            default:
                ht1 ht1Var = (ht1) obj;
                rx1 rx1Var2 = ht1Var.b.b;
                if (i >= 50) {
                    TLRPC.Chat chat = rx1Var2.e;
                    TLRPC.User user = rx1Var2.f;
                    boolean z = this.b;
                    dl.r(rx1Var2, true, chat, user, false, false, false, z, new ue1(ht1Var, z));
                    return;
                }
                rx1Var2.Sa(rx1Var2.w4, true);
                return;
        }
    }
}
