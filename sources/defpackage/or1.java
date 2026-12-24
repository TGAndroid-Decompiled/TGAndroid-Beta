package defpackage;

import org.telegram.tgnet.TLRPC;
public final class or1 implements xm7 {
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
        i41 i41Var;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                zv1 zv1Var = ((qr1) obj).b;
                if (i > 0 && zv1Var.getParentActivity() != null) {
                    j41 b0 = j41.b0(zv1Var);
                    if (this.b) {
                        i41Var = i41.H;
                    } else {
                        i41Var = i41.J;
                    }
                    b0.m(i41Var, i, 0, 0, zv1Var.Ia).j();
                    return;
                }
                return;
            default:
                pr1 pr1Var = (pr1) obj;
                zv1 zv1Var2 = pr1Var.b.b;
                if (i >= 50) {
                    TLRPC.Chat chat = zv1Var2.e;
                    TLRPC.User user = zv1Var2.f;
                    boolean z = this.b;
                    dk.r(zv1Var2, true, chat, user, false, false, false, z, new bf1(pr1Var, z));
                    return;
                }
                zv1Var2.Ga(zv1Var2.t4, true);
                return;
        }
    }
}
