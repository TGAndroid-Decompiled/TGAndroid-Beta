package defpackage;

import org.telegram.tgnet.TLRPC;
public final class kt1 implements js7 {
    public final byte a;
    public final boolean b;
    public final Object c;

    public kt1(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void a(int i) {
        a61 a61Var;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                wx1 wx1Var = ((mt1) obj).b;
                if (i > 0 && wx1Var.getParentActivity() != null) {
                    b61 b0 = b61.b0(wx1Var);
                    if (this.b) {
                        a61Var = a61.K;
                    } else {
                        a61Var = a61.M;
                    }
                    b0.m(a61Var, i, 0, 0, wx1Var.Ma).j();
                    return;
                }
                return;
            default:
                lt1 lt1Var = (lt1) obj;
                wx1 wx1Var2 = lt1Var.b.b;
                if (i >= 50) {
                    TLRPC.Chat chat = wx1Var2.e;
                    TLRPC.User user = wx1Var2.f;
                    boolean z = this.b;
                    el.r(wx1Var2, true, chat, user, false, false, false, z, new ye1(lt1Var, z));
                    return;
                }
                wx1Var2.Pa(wx1Var2.w4, true);
                return;
        }
    }
}
