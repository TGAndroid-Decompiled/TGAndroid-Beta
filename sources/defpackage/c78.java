package defpackage;

import java.util.ListIterator;
public final class c78 extends ac6 implements y05 {
    public final byte b;
    public final i78 c;

    public c78(i78 i78Var, byte b) {
        super(0);
        this.b = b;
        this.c = i78Var;
    }

    @Override
    public final Object invoke() {
        ?? r3;
        byte b = this.b;
        etc etcVar = etc.a;
        i78 i78Var = this.c;
        switch (b) {
            case 0:
                i78Var.a();
                return etcVar;
            case 1:
                xy4 xy4Var = i78Var.c;
                if (xy4Var == null) {
                    lu luVar = i78Var.b;
                    ListIterator listIterator = luVar.listIterator(luVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            r3 = listIterator.previous();
                            if (((xy4) r3).a) {
                            }
                        } else {
                            r3 = 0;
                        }
                    }
                    xy4Var = r3;
                }
                i78Var.c = null;
                if (xy4Var != null) {
                    xy4Var.a();
                }
                return etcVar;
            default:
                i78Var.a();
                return etcVar;
        }
    }
}
