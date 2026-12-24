package defpackage;

import org.telegram.tgnet.TLRPC;
public final class uw1 implements xs7 {
    public final byte a;
    public final Object b;
    public final Object c;

    public uw1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void a(int i) {
        c61 c61Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                TLRPC.Document document = (TLRPC.Document) obj;
                yx1 yx1Var = ((ix1) obj2).a;
                if (i > 0 && yx1Var.getParentActivity() != null && yx1Var.fragmentView != null) {
                    d61 b0 = d61.b0(yx1Var);
                    if (fi7.V3(document)) {
                        c61Var = c61.K;
                    } else {
                        c61Var = c61.M;
                    }
                    b0.m(c61Var, i, 0, 0, yx1Var.Ma).j();
                    return;
                }
                return;
            default:
                ((int[]) obj2)[0] = i;
                ((sg2) obj).run();
                return;
        }
    }
}
