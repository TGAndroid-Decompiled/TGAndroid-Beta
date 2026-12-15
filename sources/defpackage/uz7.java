package defpackage;

import java.util.ListIterator;
public final class uz7 extends l56 implements ov4 {
    public final byte b;
    public final a08 c;

    public uz7(a08 a08Var, byte b) {
        super(0);
        this.b = b;
        this.c = a08Var;
    }

    @Override
    public final Object invoke() {
        ?? r3;
        byte b = this.b;
        fjc fjcVar = fjc.a;
        a08 a08Var = this.c;
        switch (b) {
            case 0:
                a08Var.a();
                return fjcVar;
            case 1:
                xt4 xt4Var = a08Var.c;
                if (xt4Var == null) {
                    kt ktVar = a08Var.b;
                    ListIterator listIterator = ktVar.listIterator(ktVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            r3 = listIterator.previous();
                            if (((xt4) r3).a) {
                            }
                        } else {
                            r3 = 0;
                        }
                    }
                    xt4Var = r3;
                }
                a08Var.c = null;
                if (xt4Var != null) {
                    xt4Var.a();
                }
                return fjcVar;
            default:
                a08Var.a();
                return fjcVar;
        }
    }
}
