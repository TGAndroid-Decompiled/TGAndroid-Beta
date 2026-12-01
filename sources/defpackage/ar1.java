package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ar1 implements pi7 {
    public final byte a;
    public final boolean b;
    public final Object c;

    public ar1(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void a(int i) {
        o31 o31Var;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                ov1 ov1Var = ((cr1) obj).b;
                if (i > 0 && ov1Var.getParentActivity() != null) {
                    p31 b0 = p31.b0(ov1Var);
                    if (this.b) {
                        o31Var = o31.H;
                    } else {
                        o31Var = o31.J;
                    }
                    b0.m(o31Var, i, 0, 0, ov1Var.Da).j();
                    return;
                }
                return;
            default:
                br1 br1Var = (br1) obj;
                ov1 ov1Var2 = br1Var.b.b;
                if (i >= 50) {
                    TLRPC.Chat chat = ov1Var2.e;
                    TLRPC.User user = ov1Var2.f;
                    boolean z = this.b;
                    ij.r(ov1Var2, true, chat, user, false, false, false, z, new fe1(br1Var, z));
                    return;
                }
                ov1Var2.Ga(ov1Var2.s4, true);
                return;
        }
    }
}
