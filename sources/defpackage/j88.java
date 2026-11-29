package defpackage;
public final class j88 implements ofc {
    public final byte a;
    public final r88 b;
    public final v88 c;

    public j88(r88 r88Var, v88 v88Var, byte b) {
        this.a = b;
        this.b = r88Var;
        this.c = v88Var;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        v88 v88Var = this.c;
        r88 r88Var = this.b;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                long currentTimeMillis = System.currentTimeMillis();
                x88 x88Var = r88Var.x;
                c40 c40Var = x88Var.C2;
                kfb kfbVar = (kfb) c40Var.c;
                if (kfbVar == null) {
                    ((cfb) x88Var.G1).g(false);
                    x88Var.setActive(true);
                    x88Var.J3 = false;
                    x88Var.Y0 = new ju2(runnable, (byte) 6);
                    if (bool.booleanValue()) {
                        x88Var.c1(false);
                    }
                    hm.d3(runnable, 400L);
                    return;
                }
                kfbVar.firstFrameRendered = false;
                c40Var.a = false;
                kfbVar.setOnReadyListener(new i78(runnable, currentTimeMillis, (byte) 1));
                ((cfb) x88Var.G1).g(false);
                t49 t49Var = x88Var.p0;
                if (t49Var != null) {
                    t49Var.setAnimation(v88Var.u);
                }
                if (x88Var.H2 > 0 && l.longValue() > x88Var.H2 - 1400) {
                    l = 0L;
                }
                x88Var.O0(l.longValue(), true);
                x88Var.J3 = false;
                hm.d3(runnable, 400L);
                if (bool.booleanValue()) {
                    x88Var.c1(false);
                    return;
                }
                return;
            default:
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Boolean bool2 = (Boolean) obj3;
                Long l4 = (Long) obj4;
                long currentTimeMillis2 = System.currentTimeMillis();
                x88 x88Var2 = r88Var.x;
                c40 c40Var2 = x88Var2.C2;
                kfb kfbVar2 = (kfb) c40Var2.c;
                if (kfbVar2 == null) {
                    ((cfb) x88Var2.G1).g(false);
                    x88Var2.setActive(true);
                    x88Var2.J3 = false;
                    x88Var2.Y0 = new ju2(runnable2, (byte) 7);
                    if (bool2.booleanValue()) {
                        x88Var2.c1(false);
                    }
                    hm.d3(runnable2, 400L);
                    return;
                }
                kfbVar2.firstFrameRendered = false;
                c40Var2.a = false;
                kfbVar2.setOnReadyListener(new i78(runnable2, currentTimeMillis2, (byte) 2));
                ((cfb) x88Var2.G1).g(false);
                t49 t49Var2 = x88Var2.p0;
                if (t49Var2 != null) {
                    t49Var2.setAnimation(v88Var.u);
                }
                if (x88Var2.H2 > 0 && l3.longValue() > x88Var2.H2 - 1400) {
                    l3 = 0L;
                }
                x88Var2.O0(l3.longValue(), true);
                x88Var2.J3 = false;
                hm.d3(runnable2, 400L);
                if (bool2.booleanValue()) {
                    x88Var2.c1(false);
                    return;
                }
                return;
        }
    }
}
