package defpackage;

import java.util.HashSet;
public final class iu7 implements zmc {
    public final byte a;
    public final mu7 b;

    public iu7(mu7 mu7Var, byte b) {
        this.a = b;
        this.b = mu7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        mu7 mu7Var = this.b;
        switch (b) {
            case 0:
                mu7Var.g0((HashSet) obj);
                return;
            case 1:
                mu7Var.m0((String) obj);
                return;
            case 2:
                int parseInt = Integer.parseInt((String) obj);
                HashSet hashSet = mu7Var.s;
                if (!hashSet.remove(Integer.valueOf(parseInt))) {
                    hashSet.add(Integer.valueOf(parseInt));
                }
                mu7Var.e0();
                return;
            case 3:
                mu7Var.h0((String) obj);
                return;
            case 4:
                mu7Var.i0((String) obj);
                return;
            default:
                mu7Var.f = true;
                mu7Var.I = ((Integer) obj).intValue();
                return;
        }
    }
}
