package defpackage;

import java.util.HashSet;
public final class hs7 implements fkc {
    public final byte a;
    public final ls7 b;

    public hs7(ls7 ls7Var, byte b) {
        this.a = b;
        this.b = ls7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ls7 ls7Var = this.b;
        switch (b) {
            case 0:
                ls7Var.f0((HashSet) obj);
                return;
            case 1:
                ls7Var.k0((String) obj);
                return;
            case 2:
                int parseInt = Integer.parseInt((String) obj);
                HashSet hashSet = ls7Var.s;
                if (!hashSet.remove(Integer.valueOf(parseInt))) {
                    hashSet.add(Integer.valueOf(parseInt));
                }
                ls7Var.d0();
                return;
            case 3:
                ls7Var.g0((String) obj);
                return;
            case 4:
                int parseInt2 = Integer.parseInt((String) obj);
                HashSet hashSet2 = ls7Var.E;
                if (!hashSet2.contains(Integer.valueOf(parseInt2)) || hashSet2.size() != 1) {
                    if (!hashSet2.remove(Integer.valueOf(parseInt2))) {
                        hashSet2.add(Integer.valueOf(parseInt2));
                    }
                    ls7Var.j0();
                    ls7Var.d0();
                    return;
                }
                return;
            default:
                ls7Var.f = true;
                ls7Var.J = ((Integer) obj).intValue();
                return;
        }
    }
}
