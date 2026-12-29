package defpackage;

import java.util.ListIterator;
public final class v18 extends y56 implements vw4 {
    public final byte b;
    public final b28 c;

    public v18(b28 b28Var, byte b) {
        super(0);
        this.b = b;
        this.c = b28Var;
    }

    @Override
    public final Object invoke() {
        ?? r3;
        byte b = this.b;
        a8f a8fVar = a8f.a;
        b28 b28Var = this.c;
        switch (b) {
            case 0:
                b28Var.a();
                return a8fVar;
            case 1:
                uu4 uu4Var = b28Var.c;
                if (uu4Var == null) {
                    vt vtVar = b28Var.b;
                    ListIterator listIterator = vtVar.listIterator(vtVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            r3 = listIterator.previous();
                            if (((uu4) r3).a) {
                            }
                        } else {
                            r3 = 0;
                        }
                    }
                    uu4Var = r3;
                }
                b28Var.c = null;
                if (uu4Var != null) {
                    uu4Var.a();
                }
                return a8fVar;
            default:
                b28Var.a();
                return a8fVar;
        }
    }
}
