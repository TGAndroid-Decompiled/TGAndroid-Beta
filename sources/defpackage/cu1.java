package defpackage;

import org.telegram.tgnet.TLRPC;
public final class cu1 implements pi7 {
    public final byte a;
    public final Object b;
    public final Object c;

    public cu1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void a(int i) {
        i41 i41Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                TLRPC.Document document = (TLRPC.Document) obj;
                wu1 wu1Var = ((iu1) obj2).a;
                if (i > 0 && wu1Var.getParentActivity() != null && wu1Var.fragmentView != null) {
                    j41 b0 = j41.b0(wu1Var);
                    if (z77.X3(document)) {
                        i41Var = i41.K;
                    } else {
                        i41Var = i41.M;
                    }
                    b0.m(i41Var, i, 0, 0, wu1Var.Na).j();
                    return;
                }
                return;
            default:
                ((int[]) obj2)[0] = i;
                ((sc2) obj).run();
                return;
        }
    }
}
