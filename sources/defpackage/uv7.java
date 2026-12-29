package defpackage;

import java.util.HashSet;
public final class uv7 implements ubf {
    public final byte a;
    public final yv7 b;

    public uv7(yv7 yv7Var, byte b) {
        this.a = b;
        this.b = yv7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        yv7 yv7Var = this.b;
        switch (b) {
            case 0:
                yv7Var.n0((HashSet) obj);
                return;
            case 1:
                yv7Var.t0((String) obj);
                return;
            case 2:
                int parseInt = Integer.parseInt((String) obj);
                HashSet hashSet = yv7Var.s;
                if (!hashSet.remove(Integer.valueOf(parseInt))) {
                    hashSet.add(Integer.valueOf(parseInt));
                }
                yv7Var.l0();
                return;
            case 3:
                yv7Var.o0((String) obj);
                return;
            case 4:
                yv7Var.p0((String) obj);
                return;
            default:
                yv7Var.f = true;
                yv7Var.L = ((Integer) obj).intValue();
                return;
        }
    }
}
