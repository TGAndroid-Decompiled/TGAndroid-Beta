package defpackage;

import java.util.ListIterator;
public final class iz7 extends s46 implements dv4 {
    public final byte b;
    public final oz7 c;

    public iz7(oz7 oz7Var, byte b) {
        super(0);
        this.b = b;
        this.c = oz7Var;
    }

    @Override
    public final Object invoke() {
        ?? r3;
        byte b = this.b;
        whc whcVar = whc.a;
        oz7 oz7Var = this.c;
        switch (b) {
            case 0:
                oz7Var.a();
                return whcVar;
            case 1:
                mt4 mt4Var = oz7Var.c;
                if (mt4Var == null) {
                    jt jtVar = oz7Var.b;
                    ListIterator listIterator = jtVar.listIterator(jtVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            r3 = listIterator.previous();
                            if (((mt4) r3).a) {
                            }
                        } else {
                            r3 = 0;
                        }
                    }
                    mt4Var = r3;
                }
                oz7Var.c = null;
                if (mt4Var != null) {
                    mt4Var.a();
                }
                return whcVar;
            default:
                oz7Var.a();
                return whcVar;
        }
    }
}
