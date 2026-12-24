package defpackage;

import java.util.HashSet;
public final class nv7 implements cqc {
    public final byte a;
    public final rv7 b;

    public nv7(rv7 rv7Var, byte b) {
        this.a = b;
        this.b = rv7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        rv7 rv7Var = this.b;
        switch (b) {
            case 0:
                rv7Var.f0((HashSet) obj);
                return;
            case 1:
                rv7Var.l0((String) obj);
                return;
            case 2:
                int parseInt = Integer.parseInt((String) obj);
                HashSet hashSet = rv7Var.s;
                if (!hashSet.remove(Integer.valueOf(parseInt))) {
                    hashSet.add(Integer.valueOf(parseInt));
                }
                rv7Var.d0();
                return;
            case 3:
                rv7Var.g0((String) obj);
                return;
            case 4:
                rv7Var.h0((String) obj);
                return;
            default:
                rv7Var.f = true;
                rv7Var.I = ((Integer) obj).intValue();
                return;
        }
    }
}
