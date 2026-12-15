package defpackage;

import java.util.ListIterator;
public final class a08 extends q56 implements tv4 {
    public final byte b;
    public final g08 c;

    public a08(g08 g08Var, byte b) {
        super(0);
        this.b = b;
        this.c = g08Var;
    }

    @Override
    public final Object invoke() {
        ?? r3;
        byte b = this.b;
        qjc qjcVar = qjc.a;
        g08 g08Var = this.c;
        switch (b) {
            case 0:
                g08Var.a();
                return qjcVar;
            case 1:
                au4 au4Var = g08Var.c;
                if (au4Var == null) {
                    kt ktVar = g08Var.b;
                    ListIterator listIterator = ktVar.listIterator(ktVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            r3 = listIterator.previous();
                            if (((au4) r3).a) {
                            }
                        } else {
                            r3 = 0;
                        }
                    }
                    au4Var = r3;
                }
                g08Var.c = null;
                if (au4Var != null) {
                    au4Var.a();
                }
                return qjcVar;
            default:
                g08Var.a();
                return qjcVar;
        }
    }
}
