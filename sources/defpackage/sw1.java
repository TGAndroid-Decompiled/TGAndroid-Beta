package defpackage;

import org.telegram.tgnet.TLRPC;
public final class sw1 implements js7 {
    public final byte a;
    public final Object b;
    public final Object c;

    public sw1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void a(int i) {
        a61 a61Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                TLRPC.Document document = (TLRPC.Document) obj;
                wx1 wx1Var = ((gx1) obj2).a;
                if (i > 0 && wx1Var.getParentActivity() != null && wx1Var.fragmentView != null) {
                    b61 b0 = b61.b0(wx1Var);
                    if (qh7.V3(document)) {
                        a61Var = a61.K;
                    } else {
                        a61Var = a61.M;
                    }
                    b0.m(a61Var, i, 0, 0, wx1Var.Ma).j();
                    return;
                }
                return;
            default:
                ((int[]) obj2)[0] = i;
                ((qg2) obj).run();
                return;
        }
    }
}
