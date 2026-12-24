package defpackage;

import java.util.ListIterator;
public final class n18 extends c66 implements yv4 {
    public final byte b;
    public final t18 c;

    public n18(t18 t18Var, byte b) {
        super(0);
        this.b = b;
        this.c = t18Var;
    }

    @Override
    public final Object invoke() {
        ?? r3;
        byte b = this.b;
        emc emcVar = emc.a;
        t18 t18Var = this.c;
        switch (b) {
            case 0:
                t18Var.a();
                return emcVar;
            case 1:
                zt4 zt4Var = t18Var.c;
                if (zt4Var == null) {
                    kt ktVar = t18Var.b;
                    ListIterator listIterator = ktVar.listIterator(ktVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            r3 = listIterator.previous();
                            if (((zt4) r3).a) {
                            }
                        } else {
                            r3 = 0;
                        }
                    }
                    zt4Var = r3;
                }
                t18Var.c = null;
                if (zt4Var != null) {
                    zt4Var.a();
                }
                return emcVar;
            default:
                t18Var.a();
                return emcVar;
        }
    }
}
