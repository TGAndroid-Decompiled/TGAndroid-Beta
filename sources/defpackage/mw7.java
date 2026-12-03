package defpackage;

import java.util.ListIterator;
public final class mw7 extends w26 implements ju4 {
    public final byte b;
    public final sw7 c;

    public mw7(sw7 sw7Var, byte b) {
        super(0);
        this.b = b;
        this.c = sw7Var;
    }

    @Override
    public final Object invoke() {
        ?? r3;
        byte b = this.b;
        ffc ffcVar = ffc.a;
        sw7 sw7Var = this.c;
        switch (b) {
            case 0:
                sw7Var.a();
                return ffcVar;
            case 1:
                ts4 ts4Var = sw7Var.c;
                if (ts4Var == null) {
                    ws wsVar = sw7Var.b;
                    ListIterator listIterator = wsVar.listIterator(wsVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            r3 = listIterator.previous();
                            if (((ts4) r3).a) {
                            }
                        } else {
                            r3 = 0;
                        }
                    }
                    ts4Var = r3;
                }
                sw7Var.c = null;
                if (ts4Var != null) {
                    ts4Var.a();
                }
                return ffcVar;
            default:
                sw7Var.a();
                return ffcVar;
        }
    }
}
