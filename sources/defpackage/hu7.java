package defpackage;

import java.util.HashSet;
public final class hu7 implements xmc {
    public final byte a;
    public final lu7 b;

    public hu7(lu7 lu7Var, byte b) {
        this.a = b;
        this.b = lu7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        lu7 lu7Var = this.b;
        switch (b) {
            case 0:
                lu7Var.g0((HashSet) obj);
                return;
            case 1:
                lu7Var.m0((String) obj);
                return;
            case 2:
                int parseInt = Integer.parseInt((String) obj);
                HashSet hashSet = lu7Var.s;
                if (!hashSet.remove(Integer.valueOf(parseInt))) {
                    hashSet.add(Integer.valueOf(parseInt));
                }
                lu7Var.e0();
                return;
            case 3:
                lu7Var.h0((String) obj);
                return;
            case 4:
                lu7Var.i0((String) obj);
                return;
            default:
                lu7Var.f = true;
                lu7Var.I = ((Integer) obj).intValue();
                return;
        }
    }
}
