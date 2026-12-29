package defpackage;
public final class gg8 implements rbf {
    public final byte a;
    public final og8 b;
    public final rg8 c;

    public gg8(og8 og8Var, rg8 rg8Var, byte b) {
        this.a = b;
        this.b = og8Var;
        this.c = rg8Var;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        rg8 rg8Var = this.c;
        og8 og8Var = this.b;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                long currentTimeMillis = System.currentTimeMillis();
                tg8 tg8Var = og8Var.x;
                d50 d50Var = tg8Var.q2;
                kmb kmbVar = (kmb) d50Var.c;
                if (kmbVar == null) {
                    ((cmb) tg8Var.u1).g(false);
                    tg8Var.setActive(true);
                    tg8Var.x3 = false;
                    tg8Var.M0 = new bv2(runnable, (byte) 5);
                    if (bool.booleanValue()) {
                        tg8Var.W0(false);
                    }
                    nm.i3(runnable, 400L);
                    return;
                }
                kmbVar.firstFrameRendered = false;
                d50Var.a = false;
                kmbVar.setOnReadyListener(new gf8(runnable, currentTimeMillis, (byte) 1));
                ((cmb) tg8Var.u1).g(false);
                lc9 lc9Var = tg8Var.d0;
                if (lc9Var != null) {
                    lc9Var.setAnimation(rg8Var.u);
                }
                if (tg8Var.v2 > 0 && l.longValue() > tg8Var.v2 - 1400) {
                    l = 0L;
                }
                tg8Var.I0(l.longValue(), true);
                tg8Var.x3 = false;
                nm.i3(runnable, 400L);
                if (bool.booleanValue()) {
                    tg8Var.W0(false);
                    return;
                }
                return;
            default:
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Boolean bool2 = (Boolean) obj3;
                Long l4 = (Long) obj4;
                long currentTimeMillis2 = System.currentTimeMillis();
                tg8 tg8Var2 = og8Var.x;
                d50 d50Var2 = tg8Var2.q2;
                kmb kmbVar2 = (kmb) d50Var2.c;
                if (kmbVar2 == null) {
                    ((cmb) tg8Var2.u1).g(false);
                    tg8Var2.setActive(true);
                    tg8Var2.x3 = false;
                    tg8Var2.M0 = new bv2(runnable2, (byte) 6);
                    if (bool2.booleanValue()) {
                        tg8Var2.W0(false);
                    }
                    nm.i3(runnable2, 400L);
                    return;
                }
                kmbVar2.firstFrameRendered = false;
                d50Var2.a = false;
                kmbVar2.setOnReadyListener(new gf8(runnable2, currentTimeMillis2, (byte) 2));
                ((cmb) tg8Var2.u1).g(false);
                lc9 lc9Var2 = tg8Var2.d0;
                if (lc9Var2 != null) {
                    lc9Var2.setAnimation(rg8Var.u);
                }
                if (tg8Var2.v2 > 0 && l3.longValue() > tg8Var2.v2 - 1400) {
                    l3 = 0L;
                }
                tg8Var2.I0(l3.longValue(), true);
                tg8Var2.x3 = false;
                nm.i3(runnable2, 400L);
                if (bool2.booleanValue()) {
                    tg8Var2.W0(false);
                    return;
                }
                return;
        }
    }
}
