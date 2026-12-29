package defpackage;

import org.telegram.tgnet.TLRPC;
public final class av1 implements vm7 {
    public final byte a;
    public final Object b;
    public final Object c;

    public av1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void a(int i) {
        u41 u41Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                TLRPC.Document document = (TLRPC.Document) obj;
                yv1 yv1Var = ((kv1) obj2).a;
                if (i > 0 && yv1Var.getParentActivity() != null && yv1Var.fragmentView != null) {
                    v41 b0 = v41.b0(yv1Var);
                    if (dc7.X3(document)) {
                        u41Var = u41.K;
                    } else {
                        u41Var = u41.M;
                    }
                    b0.m(u41Var, i, 0, 0, yv1Var.Na).j();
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
