package defpackage;

import java.util.HashSet;
public final class eu7 implements qmc {
    public final byte a;
    public final iu7 b;

    public eu7(iu7 iu7Var, byte b) {
        this.a = b;
        this.b = iu7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        iu7 iu7Var = this.b;
        switch (b) {
            case 0:
                iu7Var.g0((HashSet) obj);
                return;
            case 1:
                iu7Var.m0((String) obj);
                return;
            case 2:
                int parseInt = Integer.parseInt((String) obj);
                HashSet hashSet = iu7Var.s;
                if (!hashSet.remove(Integer.valueOf(parseInt))) {
                    hashSet.add(Integer.valueOf(parseInt));
                }
                iu7Var.e0();
                return;
            case 3:
                iu7Var.h0((String) obj);
                return;
            case 4:
                iu7Var.i0((String) obj);
                return;
            default:
                iu7Var.f = true;
                iu7Var.I = ((Integer) obj).intValue();
                return;
        }
    }
}
