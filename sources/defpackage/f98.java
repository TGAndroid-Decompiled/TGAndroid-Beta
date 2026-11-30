package defpackage;
public final class f98 implements kgc {
    public final byte a;
    public final o98 b;
    public final r98 c;

    public f98(o98 o98Var, r98 r98Var, byte b) {
        this.a = b;
        this.b = o98Var;
        this.c = r98Var;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        r98 r98Var = this.c;
        o98 o98Var = this.b;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                long currentTimeMillis = System.currentTimeMillis();
                t98 t98Var = o98Var.x;
                c30 c30Var = t98Var.C2;
                igb igbVar = (igb) c30Var.c;
                if (igbVar == null) {
                    ((agb) t98Var.G1).g(false);
                    t98Var.setActive(true);
                    t98Var.J3 = false;
                    t98Var.Y0 = new nt2(runnable, (byte) 6);
                    if (bool.booleanValue()) {
                        t98Var.c1(false);
                    }
                    hl.e3(runnable, 400L);
                    return;
                }
                igbVar.firstFrameRendered = false;
                c30Var.a = false;
                igbVar.setOnReadyListener(new f88(runnable, currentTimeMillis, (byte) 1));
                ((agb) t98Var.G1).g(false);
                s59 s59Var = t98Var.p0;
                if (s59Var != null) {
                    s59Var.setAnimation(r98Var.u);
                }
                if (t98Var.H2 > 0 && l.longValue() > t98Var.H2 - 1400) {
                    l = 0L;
                }
                t98Var.O0(l.longValue(), true);
                t98Var.J3 = false;
                hl.e3(runnable, 400L);
                if (bool.booleanValue()) {
                    t98Var.c1(false);
                    return;
                }
                return;
            default:
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Boolean bool2 = (Boolean) obj3;
                Long l4 = (Long) obj4;
                long currentTimeMillis2 = System.currentTimeMillis();
                t98 t98Var2 = o98Var.x;
                c30 c30Var2 = t98Var2.C2;
                igb igbVar2 = (igb) c30Var2.c;
                if (igbVar2 == null) {
                    ((agb) t98Var2.G1).g(false);
                    t98Var2.setActive(true);
                    t98Var2.J3 = false;
                    t98Var2.Y0 = new nt2(runnable2, (byte) 7);
                    if (bool2.booleanValue()) {
                        t98Var2.c1(false);
                    }
                    hl.e3(runnable2, 400L);
                    return;
                }
                igbVar2.firstFrameRendered = false;
                c30Var2.a = false;
                igbVar2.setOnReadyListener(new f88(runnable2, currentTimeMillis2, (byte) 2));
                ((agb) t98Var2.G1).g(false);
                s59 s59Var2 = t98Var2.p0;
                if (s59Var2 != null) {
                    s59Var2.setAnimation(r98Var.u);
                }
                if (t98Var2.H2 > 0 && l3.longValue() > t98Var2.H2 - 1400) {
                    l3 = 0L;
                }
                t98Var2.O0(l3.longValue(), true);
                t98Var2.J3 = false;
                hl.e3(runnable2, 400L);
                if (bool2.booleanValue()) {
                    t98Var2.c1(false);
                    return;
                }
                return;
        }
    }
}
