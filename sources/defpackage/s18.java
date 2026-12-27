package defpackage;

import java.util.HashSet;
public final class s18 implements qhe {
    public final byte a;
    public final w18 b;

    public s18(w18 w18Var, byte b) {
        this.a = b;
        this.b = w18Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        w18 w18Var = this.b;
        switch (b) {
            case 0:
                w18Var.n0((HashSet) obj);
                return;
            case 1:
                w18Var.t0((String) obj);
                return;
            case 2:
                int parseInt = Integer.parseInt((String) obj);
                HashSet hashSet = w18Var.s;
                if (!hashSet.remove(Integer.valueOf(parseInt))) {
                    hashSet.add(Integer.valueOf(parseInt));
                }
                w18Var.l0();
                return;
            case 3:
                w18Var.o0((String) obj);
                return;
            case 4:
                w18Var.p0((String) obj);
                return;
            default:
                w18Var.f = true;
                w18Var.L = ((Integer) obj).intValue();
                return;
        }
    }
}
