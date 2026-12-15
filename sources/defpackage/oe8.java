package defpackage;
public final class oe8 implements nmc {
    public final byte a;
    public final we8 b;
    public final ze8 c;

    public oe8(we8 we8Var, ze8 ze8Var, byte b) {
        this.a = b;
        this.b = we8Var;
        this.c = ze8Var;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        ze8 ze8Var = this.c;
        we8 we8Var = this.b;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                long currentTimeMillis = System.currentTimeMillis();
                bf8 bf8Var = we8Var.x;
                k40 k40Var = bf8Var.n2;
                fmb fmbVar = (fmb) k40Var.c;
                if (fmbVar == null) {
                    ((xlb) bf8Var.r1).g(false);
                    bf8Var.setActive(true);
                    bf8Var.u3 = false;
                    bf8Var.J0 = new uv2(runnable, (byte) 5);
                    if (bool.booleanValue()) {
                        bf8Var.W0(false);
                    }
                    bm.g3(runnable, 400L);
                    return;
                }
                fmbVar.firstFrameRendered = false;
                k40Var.a = false;
                fmbVar.setOnReadyListener(new nd8(runnable, currentTimeMillis, (byte) 1));
                ((xlb) bf8Var.r1).g(false);
                db9 db9Var = bf8Var.a0;
                if (db9Var != null) {
                    db9Var.setAnimation(ze8Var.u);
                }
                if (bf8Var.s2 > 0 && l.longValue() > bf8Var.s2 - 1400) {
                    l = 0L;
                }
                bf8Var.I0(l.longValue(), true);
                bf8Var.u3 = false;
                bm.g3(runnable, 400L);
                if (bool.booleanValue()) {
                    bf8Var.W0(false);
                    return;
                }
                return;
            default:
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Boolean bool2 = (Boolean) obj3;
                Long l4 = (Long) obj4;
                long currentTimeMillis2 = System.currentTimeMillis();
                bf8 bf8Var2 = we8Var.x;
                k40 k40Var2 = bf8Var2.n2;
                fmb fmbVar2 = (fmb) k40Var2.c;
                if (fmbVar2 == null) {
                    ((xlb) bf8Var2.r1).g(false);
                    bf8Var2.setActive(true);
                    bf8Var2.u3 = false;
                    bf8Var2.J0 = new uv2(runnable2, (byte) 6);
                    if (bool2.booleanValue()) {
                        bf8Var2.W0(false);
                    }
                    bm.g3(runnable2, 400L);
                    return;
                }
                fmbVar2.firstFrameRendered = false;
                k40Var2.a = false;
                fmbVar2.setOnReadyListener(new nd8(runnable2, currentTimeMillis2, (byte) 2));
                ((xlb) bf8Var2.r1).g(false);
                db9 db9Var2 = bf8Var2.a0;
                if (db9Var2 != null) {
                    db9Var2.setAnimation(ze8Var.u);
                }
                if (bf8Var2.s2 > 0 && l3.longValue() > bf8Var2.s2 - 1400) {
                    l3 = 0L;
                }
                bf8Var2.I0(l3.longValue(), true);
                bf8Var2.u3 = false;
                bm.g3(runnable2, 400L);
                if (bool2.booleanValue()) {
                    bf8Var2.W0(false);
                    return;
                }
                return;
        }
    }
}
