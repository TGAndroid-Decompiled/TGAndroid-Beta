package defpackage;

import java.util.ListIterator;
public final class k68 extends va6 implements vz4 {
    public final byte b;
    public final q68 c;

    public k68(q68 q68Var, byte b) {
        super(0);
        this.b = b;
        this.c = q68Var;
    }

    @Override
    public final Object invoke() {
        ?? r3;
        byte b = this.b;
        fsc fscVar = fsc.a;
        q68 q68Var = this.c;
        switch (b) {
            case 0:
                q68Var.a();
                return fscVar;
            case 1:
                vx4 vx4Var = q68Var.c;
                if (vx4Var == null) {
                    lt ltVar = q68Var.b;
                    ListIterator listIterator = ltVar.listIterator(ltVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            r3 = listIterator.previous();
                            if (((vx4) r3).a) {
                            }
                        } else {
                            r3 = 0;
                        }
                    }
                    vx4Var = r3;
                }
                q68Var.c = null;
                if (vx4Var != null) {
                    vx4Var.a();
                }
                return fscVar;
            default:
                q68Var.a();
                return fscVar;
        }
    }
}
