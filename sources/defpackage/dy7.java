package defpackage;

import java.util.ListIterator;
public final class dy7 extends m36 implements yu4 {
    public final byte b;
    public final jy7 c;

    public dy7(jy7 jy7Var, byte b) {
        super(0);
        this.b = b;
        this.c = jy7Var;
    }

    @Override
    public final Object invoke() {
        ?? r3;
        byte b = this.b;
        chc chcVar = chc.a;
        jy7 jy7Var = this.c;
        switch (b) {
            case 0:
                jy7Var.a();
                return chcVar;
            case 1:
                gt4 gt4Var = jy7Var.c;
                if (gt4Var == null) {
                    ct ctVar = jy7Var.b;
                    ListIterator listIterator = ctVar.listIterator(ctVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            r3 = listIterator.previous();
                            if (((gt4) r3).a) {
                            }
                        } else {
                            r3 = 0;
                        }
                    }
                    gt4Var = r3;
                }
                jy7Var.c = null;
                if (gt4Var != null) {
                    gt4Var.a();
                }
                return chcVar;
            default:
                jy7Var.a();
                return chcVar;
        }
    }
}
