package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ev1 implements sk7 {
    public final byte a;
    public final Object b;
    public final Object c;

    public ev1(Object obj, Object obj2, byte b) {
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
                hw1 hw1Var = ((rv1) obj2).a;
                if (i > 0 && hw1Var.getParentActivity() != null && hw1Var.fragmentView != null) {
                    m41 b0 = m41.b0(hw1Var);
                    if (ca7.K3(document)) {
                        l41Var = l41.H;
                    } else {
                        l41Var = l41.J;
                    }
                    b0.m(l41Var, i, 0, 0, hw1Var.Ha).j();
                    return;
                }
                return;
            default:
                ((int[]) obj2)[0] = i;
                ((fe2) obj).run();
                return;
        }
    }
}
