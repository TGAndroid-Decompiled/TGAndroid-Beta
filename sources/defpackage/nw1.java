package defpackage;

import org.telegram.tgnet.TLRPC;
public final class nw1 implements ts7 {
    public final byte a;
    public final Object b;
    public final Object c;

    public nw1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void a(int i) {
        w51 w51Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                TLRPC.Document document = (TLRPC.Document) obj;
                rx1 rx1Var = ((bx1) obj2).a;
                if (i > 0 && rx1Var.getParentActivity() != null && rx1Var.fragmentView != null) {
                    x51 b0 = x51.b0(rx1Var);
                    if (vh7.V3(document)) {
                        w51Var = w51.K;
                    } else {
                        w51Var = w51.M;
                    }
                    b0.m(w51Var, i, 0, 0, rx1Var.Na).j();
                    return;
                }
                return;
            default:
                ((int[]) obj2)[0] = i;
                ((jg2) obj).run();
                return;
        }
    }
}
