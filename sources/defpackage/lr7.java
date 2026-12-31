package defpackage;

import java.util.HashSet;
public final class lr7 implements yjf {
    public final byte a;
    public final pr7 b;

    public lr7(pr7 pr7Var, byte b) {
        this.a = b;
        this.b = pr7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        pr7 pr7Var = this.b;
        switch (b) {
            case 0:
                pr7Var.m0((HashSet) obj);
                return;
            case 1:
                pr7Var.s0((String) obj);
                return;
            case 2:
                int parseInt = Integer.parseInt((String) obj);
                HashSet hashSet = pr7Var.s;
                if (!hashSet.remove(Integer.valueOf(parseInt))) {
                    hashSet.add(Integer.valueOf(parseInt));
                }
                pr7Var.k0();
                return;
            case 3:
                pr7Var.n0((String) obj);
                return;
            case 4:
                pr7Var.o0((String) obj);
                return;
            default:
                pr7Var.f = true;
                pr7Var.L = ((Integer) obj).intValue();
                return;
        }
    }
}
