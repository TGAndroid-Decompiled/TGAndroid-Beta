package defpackage;

import java.util.ListIterator;
public final class tv7 extends c26 implements qt4 {
    public final byte b;
    public final zv7 c;

    public tv7(zv7 zv7Var, byte b) {
        super(0);
        this.b = b;
        this.c = zv7Var;
    }

    @Override
    public final Object invoke() {
        ?? r3;
        byte b = this.b;
        gec gecVar = gec.a;
        zv7 zv7Var = this.c;
        switch (b) {
            case 0:
                zv7Var.a();
                return gecVar;
            case 1:
                as4 as4Var = zv7Var.c;
                if (as4Var == null) {
                    js jsVar = zv7Var.b;
                    ListIterator listIterator = jsVar.listIterator(jsVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            r3 = listIterator.previous();
                            if (((as4) r3).a) {
                            }
                        } else {
                            r3 = 0;
                        }
                    }
                    as4Var = r3;
                }
                zv7Var.c = null;
                if (as4Var != null) {
                    as4Var.a();
                }
                return gecVar;
            default:
                zv7Var.a();
                return gecVar;
        }
    }
}
