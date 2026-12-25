package defpackage;

import java.util.HashSet;
public final class j18 implements cxc {
    public final byte a;
    public final n18 b;

    public j18(n18 n18Var, byte b) {
        this.a = b;
        this.b = n18Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        n18 n18Var = this.b;
        switch (b) {
            case 0:
                n18Var.m0((HashSet) obj);
                return;
            case 1:
                n18Var.s0((String) obj);
                return;
            case 2:
                int parseInt = Integer.parseInt((String) obj);
                HashSet hashSet = n18Var.s;
                if (!hashSet.remove(Integer.valueOf(parseInt))) {
                    hashSet.add(Integer.valueOf(parseInt));
                }
                n18Var.k0();
                return;
            case 3:
                n18Var.n0((String) obj);
                return;
            case 4:
                n18Var.o0((String) obj);
                return;
            default:
                n18Var.f = true;
                n18Var.L = ((Integer) obj).intValue();
                return;
        }
    }
}
