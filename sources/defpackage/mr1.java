package defpackage;

import org.telegram.tgnet.TLRPC;
public final class mr1 implements hh7 {
    public final byte a;
    public final boolean b;
    public final Object c;

    public mr1(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void a(int i) {
        c41 c41Var;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                zv1 zv1Var = ((or1) obj).b;
                if (i > 0 && zv1Var.getParentActivity() != null) {
                    d41 b0 = d41.b0(zv1Var);
                    if (this.b) {
                        c41Var = c41.H;
                    } else {
                        c41Var = c41.J;
                    }
                    b0.m(c41Var, i, 0, 0, zv1Var.Ca).j();
                    return;
                }
                return;
            default:
                nr1 nr1Var = (nr1) obj;
                zv1 zv1Var2 = nr1Var.b.b;
                if (i >= 50) {
                    TLRPC.Chat chat = zv1Var2.e;
                    TLRPC.User user = zv1Var2.f;
                    boolean z = this.b;
                    jk.r(zv1Var2, true, chat, user, false, false, false, z, new yc1(nr1Var, z));
                    return;
                }
                zv1Var2.Ia(zv1Var2.s4, true);
                return;
        }
    }
}
