package defpackage;
public final class ig8 implements zpc {
    public final byte a;
    public final qg8 b;
    public final tg8 c;

    public ig8(qg8 qg8Var, tg8 tg8Var, byte b) {
        this.a = b;
        this.b = qg8Var;
        this.c = tg8Var;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        tg8 tg8Var = this.c;
        qg8 qg8Var = this.b;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                long currentTimeMillis = System.currentTimeMillis();
                vg8 vg8Var = qg8Var.x;
                k40 k40Var = vg8Var.n2;
                pob pobVar = (pob) k40Var.c;
                if (pobVar == null) {
                    ((hob) vg8Var.r1).g(false);
                    vg8Var.setActive(true);
                    vg8Var.u3 = false;
                    vg8Var.J0 = new vv2(runnable, (byte) 5);
                    if (bool.booleanValue()) {
                        vg8Var.W0(false);
                    }
                    bm.h3(runnable, 400L);
                    return;
                }
                pobVar.firstFrameRendered = false;
                k40Var.a = false;
                pobVar.setOnReadyListener(new hf8(runnable, currentTimeMillis, (byte) 1));
                ((hob) vg8Var.r1).g(false);
                fd9 fd9Var = vg8Var.a0;
                if (fd9Var != null) {
                    fd9Var.setAnimation(tg8Var.u);
                }
                if (vg8Var.s2 > 0 && l.longValue() > vg8Var.s2 - 1400) {
                    l = 0L;
                }
                vg8Var.I0(l.longValue(), true);
                vg8Var.u3 = false;
                bm.h3(runnable, 400L);
                if (bool.booleanValue()) {
                    vg8Var.W0(false);
                    return;
                }
                return;
            default:
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Boolean bool2 = (Boolean) obj3;
                Long l4 = (Long) obj4;
                long currentTimeMillis2 = System.currentTimeMillis();
                vg8 vg8Var2 = qg8Var.x;
                k40 k40Var2 = vg8Var2.n2;
                pob pobVar2 = (pob) k40Var2.c;
                if (pobVar2 == null) {
                    ((hob) vg8Var2.r1).g(false);
                    vg8Var2.setActive(true);
                    vg8Var2.u3 = false;
                    vg8Var2.J0 = new vv2(runnable2, (byte) 6);
                    if (bool2.booleanValue()) {
                        vg8Var2.W0(false);
                    }
                    bm.h3(runnable2, 400L);
                    return;
                }
                pobVar2.firstFrameRendered = false;
                k40Var2.a = false;
                pobVar2.setOnReadyListener(new hf8(runnable2, currentTimeMillis2, (byte) 2));
                ((hob) vg8Var2.r1).g(false);
                fd9 fd9Var2 = vg8Var2.a0;
                if (fd9Var2 != null) {
                    fd9Var2.setAnimation(tg8Var.u);
                }
                if (vg8Var2.s2 > 0 && l3.longValue() > vg8Var2.s2 - 1400) {
                    l3 = 0L;
                }
                vg8Var2.I0(l3.longValue(), true);
                vg8Var2.u3 = false;
                bm.h3(runnable2, 400L);
                if (bool2.booleanValue()) {
                    vg8Var2.W0(false);
                    return;
                }
                return;
        }
    }
}
