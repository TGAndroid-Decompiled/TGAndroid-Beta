package defpackage;

import org.telegram.tgnet.TLRPC;
public final class dv1 implements zj7 {
    public final byte a;
    public final Object b;
    public final Object c;

    public dv1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void a(int i) {
        g41 g41Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                TLRPC.Document document = (TLRPC.Document) obj;
                gw1 gw1Var = ((qv1) obj2).a;
                if (i > 0 && gw1Var.getParentActivity() != null && gw1Var.fragmentView != null) {
                    h41 b0 = h41.b0(gw1Var);
                    if (k97.K3(document)) {
                        g41Var = g41.H;
                    } else {
                        g41Var = g41.J;
                    }
                    b0.m(g41Var, i, 0, 0, gw1Var.Da).j();
                    return;
                }
                return;
            default:
                ((int[]) obj2)[0] = i;
                ((ce2) obj).run();
                return;
        }
    }
}
