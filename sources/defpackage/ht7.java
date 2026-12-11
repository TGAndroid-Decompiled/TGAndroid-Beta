package defpackage;

import java.util.HashSet;
public final class ht7 implements xkc {
    public final byte a;
    public final lt7 b;

    public ht7(lt7 lt7Var, byte b) {
        this.a = b;
        this.b = lt7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        lt7 lt7Var = this.b;
        switch (b) {
            case 0:
                lt7Var.g0((HashSet) obj);
                return;
            case 1:
                lt7Var.m0((String) obj);
                return;
            case 2:
                int parseInt = Integer.parseInt((String) obj);
                HashSet hashSet = lt7Var.s;
                if (!hashSet.remove(Integer.valueOf(parseInt))) {
                    hashSet.add(Integer.valueOf(parseInt));
                }
                lt7Var.e0();
                return;
            case 3:
                lt7Var.h0((String) obj);
                return;
            case 4:
                lt7Var.i0((String) obj);
                return;
            default:
                lt7Var.f = true;
                lt7Var.I = ((Integer) obj).intValue();
                return;
        }
    }
}
