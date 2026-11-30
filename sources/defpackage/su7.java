package defpackage;

import java.util.ListIterator;
public final class su7 extends f16 implements us4 {
    public final byte b;
    public final yu7 c;

    public su7(yu7 yu7Var, byte b) {
        super(0);
        this.b = b;
        this.c = yu7Var;
    }

    @Override
    public final Object invoke() {
        ?? r3;
        byte b = this.b;
        edc edcVar = edc.a;
        yu7 yu7Var = this.c;
        switch (b) {
            case 0:
                yu7Var.a();
                return edcVar;
            case 1:
                er4 er4Var = yu7Var.c;
                if (er4Var == null) {
                    ks ksVar = yu7Var.b;
                    ListIterator listIterator = ksVar.listIterator(ksVar.c);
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
                yu7Var.c = null;
                if (er4Var != null) {
                    er4Var.a();
                }
                return edcVar;
            default:
                yu7Var.a();
                return edcVar;
        }
    }
}
