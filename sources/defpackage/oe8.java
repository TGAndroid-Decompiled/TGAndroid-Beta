package defpackage;
public final class oe8 implements a8f {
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
                d50 d50Var = bf8Var.q2;
                pkb pkbVar = (pkb) d50Var.c;
                if (pkbVar == null) {
                    ((hkb) bf8Var.u1).g(false);
                    bf8Var.setActive(true);
                    bf8Var.x3 = false;
                    bf8Var.M0 = new av2(runnable, (byte) 5);
                    if (bool.booleanValue()) {
                        bf8Var.W0(false);
                    }
                    nm.i3(runnable, 400L);
                    return;
                }
                pkbVar.firstFrameRendered = false;
                d50Var.a = false;
                pkbVar.setOnReadyListener(new od8(runnable, currentTimeMillis, (byte) 1));
                ((hkb) bf8Var.u1).g(false);
                sa9 sa9Var = bf8Var.d0;
                if (sa9Var != null) {
                    sa9Var.setAnimation(ze8Var.u);
                }
                if (bf8Var.v2 > 0 && l.longValue() > bf8Var.v2 - 1400) {
                    l = 0L;
                }
                bf8Var.I0(l.longValue(), true);
                bf8Var.x3 = false;
                nm.i3(runnable, 400L);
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
                d50 d50Var2 = bf8Var2.q2;
                pkb pkbVar2 = (pkb) d50Var2.c;
                if (pkbVar2 == null) {
                    ((hkb) bf8Var2.u1).g(false);
                    bf8Var2.setActive(true);
                    bf8Var2.x3 = false;
                    bf8Var2.M0 = new av2(runnable2, (byte) 6);
                    if (bool2.booleanValue()) {
                        bf8Var2.W0(false);
                    }
                    nm.i3(runnable2, 400L);
                    return;
                }
                pkbVar2.firstFrameRendered = false;
                d50Var2.a = false;
                pkbVar2.setOnReadyListener(new od8(runnable2, currentTimeMillis2, (byte) 2));
                ((hkb) bf8Var2.u1).g(false);
                sa9 sa9Var2 = bf8Var2.d0;
                if (sa9Var2 != null) {
                    sa9Var2.setAnimation(ze8Var.u);
                }
                if (bf8Var2.v2 > 0 && l3.longValue() > bf8Var2.v2 - 1400) {
                    l3 = 0L;
                }
                bf8Var2.I0(l3.longValue(), true);
                bf8Var2.x3 = false;
                nm.i3(runnable2, 400L);
                if (bool2.booleanValue()) {
                    bf8Var2.W0(false);
                    return;
                }
                return;
        }
    }
}
