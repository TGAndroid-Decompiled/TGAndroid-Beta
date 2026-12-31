package defpackage;

import java.util.ListIterator;
public final class nx7 extends n26 implements fu4 {
    public final byte b;
    public final tx7 c;

    public nx7(tx7 tx7Var, byte b) {
        super(0);
        this.b = b;
        this.c = tx7Var;
    }

    @Override
    public final Object invoke() {
        ?? r3;
        byte b = this.b;
        fgf fgfVar = fgf.a;
        tx7 tx7Var = this.c;
        switch (b) {
            case 0:
                tx7Var.a();
                return fgfVar;
            case 1:
                gs4 gs4Var = tx7Var.c;
                if (gs4Var == null) {
                    wt wtVar = tx7Var.b;
                    ListIterator listIterator = wtVar.listIterator(wtVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            r3 = listIterator.previous();
                            if (((gs4) r3).a) {
                            }
                        } else {
                            r3 = 0;
                        }
                    }
                    gs4Var = r3;
                }
                tx7Var.c = null;
                if (gs4Var != null) {
                    gs4Var.a();
                }
                return fgfVar;
            default:
                tx7Var.a();
                return fgfVar;
        }
    }
}
