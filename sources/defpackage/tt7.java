package defpackage;

import java.util.HashSet;
public final class tt7 implements glc {
    public final byte a;
    public final xt7 b;

    public tt7(xt7 xt7Var, byte b) {
        this.a = b;
        this.b = xt7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        xt7 xt7Var = this.b;
        switch (b) {
            case 0:
                xt7Var.f0((HashSet) obj);
                return;
            case 1:
                xt7Var.l0((String) obj);
                return;
            case 2:
                int parseInt = Integer.parseInt((String) obj);
                HashSet hashSet = xt7Var.s;
                if (!hashSet.remove(Integer.valueOf(parseInt))) {
                    hashSet.add(Integer.valueOf(parseInt));
                }
                xt7Var.d0();
                return;
            case 3:
                xt7Var.g0((String) obj);
                return;
            case 4:
                xt7Var.h0((String) obj);
                return;
            default:
                xt7Var.f = true;
                xt7Var.I = ((Integer) obj).intValue();
                return;
        }
    }
}
