package defpackage;

import java.util.ListIterator;
public final class kt7 extends c06 implements ps4 {
    public final byte b;
    public final qt7 c;

    public kt7(qt7 qt7Var, byte b) {
        super(0);
        this.b = b;
        this.c = qt7Var;
    }

    @Override
    public final Object invoke() {
        ?? r3;
        byte b = this.b;
        xbc xbcVar = xbc.a;
        qt7 qt7Var = this.c;
        switch (b) {
            case 0:
                qt7Var.a();
                return xbcVar;
            case 1:
                zq4 zq4Var = qt7Var.c;
                if (zq4Var == null) {
                    ks ksVar = qt7Var.b;
                    ListIterator listIterator = ksVar.listIterator(ksVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            r3 = listIterator.previous();
                            if (((zq4) r3).a) {
                            }
                        } else {
                            r3 = 0;
                        }
                    }
                    zq4Var = r3;
                }
                qt7Var.c = null;
                if (zq4Var != null) {
                    zq4Var.a();
                }
                return xbcVar;
            default:
                qt7Var.a();
                return xbcVar;
        }
    }
}
