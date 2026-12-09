package defpackage;

import org.telegram.tgnet.TLRPC;
public final class hv1 implements fl7 {
    public final byte a;
    public final Object b;
    public final Object c;

    public hv1(Object obj, Object obj2, byte b) {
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
                kw1 kw1Var = ((uv1) obj2).a;
                if (i > 0 && kw1Var.getParentActivity() != null && kw1Var.fragmentView != null) {
                    m41 b0 = m41.b0(kw1Var);
                    if (pa7.K3(document)) {
                        l41Var = l41.H;
                    } else {
                        l41Var = l41.J;
                    }
                    b0.m(l41Var, i, 0, 0, kw1Var.Da).j();
                    return;
                }
                return;
            default:
                ((int[]) obj2)[0] = i;
                ((he2) obj).run();
                return;
        }
    }
}
