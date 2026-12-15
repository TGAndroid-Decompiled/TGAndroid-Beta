package defpackage;

import org.telegram.tgnet.TLRPC;
public final class dv1 implements tl7 {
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
        l41 l41Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                TLRPC.Document document = (TLRPC.Document) obj;
                gw1 gw1Var = ((qv1) obj2).a;
                if (i > 0 && gw1Var.getParentActivity() != null && gw1Var.fragmentView != null) {
                    m41 b0 = m41.b0(gw1Var);
                    if (bb7.L3(document)) {
                        l41Var = l41.H;
                    } else {
                        l41Var = l41.J;
                    }
                    b0.m(l41Var, i, 0, 0, gw1Var.Ga).j();
                    return;
                }
                return;
            default:
                ((int[]) obj2)[0] = i;
                ((le2) obj).run();
                return;
        }
    }
}
