package defpackage;

import java.util.HashSet;
public final class ku7 implements cnc {
    public final byte a;
    public final ou7 b;

    public ku7(ou7 ou7Var, byte b) {
        this.a = b;
        this.b = ou7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ou7 ou7Var = this.b;
        switch (b) {
            case 0:
                ou7Var.g0((HashSet) obj);
                return;
            case 1:
                ou7Var.m0((String) obj);
                return;
            case 2:
                int parseInt = Integer.parseInt((String) obj);
                HashSet hashSet = ou7Var.s;
                if (!hashSet.remove(Integer.valueOf(parseInt))) {
                    hashSet.add(Integer.valueOf(parseInt));
                }
                ou7Var.e0();
                return;
            case 3:
                ou7Var.h0((String) obj);
                return;
            case 4:
                ou7Var.i0((String) obj);
                return;
            default:
                ou7Var.f = true;
                ou7Var.I = ((Integer) obj).intValue();
                return;
        }
    }
}
