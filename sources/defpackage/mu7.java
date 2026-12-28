package defpackage;

import java.util.HashSet;
public final class mu7 implements d8f {
    public final byte a;
    public final qu7 b;

    public mu7(qu7 qu7Var, byte b) {
        this.a = b;
        this.b = qu7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        qu7 qu7Var = this.b;
        switch (b) {
            case 0:
                qu7Var.n0((HashSet) obj);
                return;
            case 1:
                qu7Var.t0((String) obj);
                return;
            case 2:
                int parseInt = Integer.parseInt((String) obj);
                HashSet hashSet = qu7Var.s;
                if (!hashSet.remove(Integer.valueOf(parseInt))) {
                    hashSet.add(Integer.valueOf(parseInt));
                }
                qu7Var.l0();
                return;
            case 3:
                qu7Var.o0((String) obj);
                return;
            case 4:
                qu7Var.p0((String) obj);
                return;
            default:
                qu7Var.f = true;
                qu7Var.L = ((Integer) obj).intValue();
                return;
        }
    }
}
