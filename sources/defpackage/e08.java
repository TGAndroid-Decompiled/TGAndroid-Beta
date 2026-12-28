package defpackage;

import java.util.ListIterator;
public final class e08 extends x56 implements uw4 {
    public final byte b;
    public final k08 c;

    public e08(k08 k08Var, byte b) {
        super(0);
        this.b = b;
        this.c = k08Var;
    }

    @Override
    public final Object invoke() {
        ?? r3;
        byte b = this.b;
        j4f j4fVar = j4f.a;
        k08 k08Var = this.c;
        switch (b) {
            case 0:
                k08Var.a();
                return j4fVar;
            case 1:
                tu4 tu4Var = k08Var.c;
                if (tu4Var == null) {
                    vt vtVar = k08Var.b;
                    ListIterator listIterator = vtVar.listIterator(vtVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            r3 = listIterator.previous();
                            if (((tu4) r3).a) {
                            }
                        } else {
                            r3 = 0;
                        }
                    }
                    tu4Var = r3;
                }
                k08Var.c = null;
                if (tu4Var != null) {
                    tu4Var.a();
                }
                return j4fVar;
            default:
                k08Var.a();
                return j4fVar;
        }
    }
}
