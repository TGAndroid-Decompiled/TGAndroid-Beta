package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ur1 implements tl7 {
    public final byte a;
    public final boolean b;
    public final Object c;

    public ur1(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void a(int i) {
        l41 l41Var;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                gw1 gw1Var = ((wr1) obj).b;
                if (i > 0 && gw1Var.getParentActivity() != null) {
                    m41 b0 = m41.b0(gw1Var);
                    if (this.b) {
                        l41Var = l41.H;
                    } else {
                        l41Var = l41.J;
                    }
                    b0.m(l41Var, i, 0, 0, gw1Var.Ga).j();
                    return;
                }
                return;
            default:
                vr1 vr1Var = (vr1) obj;
                gw1 gw1Var2 = vr1Var.b.b;
                if (i >= 50) {
                    TLRPC.Chat chat = gw1Var2.e;
                    TLRPC.User user = gw1Var2.f;
                    boolean z = this.b;
                    dk.r(gw1Var2, true, chat, user, false, false, false, z, new ff1(vr1Var, z));
                    return;
                }
                gw1Var2.Ea(gw1Var2.s4, true);
                return;
        }
    }
}
