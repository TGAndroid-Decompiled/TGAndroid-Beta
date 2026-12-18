package defpackage;

import java.util.HashSet;
public final class k08 implements yvc {
    public final byte a;
    public final o08 b;

    public k08(o08 o08Var, byte b) {
        this.a = b;
        this.b = o08Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        o08 o08Var = this.b;
        switch (b) {
            case 0:
                o08Var.m0((HashSet) obj);
                return;
            case 1:
                o08Var.s0((String) obj);
                return;
            case 2:
                int parseInt = Integer.parseInt((String) obj);
                HashSet hashSet = o08Var.s;
                if (!hashSet.remove(Integer.valueOf(parseInt))) {
                    hashSet.add(Integer.valueOf(parseInt));
                }
                o08Var.k0();
                return;
            case 3:
                o08Var.n0((String) obj);
                return;
            case 4:
                o08Var.o0((String) obj);
                return;
            default:
                o08Var.f = true;
                o08Var.L = ((Integer) obj).intValue();
                return;
        }
    }
}
