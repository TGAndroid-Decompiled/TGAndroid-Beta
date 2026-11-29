package defpackage;

import java.util.ListIterator;
public final class ut7 extends x06 implements us4 {
    public final byte b;
    public final au7 c;

    public ut7(au7 au7Var, byte b) {
        super(0);
        this.b = b;
        this.c = au7Var;
    }

    @Override
    public final Object invoke() {
        ?? r3;
        byte b = this.b;
        icc iccVar = icc.a;
        au7 au7Var = this.c;
        switch (b) {
            case 0:
                au7Var.a();
                return iccVar;
            case 1:
                er4 er4Var = au7Var.c;
                if (er4Var == null) {
                    lt ltVar = au7Var.b;
                    ListIterator listIterator = ltVar.listIterator(ltVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            r3 = listIterator.previous();
                            if (((er4) r3).a) {
                            }
                        } else {
                            r3 = 0;
                        }
                    }
                    er4Var = r3;
                }
                au7Var.c = null;
                if (er4Var != null) {
                    er4Var.a();
                }
                return iccVar;
            default:
                au7Var.a();
                return iccVar;
        }
    }
}
