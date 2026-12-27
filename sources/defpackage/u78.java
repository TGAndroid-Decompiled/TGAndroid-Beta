package defpackage;

import java.util.ListIterator;
public final class u78 extends vb6 implements u05 {
    public final byte b;
    public final a88 c;

    public u78(a88 a88Var, byte b) {
        super(0);
        this.b = b;
        this.c = a88Var;
    }

    @Override
    public final Object invoke() {
        ?? r3;
        byte b = this.b;
        rde rdeVar = rde.a;
        a88 a88Var = this.c;
        switch (b) {
            case 0:
                a88Var.a();
                return rdeVar;
            case 1:
                ty4 ty4Var = a88Var.c;
                if (ty4Var == null) {
                    ju juVar = a88Var.b;
                    ListIterator listIterator = juVar.listIterator(juVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            r3 = listIterator.previous();
                            if (((ty4) r3).a) {
                            }
                        } else {
                            r3 = 0;
                        }
                    }
                    ty4Var = r3;
                }
                a88Var.c = null;
                if (ty4Var != null) {
                    ty4Var.a();
                }
                return rdeVar;
            default:
                a88Var.a();
                return rdeVar;
        }
    }
}
