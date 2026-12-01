package defpackage;

import org.telegram.tgnet.TLRPC;
public final class lu1 implements oi7 {
    public final byte a;
    public final Object b;
    public final Object c;

    public lu1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void a(int i) {
        o31 o31Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                TLRPC.Document document = (TLRPC.Document) obj;
                ov1 ov1Var = ((yu1) obj2).a;
                if (i > 0 && ov1Var.getParentActivity() != null && ov1Var.fragmentView != null) {
                    p31 b0 = p31.b0(ov1Var);
                    if (z77.J3(document)) {
                        o31Var = o31.H;
                    } else {
                        o31Var = o31.J;
                    }
                    b0.m(o31Var, i, 0, 0, ov1Var.Da).j();
                    return;
                }
                return;
            default:
                ((int[]) obj2)[0] = i;
                ((kd2) obj).run();
                return;
        }
    }
}
