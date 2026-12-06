package defpackage;

import java.util.HashSet;
public final class ns7 implements mkc {
    public final byte a;
    public final ss7 b;

    public ns7(ss7 ss7Var, byte b) {
        this.a = b;
        this.b = ss7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ss7 ss7Var = this.b;
        switch (b) {
            case 0:
                ss7Var.f0((HashSet) obj);
                return;
            case 1:
                ss7Var.l0((String) obj);
                return;
            case 2:
                int parseInt = Integer.parseInt((String) obj);
                HashSet hashSet = ss7Var.s;
                if (!hashSet.remove(Integer.valueOf(parseInt))) {
                    hashSet.add(Integer.valueOf(parseInt));
                }
                ss7Var.d0();
                return;
            case 3:
                ss7Var.g0((String) obj);
                return;
            case 4:
                ss7Var.h0((String) obj);
                return;
            default:
                ss7Var.f = true;
                ss7Var.I = ((Integer) obj).intValue();
                return;
        }
    }
}
