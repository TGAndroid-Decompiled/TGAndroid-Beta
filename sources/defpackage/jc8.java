package defpackage;
public final class jc8 implements ckc {
    public final byte a;
    public final rc8 b;
    public final uc8 c;

    public jc8(rc8 rc8Var, uc8 uc8Var, byte b) {
        this.a = b;
        this.b = rc8Var;
        this.c = uc8Var;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        uc8 uc8Var = this.c;
        rc8 rc8Var = this.b;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                long currentTimeMillis = System.currentTimeMillis();
                wc8 wc8Var = rc8Var.x;
                a40 a40Var = wc8Var.G2;
                tjb tjbVar = (tjb) a40Var.c;
                if (tjbVar == null) {
                    ((ljb) wc8Var.K1).g(false);
                    wc8Var.setActive(true);
                    wc8Var.N3 = false;
                    wc8Var.c1 = new zu2(runnable, (byte) 5);
                    if (bool.booleanValue()) {
                        wc8Var.e1(false);
                    }
                    pl.f3(runnable, 400L);
                    return;
                }
                tjbVar.firstFrameRendered = false;
                a40Var.a = false;
                tjbVar.setOnReadyListener(new ib8(runnable, currentTimeMillis, (byte) 1));
                ((ljb) wc8Var.K1).g(false);
                x89 x89Var = wc8Var.t0;
                if (x89Var != null) {
                    x89Var.setAnimation(uc8Var.u);
                }
                if (wc8Var.L2 > 0 && l.longValue() > wc8Var.L2 - 1400) {
                    l = 0L;
                }
                wc8Var.Q0(l.longValue(), true);
                wc8Var.N3 = false;
                pl.f3(runnable, 400L);
                if (bool.booleanValue()) {
                    wc8Var.e1(false);
                    return;
                }
                return;
            default:
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Boolean bool2 = (Boolean) obj3;
                Long l4 = (Long) obj4;
                long currentTimeMillis2 = System.currentTimeMillis();
                wc8 wc8Var2 = rc8Var.x;
                a40 a40Var2 = wc8Var2.G2;
                tjb tjbVar2 = (tjb) a40Var2.c;
                if (tjbVar2 == null) {
                    ((ljb) wc8Var2.K1).g(false);
                    wc8Var2.setActive(true);
                    wc8Var2.N3 = false;
                    wc8Var2.c1 = new zu2(runnable2, (byte) 6);
                    if (bool2.booleanValue()) {
                        wc8Var2.e1(false);
                    }
                    pl.f3(runnable2, 400L);
                    return;
                }
                tjbVar2.firstFrameRendered = false;
                a40Var2.a = false;
                tjbVar2.setOnReadyListener(new ib8(runnable2, currentTimeMillis2, (byte) 2));
                ((ljb) wc8Var2.K1).g(false);
                x89 x89Var2 = wc8Var2.t0;
                if (x89Var2 != null) {
                    x89Var2.setAnimation(uc8Var.u);
                }
                if (wc8Var2.L2 > 0 && l3.longValue() > wc8Var2.L2 - 1400) {
                    l3 = 0L;
                }
                wc8Var2.Q0(l3.longValue(), true);
                wc8Var2.N3 = false;
                pl.f3(runnable2, 400L);
                if (bool2.booleanValue()) {
                    wc8Var2.e1(false);
                    return;
                }
                return;
        }
    }
}
